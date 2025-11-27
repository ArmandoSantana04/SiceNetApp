package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityHorarioProfesorBinding

class HorarioProfesorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHorarioProfesorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHorarioProfesorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backButtonHorarioProf.setOnClickListener {
            finish()
        }
    }}



