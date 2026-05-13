package com.example.jc_myintents

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jc_myintents.actions.ActionsIntent
import com.example.jc_myintents.ui.theme.JC_MyIntentsTheme

class MainActivity : ComponentActivity() {
    private val launchIntent: LaunchIntent by lazy { LaunchIntent(this) }

    val galleryResult = registerForActivityResult(ActivityResultContracts.
    StartActivityForResult())
    {
            if(it.resultCode == RESULT_OK){
                Log.i("Open Files Intent", it.data?.data.toString())
            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JC_MyIntentsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(Modifier.padding(innerPadding),
                        onClickHandler = { action ->
                        setupButtons(action)
                    })
                }
            }
        }
    }

    fun setupButtons(action: ActionsIntent) {
        when(action){
            ActionsIntent.SHARE -> launchIntent.shareText()
            ActionsIntent.ALARM -> launchIntent.setAlarm()
            ActionsIntent.CALENDAR -> launchIntent.setCalendar()
            ActionsIntent.CAMERA -> launchIntent.setCamera()
            ActionsIntent.FILES -> launchIntent.openFiles()
            ActionsIntent.SETTINGS -> launchIntent.openSettings()
            ActionsIntent.CONTACTS -> launchIntent.openContacts()
            ActionsIntent.CALL -> launchIntent.openCall()
            ActionsIntent.EMAIL -> launchIntent.sendEmail()
            ActionsIntent.SMS -> launchIntent.openSMS()
            ActionsIntent.MAPS -> launchIntent.openMaps()
            ActionsIntent.MUSIC -> launchIntent.openMusic()
            ActionsIntent.SEARCH -> launchIntent.openSearch()
            ActionsIntent.WEB -> launchIntent.openWeb()
            ActionsIntent.WHATSAPP -> launchIntent.openWhatsapp()
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun LocalPreview() {
    JC_MyIntentsTheme {
        MainView(Modifier.padding(top = 24.dp)){}
    }
}