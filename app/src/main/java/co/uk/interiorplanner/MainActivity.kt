package co.uk.interiorplanner

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.ar.core.Frame
import com.google.ar.core.HitResult
import io.github.sceneview.ar.ARSceneView
import io.github.sceneview.ar.arcore.createAnchorOrNull   // extension from SceneView
import io.github.sceneview.ar.arcore.isValid             // extension from SceneView
import io.github.sceneview.ar.node.AnchorNode
import io.github.sceneview.math.Position
import io.github.sceneview.math.Rotation
import io.github.sceneview.math.Scale
import io.github.sceneview.node.ModelNode
import kotlinx.coroutines.launch
import kotlin.math.max
import kotlin.math.min

class MainActivity : AppCompatActivity() {

    private lateinit var arSceneView: ARSceneView
    private var modelNode: ModelNode? = null
    private var placed = false

    // state
    private var yawDeg = 0f
    private var scale = 1.0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        arSceneView = findViewById(R.id.arSceneView)
        arSceneView.lifecycle = lifecycle
        arSceneView.planeRenderer.isVisible = true

        // Load model (put your GLB at: app/src/main/assets/models/sofa.glb)
        lifecycleScope.launch {
            val instance = arSceneView.modelLoader.createModelInstance("models/sofa.glb")
            modelNode = ModelNode(
                modelInstance = instance,
                scaleToUnits = 1.0f,                 // ~1m initial fit
                centerOrigin = Position(0f, 0f, 0f)
            ).apply {
                // set initial transform values (optional)
                rotation = Rotation(0f, yawDeg, 0f)
                scale = Scale(this@MainActivity.scale)
            }
        }

        // Tap to place using ARCore hit test
        val tapDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
                if (placed || modelNode == null) return false
                val frame: Frame = arSceneView.frame ?: return false
                val hits: List<HitResult> = frame.hitTest(e.x, e.y)
                val arHit = hits.firstOrNull { it.isValid(depthPoint = false, point = false) } ?: return false
                val anchor = arHit.createAnchorOrNull() ?: return false

                val anchorNode = AnchorNode(engine = arSceneView.engine, anchor = anchor)
                anchorNode.addChildNode(modelNode!!)
                arSceneView.addChildNode(anchorNode)

                placed = true
                arSceneView.planeRenderer.isVisible = false
                return true
            }
        })
        arSceneView.setOnTouchListener { _, ev -> tapDetector.onTouchEvent(ev) }

        // Buttons
        findViewById<Button>(R.id.btnRotateLeft).setOnClickListener {
            if (!placed || modelNode == null) return@setOnClickListener
            yawDeg -= 5f
            modelNode!!.rotation = Rotation(0f, yawDeg, 0f)
        }
        findViewById<Button>(R.id.btnRotateRight).setOnClickListener {
            if (!placed || modelNode == null) return@setOnClickListener
            yawDeg += 5f
            modelNode!!.rotation = Rotation(0f, yawDeg, 0f)
        }
        findViewById<Button>(R.id.btnScaleUp).setOnClickListener {
            if (!placed || modelNode == null) return@setOnClickListener
            scale = min(scale + 0.05f, 5.0f)
            modelNode!!.scale = Scale(scale)
        }
        findViewById<Button>(R.id.btnScaleDown).setOnClickListener {
            if (!placed || modelNode == null) return@setOnClickListener
            scale = max(scale - 0.05f, 0.1f)
            modelNode!!.scale = Scale(scale)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try { arSceneView.destroy() } catch (_: Throwable) {}
    }
}
