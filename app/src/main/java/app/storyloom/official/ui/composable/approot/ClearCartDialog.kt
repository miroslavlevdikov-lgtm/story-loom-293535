package app.storyloom.official.ui.composable.approot

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.storyloom.official.R
import app.storyloom.official.ui.theme.Muted
import app.storyloom.official.ui.theme.OnPrimaryContainer
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.OnSurfaceVariant
import app.storyloom.official.ui.theme.PrimaryContainer
import app.storyloom.official.ui.theme.SurfaceVariant

@Composable
fun ClearCartDialog(
    modifier: Modifier = Modifier,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = SurfaceVariant,
        titleContentColor = OnSurface,
        textContentColor = OnSurfaceVariant,
        title = {
            Text(
                stringResource(R.string.fttzk_clear_cart_dialog_title),
                fontWeight = FontWeight.ExtraBold,
            )
        },
        text = {
            Text(stringResource(R.string.fttzk_clear_card_dialog_text))
        },
        confirmButton = {
            FilledTonalButton(
                onClick = onConfirm,
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = PrimaryContainer,
                    contentColor = OnPrimaryContainer,
                ),
            ) {
                Text(stringResource(R.string.fttzk_button_confirm_clear_cart_title), fontWeight = FontWeight.SemiBold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.fttzk_button_cancel_clear_cart_title), color = Muted)
            }
        },
    )
}
