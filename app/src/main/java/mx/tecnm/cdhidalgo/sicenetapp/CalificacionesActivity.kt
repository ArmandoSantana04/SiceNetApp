package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityCalificacionesBinding

class CalificacionesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalificacionesBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalificacionesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        binding.backButtonCalificaciones.setOnClickListener { finish() }

        loadStudentGrades()}

    private fun loadStudentGrades() {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("users").whereEqualTo("uid", userId).get()
                .addOnSuccessListener { documents ->
                    if (documents.isEmpty) return@addOnSuccessListener
                    val studentDocument = documents.first()
                    val calificacionesMap = studentDocument.get("calificaciones") as? Map<String, Map<String, Any>>

                    if (calificacionesMap != null) {
                        val materiasList = mutableListOf<Materia>()
// Iteramos sobre CADA materia en el mapa de calificaciones
                          for ((_, materiaData) in calificacionesMap) {
                                val nombre = materiaData["nombre"] as? String ?: "N/A"
                                val p1 = (materiaData["p1"] as? Number)?.toInt() ?: 0
                                val p2 = (materiaData["p2"] as? Number)?.toInt() ?: 0
                              materiasList.add(Materia(nombre, p1, p2))
                          }

                        // Configurar el RecyclerView con nuestro Adapter
                        binding.recyclerViewCalificaciones.adapter = CalificacionesAdapter(materiasList)
                    }
                }
                .addOnFailureListener {Toast.makeText(this, "Error al cargar calificaciones.", Toast.LENGTH_SHORT).show()
                }
        }
    }
}











