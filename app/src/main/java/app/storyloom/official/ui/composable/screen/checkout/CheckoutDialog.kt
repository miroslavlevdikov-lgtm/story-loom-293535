package app.storyloom.official.ui.composable.screen.checkout

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import app.storyloom.official.R
import app.storyloom.official.data.entity.OrderEntity
import app.storyloom.official.ui.theme.Primary

@Composable
fun CheckoutDialog(
    order: OrderEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = { },
        title = { Text(stringResource(R.string.fttzk_checkout_dialog_title)) },
        text = {
            Text(
                "${stringResource(R.string.fttzk_checkout_dialog_order_number, order.orderNumber)}\n\n" +
                "${stringResource(R.string.fttzk_checkout_dialog_processing_message)}\n\n" +
                "Your selected books will be reserved and waiting for you in store within 24 hours."
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = Primary),
            ) {
                Text("View Orders", color = Color.White)
            }
        },
    )
}
