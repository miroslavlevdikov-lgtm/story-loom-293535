package app.storyloom.official.ui.composable.screen.checkout

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.storyloom.official.R
import app.storyloom.official.data.entity.OrderEntity
import app.storyloom.official.ui.theme.OnPrimaryContainer
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.OnSurfaceVariant
import app.storyloom.official.ui.theme.PrimaryContainer
import app.storyloom.official.ui.theme.SurfaceVariant

@Composable
fun CheckoutDialog(
    order: OrderEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = { },
        shape = RoundedCornerShape(24.dp),
        containerColor = SurfaceVariant,
        titleContentColor = OnSurface,
        textContentColor = OnSurfaceVariant,
        title = {
            Text(
                stringResource(R.string.fttzk_checkout_dialog_title),
                fontWeight = FontWeight.ExtraBold,
            )
        },
        text = {
            Text(
                "${stringResource(R.string.fttzk_checkout_dialog_order_number, order.orderNumber)}\n\n" +
                "${stringResource(R.string.fttzk_checkout_dialog_processing_message)}\n\n" +
                stringResource(R.string.fttzk_checkout_dialog_extra_message)
            )
        },
        confirmButton = {
            FilledTonalButton(
                onClick = onConfirm,
                colors = androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(
                    containerColor = PrimaryContainer,
                    contentColor = OnPrimaryContainer,
                ),
            ) {
                Text(stringResource(R.string.fttzk_checkout_dialog_confirm_button), fontWeight = FontWeight.SemiBold)
            }
        },
    )
}
