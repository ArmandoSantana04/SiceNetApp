package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityCargaAcademicaBinding

class CargaAcademicaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCargaAcademicaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCargaAcademicaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuración del botón para regresar
        binding.backButtonCarga.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a la anterior
        }
    }
}
