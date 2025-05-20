package eu.epfc.pocketmovie.ui.screens

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import eu.epfc.pocketmovie.R

@Composable
fun AboutScreen(){
    val context = LocalContext.current
    val version: Long = getAppVersion(context)
    val appName = stringResource(R.string.app_name)
    val subject = "$appName feedback"
    val bodyText = "Feedback from $appName version $version"
    val mailTo = "mailto:quhouben@epfc.eu" +
            "?subject=" + Uri.encode(subject) +
            "&body=" + Uri.encode(bodyText);

    Box(modifier = Modifier.fillMaxSize()) {
        Column( modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        )
        {
            Text(
                text = stringResource(id = R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "version : $version", color = MaterialTheme.colorScheme.primary)

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Developed by :")
            Text(text = "Ilham HBIBI OUALI")
        }

        Button(
            onClick = { sendMail(context, mailTo) },
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 10.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary, contentColor = Color.White),
            shape = RectangleShape
        )
        {
            Text(
                text = "SEND\nFEEDBACK",
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun getAppVersion(context: Context) : Long {
    val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
    return packageInfo.longVersionCode
}


@SuppressLint("SuspiciousIndentation")
private fun sendMail(context: Context, mailTo: String) {
    val emailIntent = Intent(Intent.ACTION_SENDTO)
    emailIntent.setData(Uri.parse(mailTo))

    val chooser = Intent.createChooser(emailIntent, "Send Feedback")

    try{
        context.startActivity(chooser)
    } catch (e: ActivityNotFoundException){
        Log.e("AboutScreen","Error while sending mail", e)
        Toast.makeText(context, "Error while sending mail", Toast.LENGTH_LONG).show()
    }

}