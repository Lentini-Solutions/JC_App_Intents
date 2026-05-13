package com.example.jc_myintents

import android.app.SearchManager
import android.content.Context
import android.content.Intent
import android.provider.AlarmClock
import android.provider.CalendarContract
import android.provider.ContactsContract
import android.provider.MediaStore
import android.provider.Settings
import android.widget.Toast
import androidx.core.net.toUri

class LaunchIntent(private val context: Context) {

    val bodyHtml: String = "<html>\n" +
            "<body style=\"font-family: Arial, sans-serif; padding: 20px;\">\n" +
            "    <h2 style=\"color: #004d99;\">¡Hola, Mundo!</h2>\n" +
            "    <p>Este es un correo <b>formateado en HTML</b> enviado desde mi App Android.</p>\n" +
            "    <hr>\n" +
            "    <p style=\"color: #555;\">\n" +
            "        Puedes incluir <a href=\"https://www.google.com\" style=\"color: #009900;\">enlaces</a> \n" +
            "        y estilos básicos.\n" +
            "    </p>\n" +
            "    <div style=\"background-color: #f2f2f2; padding: 10px; border-radius: 5px;\">\n" +
            "        <p><i>Nota:</i> No uses JavaScript ni estilos externos.</p>\n" +
            "    </div>\n" +
            "</body>\n" +
            "</html>"

    val artist: String = "Link Park"
    val phone: String = "+528976153"

    fun shareText(){
        val intent = Intent()
        intent.apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "Enviando mi primer Texto!")
        }

        startIntent(intent)

    }

    fun setAlarm(){
        val intent = Intent(AlarmClock.ACTION_SET_ALARM)
        intent.apply {
            putExtra(AlarmClock.EXTRA_MESSAGE, "!Despertate¡")
            putExtra(AlarmClock.EXTRA_HOUR, 0)
            putExtra(AlarmClock.EXTRA_MINUTES, 24)
        }
        startIntent(intent)
    }

    fun setCalendar(){
        val intent = Intent(Intent.ACTION_INSERT).apply {
            data = CalendarContract.Events.CONTENT_URI
            putExtra(CalendarContract.Events.TITLE, "Meeting Title - Ignore -")
            putExtra(CalendarContract.Events.DESCRIPTION, "Event Ignore - Test Intent")
            putExtra(CalendarContract.Events.EVENT_LOCATION, "Argentina")
            putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, 1778666400)
            putExtra(CalendarContract.EXTRA_EVENT_END_TIME, 1778670000)
        }
        startIntent(intent)
    }

    fun setCamera(){
        //val intent = Intent(MediaStore.INTENT_ACTION_VIDEO_CAMERA)
        val intent = Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)
        startIntent(intent)
    }

    fun openFiles(){
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
        intent.apply {
            type = "image/*"
            addCategory(Intent.CATEGORY_OPENABLE)
            //allowed (or not) open multiple files (true / false)
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
        }

        (context as? MainActivity)?.galleryResult?.launch(intent)
    }

    fun openSettings(){
        //val intent = Intent(Settings.ACTION_SETTINGS)
        val intent = Intent(Settings.ACTION_WIFI_SETTINGS)
        startIntent(intent)
    }

    fun openContacts(){
        val intent = Intent(ContactsContract.Intents.Insert.ACTION)
        intent.apply {
            type = ContactsContract.RawContacts.CONTENT_TYPE
            putExtra(ContactsContract.Intents.Insert.NAME, "Steve Jobs")
            putExtra(ContactsContract.Intents.Insert.EMAIL, "sjobs@apple.com")
            putExtra(ContactsContract.Intents.Insert.PHONE, phone)
        }
        startIntent(intent)
    }

    fun openCall(){
        val intent = Intent(Intent.ACTION_DIAL)
        intent.apply {
            data = "tel:$phone".toUri()
        }
        startIntent(intent)
    }

    fun sendEmail(){
        val intent = Intent(Intent.ACTION_SENDTO)
        intent.apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf("ant@cursos.com"))
            putExtra(Intent.EXTRA_SUBJECT, "Curso de Android: Intents!")
            putExtra(Intent.EXTRA_TEXT, bodyHtml)
        }
        startIntent(intent)
    }

    fun openSMS(){
        val smsUri = "smsto:$phone:".toUri()
        val intent = Intent(Intent.ACTION_SENDTO, smsUri)
        intent.apply {
            putExtra("sms_body", "Quedamos al final a las 5:00 PM?")
        }
        startIntent(intent)
    }

    fun openMaps(){
        val lat = -34.6322621
        val long = -58.5860865

        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = "geo:0,0?q=$lat,$long(Edificio de oficinas)".toUri()
            `package` = "com.google.android.apps.maps"
        }
        startIntent(intent)
    }

    fun openMusic(){
        val intent = Intent(MediaStore.INTENT_ACTION_MEDIA_PLAY_FROM_SEARCH)
        intent.apply {
            putExtra(MediaStore.EXTRA_MEDIA_FOCUS, MediaStore.Audio.Artists.ENTRY_CONTENT_TYPE)
            putExtra(MediaStore.EXTRA_MEDIA_ARTIST, artist)
            putExtra(SearchManager.QUERY, artist)
        }
        startIntent(intent)
    }

    fun openSearch(){
        val intent = Intent(Intent.ACTION_WEB_SEARCH)
        intent.apply {
            putExtra(SearchManager.QUERY, "Apple Coding Academy")
        }
        startIntent(intent)
    }

    fun openWeb(){
        val web = "https://x.com"
        val intent = Intent(Intent.ACTION_VIEW, web.toUri())
        startIntent(intent)
    }

    fun openWhatsapp(){
        val message = "!Hola desde Intent¡"
        val url = "https://wa.me/$phone?text=$message"
        try {
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            startIntent(intent)
        }catch (e: Exception) {
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun startIntent(intent: Intent){
        val chooser: Intent = Intent.createChooser(intent,
            context.getString(R.string.title_intent_chooser))
        if(chooser.resolveActivity(context.packageManager) != null){
            context.startActivity(chooser)
        }else{
            Toast.makeText(context,
                context.getString(R.string.msg_not_app_relation_intent),
                Toast.LENGTH_SHORT)
                .show()
        }
        
    }
}