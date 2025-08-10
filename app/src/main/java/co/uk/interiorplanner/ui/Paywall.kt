package co.uk.interiorplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.android.billingclient.api.ProductDetails

@Composable
fun PaywallDialog(
    remaining: Int,
    products: List<ProductDetails>,
    onBuy: (ProductDetails) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        title = { Text("Go Premium", fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("Free plan: " + (if (remaining == Int.MAX_VALUE) "Unlimited" else "$remaining") + " actions left this month.")
                Spacer(Modifier.height(8.dp))
                Text("Premium unlocks:")
                Spacer(Modifier.height(6.dp))
                Bullet("Unlimited designs & saves")
                Bullet("Priority updates & models")
                Bullet("No monthly limits")

                Spacer(Modifier.height(16.dp))
                products.forEach { pd ->
                    val pricePhase = pd.subscriptionOfferDetails
                        ?.firstOrNull()
                        ?.pricingPhases
                        ?.pricingPhaseList
                        ?.firstOrNull()
                    val price = pricePhase?.formattedPrice ?: "Buy"
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                    ) {
                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(Modifier.weight(1f)) {
                                Text(pd.name, style = MaterialTheme.typography.titleMedium)
                                Text(pd.description, style = MaterialTheme.typography.bodySmall)
                            }
                            Button(onClick = { onBuy(pd) }) { Text(price) }
                        }
                    }
                }
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) { Text("Not now") }
        }
    )
}

@Composable
private fun Bullet(text: String) {
    Row(Modifier.padding(vertical = 2.dp)) {
        Text("• ")
        Text(text)
    }
}
