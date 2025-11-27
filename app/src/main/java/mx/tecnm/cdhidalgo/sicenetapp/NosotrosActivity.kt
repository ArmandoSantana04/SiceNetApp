package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityNosotrosBinding

class NosotrosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNosotrosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNosotrosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuración del botón para regresar
        binding.backButtonNosotros.setOnClickListener {
            // Cierra esta actividad y regresa a la anterior (LoginActivity)
            finish()
        }
    }
}
