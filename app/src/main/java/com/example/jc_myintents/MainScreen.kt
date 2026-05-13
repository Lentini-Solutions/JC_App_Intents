package com.example.jc_myintents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Web
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jc_myintents.actions.ActionsIntent

@Preview(showBackground = true)
@Composable
fun MainPreview(){
    MainView(Modifier.padding(top = 24.dp)){}
}

@Composable
fun MainView(modifier: Modifier = Modifier, onClickHandler: (ActionsIntent) -> Unit){
    Column(modifier
        .fillMaxWidth()
        .padding(top = 16.dp)
        .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally) {

        Button(onClick = { onClickHandler(ActionsIntent.SHARE) }) {
            Icon(Icons.Default.Share, contentDescription = null)
            Text(text = stringResource(R.string.intent_share))
        }

        Button(onClick = { onClickHandler(ActionsIntent.ALARM)}) {
            Icon(Icons.Default.Alarm, contentDescription = null)
            Text(text = stringResource(R.string.intent_alarm))
        }

        Button(onClick = {onClickHandler(ActionsIntent.CALENDAR)}) {
            Icon(Icons.Default.CalendarMonth, contentDescription = null)
            Text(text = stringResource(R.string.intent_calendar))
        }

        Button(onClick = {onClickHandler(ActionsIntent.CAMERA)}) {
            Icon(Icons.Default.Camera, contentDescription = null)
            Text(text = stringResource(R.string.intent_camera))
        }

        Button(onClick = {onClickHandler(ActionsIntent.FILES)}) {
            Icon(Icons.Default.Folder, contentDescription = null)
            Text(text = stringResource(R.string.intent_folder))
        }

        Button(onClick = {onClickHandler(ActionsIntent.SETTINGS)}) {
            Icon(Icons.Default.Settings, contentDescription = null)
            Text(text = stringResource(R.string.intent_settings))
        }

        Button(onClick = {onClickHandler(ActionsIntent.CONTACTS)}) {
            Icon(Icons.Default.Contacts, contentDescription = null)
            Text(text = stringResource(R.string.intent_contacts))
        }

        Button(onClick = {onClickHandler(ActionsIntent.CALL)}) {
            Icon(Icons.Default.Phone, contentDescription = null)
            Text(text = stringResource(R.string.intent_call))
        }

        Button(onClick = {onClickHandler(ActionsIntent.EMAIL)}) {
            Icon(Icons.Default.Email, contentDescription = null)
            Text(text = stringResource(R.string.intent_email))
        }

        Button(onClick = {onClickHandler(ActionsIntent.SMS)}) {
            Icon(Icons.Default.Sms, contentDescription = null)
            Text(text = stringResource(R.string.intent_sms))
        }

        Button(onClick = {onClickHandler(ActionsIntent.MAPS)}) {
            Icon(Icons.Default.Map, contentDescription = null)
            Text(text = stringResource(R.string.intent_maps))
        }

        Button(onClick = {onClickHandler(ActionsIntent.MUSIC)}) {
            Icon(Icons.Default.MusicNote, contentDescription = null)
            Text(text = stringResource(R.string.intent_music))
        }

        Button(onClick = {onClickHandler(ActionsIntent.SEARCH)}) {
            Icon(Icons.Default.Search, contentDescription = null)
            Text(text = stringResource(R.string.intent_search))
        }

        Button(onClick = {onClickHandler(ActionsIntent.WEB)}) {
            Icon(Icons.Default.Web, contentDescription = null)
            Text(text = stringResource(R.string.intent_web))
        }

        Button(onClick = {onClickHandler(ActionsIntent.WHATSAPP)}) {
            Icon(Icons.Filled.Whatsapp, contentDescription = null)
            Text(text = stringResource(R.string.intent_whatsapp))
        }
    }
}