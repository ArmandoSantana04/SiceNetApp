package mx.tecnm.cdhidalgo.sicenetapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.core.view.GravityCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private lateinit var toggle: ActionBarDrawerToggle

    // Registramos un "contrato" para esperar un resultado desde PaymentActivity
    private val paymentResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val pagoRealizado = data?.getBooleanExtra("PAGO_REALIZADO", false) ?: false

            if (pagoRealizado) {
                // Si el pago fue exitoso, actualizamos la base de datos
                actualizarAdeudoEnFirestore()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        setupDrawerBase()
        loadUserData()
    }

    private fun setupDrawerBase() {
        toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout,
            R.string.open_drawer, R.string.close_drawer
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.menuButton.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    private fun loadUserData() {
        binding.welcomeMessageTextView.text = "Cargando datos..."
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("users").whereEqualTo("uid", userId).get()
                .addOnSuccessListener { documents ->
                    if (!documents.isEmpty) {
                        val userDocument = documents.first()
                        val nombre = userDocument.getString("Nombre") ?: "N/A"
                        val rol = userDocument.getString("Rol") ?: "desconocido"

                        val headerView = binding.navView.getHeaderView(0)
                        val headerUsername = headerView.findViewById<TextView>(R.id.header_username)
                        headerUsername.text = nombre

                        if (rol == "Alumno") {
                            setupAlumnoMenu()
                            val noControl = userDocument.getString("NoControl") ?: "N/A"
                            val carrera = userDocument.getString("Carrera") ?: "N/A"
                            binding.welcomeMessageTextView.text = "¡Bienvenido!\n$nombre\n$carrera\n$noControl"

                            // ----- ¡NUEVO! Lógica de Adeudos Mejorada -----
                            val adeudoMonto = userDocument.getDouble("AdeudoMonto") ?: 0.0

                            // La tarjeta de estatus SIEMPRE será visible para el alumno
                            binding.statusCard.visibility = View.VISIBLE

                            if (adeudoMonto > 0) {
                                // --- CASO 1: El alumno TIENE un adeudo ---
                                binding.adeudoText.text = "Adeudo pendiente: $${String.format("%.2f", adeudoMonto)} MXN"
                                // Cambiamos el color del texto a rojo para indicar peligro
                                binding.adeudoText.setTextColor(getColor(R.color.red_adeudo))
                                // Hacemos visible el botón de pagar
                                binding.payButton.visibility = View.VISIBLE

                                // Configuramos la acción del botón de pagar
                                binding.payButton.setOnClickListener {
                                    val intent = Intent(this, PaymentActivity::class.java)
                                    val adeudoConcepto = userDocument.getString("AdeudoConcepto") ?: "Pago pendiente"
                                    intent.putExtra("CONCEPTO_ADEUDO", adeudoConcepto)
                                    intent.putExtra("MONTO_ADEUDO", adeudoMonto)
                                    paymentResultLauncher.launch(intent)
                                }
                            } else {
                                // --- CASO 2: El alumno NO TIENE adeudo ---
                                binding.adeudoText.text = "Sin adeudos"
                                // Cambiamos el color del texto a verde para indicar éxito
                                binding.adeudoText.setTextColor(getColor(R.color.green_sin_adeudo))
                                // Ocultamos el botón de pagar, ya que no es necesario
                                binding.payButton.visibility = View.GONE
                            }

                        } else if (rol == "Profesor") {
                            setupProfesorMenu()
                            val noControl = userDocument.getString("NoControl") ?: "N/A"
                            val carrera = userDocument.getString("Carrera") ?: "N/A"
                            binding.welcomeMessageTextView.text = "¡Bienvenido, Profesor!\n$nombre\n$carrera\n$noControl"
                            binding.statusCard.visibility = View.GONE // Ocultamos la tarjeta para el profesor
                        } else {
                            binding.welcomeMessageTextView.text = "Rol de usuario desconocido."
                        }
                    } else {
                        binding.welcomeMessageTextView.text = "Error: No se encontraron datos del usuario."
                    }
                }
                .addOnFailureListener {
                    binding.welcomeMessageTextView.text = "Error de conexión."
                }
        }
    }

    private fun actualizarAdeudoEnFirestore() {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("users").whereEqualTo("uid", userId).get()
                .addOnSuccessListener { documents ->
                    if (!documents.isEmpty) {
                        val userDocId = documents.documents[0].id
                        db.collection("users").document(userDocId)
                            .update("AdeudoMonto", 0)
                            .addOnSuccessListener {
                                Toast.makeText(this, "Estatus actualizado.", Toast.LENGTH_SHORT).show()
                                loadUserData()
                            }
                    }
                }
        }
    }

    private fun setupAlumnoMenu() {
        binding.navView.menu.clear()
        binding.navView.inflateMenu(R.menu.nav_drawer_menu)
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            when (menuItem.itemId) {
                R.id.nav_calificaciones -> startActivity(Intent(this, CalificacionesActivity::class.java))
                R.id.nav_kardex -> startActivity(Intent(this, KardexActivity::class.java))
                R.id.nav_carga_academica -> startActivity(Intent(this, CargaAcademicaActivity::class.java))
                R.id.nav_logout -> logout()
            }

            true
        }
    }

    private fun setupProfesorMenu() {
        binding.navView.menu.clear()
        binding.navView.inflateMenu(R.menu.profesor_drawer_menu)
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            when (menuItem.itemId) {
                R.id.nav_subir_calificaciones -> startActivity(Intent(this, SubirCalificacionesActivity::class.java))
                R.id.nav_horario_profesor -> startActivity(Intent(this, HorarioProfesorActivity::class.java))
                R.id.nav_logout_profesor -> logout()
            }
            true
        }
    }

    private fun logout() {
        auth.signOut()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) {
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
