package mx.tecnm.cdhidalgo.sicenetapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cargamos la animación
        val fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        // Aplicamos la animación al logo y al título
        binding.splashLogo.startAnimation(fadeInAnimation)

        // Un Handler para esperar unos segundos antes de pasar a la siguiente pantalla
        Handler(Looper.getMainLooper()).postDelayed({
            // Creamos un Intent para ir a LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Cerramos esta actividad para que el usuario no pueda volver a ella
            finish()
        }, 2500) // 2500 milisegundos = 2.5 segundos de espera
    }
}
