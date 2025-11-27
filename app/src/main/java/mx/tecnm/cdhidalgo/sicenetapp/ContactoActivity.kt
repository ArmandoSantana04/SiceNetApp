package mx.tecnm.cdhidalgo.sicenetapp

import android.os.Bundle
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityContactoBinding

class ContactoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityContactoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuración del botón para regresar
        binding.backButtonContacto.setOnClickListener {
            finish()
        }

        // --- ¡LA MAGIA PARA EL MAPA! ---

        // 1. Define la URL del mapa que extrajimos
        val mapUrl = "https://www.google.com/maps/search/?api=1&query=Instituto+Tecnologico+Superior+De+Ciudad+Hidalgo"
        // 2. Configura el WebView
        binding.mapWebview.apply {
            // WebViewClient se asegura de que la URL se abra dentro de tu app y no en un navegador externo
            webViewClient = WebViewClient()
            // Habilita JavaScript, necesario para que muchos mapas interactivos funcionen
            settings.javaScriptEnabled = true
            // Carga la URL en el WebView
            loadUrl(mapUrl)
        }
    }
}




