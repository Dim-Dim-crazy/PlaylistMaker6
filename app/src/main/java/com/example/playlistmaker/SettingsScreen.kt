package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current

    val shareText = stringResource(R.string.share_text)
    val supportEmail = stringResource(R.string.support_email)
    val supportSubject = stringResource(R.string.support_subject)
    val supportBody = stringResource(R.string.support_body)
    val userAgreementUrl = stringResource(R.string.user_agreement_url)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 16.dp)
                    .clickable { onBackClick() },
                tint = Color(0xFF1A1B22)
            )
            Text(stringResource(R.string.settings), fontSize = 22.sp, color = Color(0xFF1A1B22))
        }

        SettingsRow(stringResource(R.string.dark_theme), null) {}
        SettingsRow(stringResource(R.string.share_app), R.drawable.ic_share) {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            context.startActivity(Intent.createChooser(shareIntent, null))
        }
        SettingsRow(stringResource(R.string.write_to_support), R.drawable.ic_support) {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(supportEmail))
                putExtra(Intent.EXTRA_SUBJECT, supportSubject)
                putExtra(Intent.EXTRA_TEXT, supportBody)
            }
            context.startActivity(intent)
        }
        SettingsRow(stringResource(R.string.user_agreement), R.drawable.ic_arrow_forward) {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(userAgreementUrl)
            }
            context.startActivity(intent)
        }
    }
}

@Composable
private fun SettingsRow(text: String, iconRes: Int?, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = text, color = Color(0xFF1A1B22), fontSize = 16.sp, modifier = Modifier.weight(1f))
        if (iconRes != null) {
            Icon(painterResource(iconRes), contentDescription = null, modifier = Modifier.size(24.dp), tint = Color(0xFFAEAFB4))
        }
    }
}