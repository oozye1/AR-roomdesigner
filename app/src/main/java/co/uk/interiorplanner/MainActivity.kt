package co.uk.interiorplanner

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.ar.core.Frame
import com.google.ar.core.HitResult
import io.github.sceneview.ar.ARSceneView
import io.github.sceneview.ar.arcore.createAnchorOrNull   // SceneView extension
import io.github.sceneview.ar.arcore.isValid             // SceneView extension
import io.github.sceneview.ar.node.AnchorNode
import io.github.sceneview.math.Position
import io.github.sceneview.node.ModelNode
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var arSceneView: ARSceneView
    private var modelNode: ModelNode? = null
    private var placed = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        arSceneView = findViewById(R.id.arSceneView)
        arSceneView.lifecycle = lifecycle
        arSceneView.planeRenderer.isVisible = true

        // Load the model from assets (e.g., app/src/main/assets/models/sofa.glb)
        lifecycleScope.launch {
            val instance = arSceneView.modelLoader.createModelInstance("models/sofa.glb")
            modelNode = ModelNode(
                modelInstance = instance,
                scaleToUnits = 1.0f,
                centerOrigin = Position(0f, 0f, 0f)
            ).apply {
                isEditable = true
            }
        }

        val tapDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
                if (placed || modelNode == null) return false
                val frame: Frame = arSceneView.frame ?: return false

                val arHits: List<HitResult> = frame.hitTest(e.x, e.y)
                val arHit: HitResult? = arHits.firstOrNull {
                    it.isValid(depthPoint = false, point = false)
                }

                val anchor = arHit?.createAnchorOrNull() ?: return false
                val anchorNode = AnchorNode(engine = arSceneView.engine, anchor = anchor)
                anchorNode.addChildNode(modelNode!!)
                arSceneView.addChildNode(anchorNode)

                placed = true
                arSceneView.planeRenderer.isVisible = false
                return true
            }
        })

        arSceneView.setOnTouchListener { _, motionEvent ->
            tapDetector.onTouchEvent(motionEvent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        arSceneView.destroy()
    }
}
