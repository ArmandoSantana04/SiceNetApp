package mx.tecnm.cdhidalgo.sicenetapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.FirebaseAuth
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuración del botón de Login (se queda igual)
        binding.loginButton.setOnClickListener {
            val noControl = binding.noControlEditText.text.toString().trim()
            val email = "$noControl@test.com"
            val password = binding.passwordEditText.text.toString().trim()

            if (noControl.isNotEmpty() && password.isNotEmpty()) {
                FirebaseAuth.getInstance().signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            val intent = Intent(this, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            showAlert("Error", "El No. de Control o la contraseña son incorrectos.")
                        }
                    }
            } else {
                showAlert("Campos Vacíos", "Por favor, introduce tu número de control y contraseña.")
            }
        }

        // --- ¡NUEVO! Listener para el menú inferior ---
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bottom_nav_nosotros -> {
                    startActivity(Intent(this, NosotrosActivity::class.java))
                    true
                }
                R.id.bottom_nav_contacto -> {
                    startActivity(Intent(this, ContactoActivity::class.java))
                    true
                }
                R.id.bottom_nav_ecoapp -> {
                    startActivity(Intent(this, EcoAppActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun showAlert(title: String, message: String) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(title)
        builder.setMessage(message)
        builder.setPositiveButton("Aceptar", null)
        val dialog: AlertDialog = builder.create()
        dialog.show()
    }
}








