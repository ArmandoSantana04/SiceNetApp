package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivityKardexBinding

class KardexActivity : AppCompatActivity() {

    private lateinit var binding: ActivityKardexBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKardexBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        binding.backButtonKardex.setOnClickListener { finish() }

        loadKardexData()
    }

    private fun loadKardexData() {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("users").whereEqualTo("uid", userId).get()
                .addOnSuccessListener { documents ->
                    if (documents.isEmpty) {
                        Toast.makeText(this, "No se encontraron datos del alumno.", Toast.LENGTH_SHORT).show()
                        return@addOnSuccessListener
                    }

                    val studentDocument = documents.first()
                    val calificacionesMap = studentDocument.get("calificaciones") as? Map<String, Map<String, Any>>

                    if (calificacionesMap != null) {
                        val materiasList = mutableListOf<Materia>()
                        for ((_, materiaData) in calificacionesMap) {
                            val nombre = materiaData["nombre"] as? String ?: "N/A"
                            val p1 = (materiaData["p1"] as? Number)?.toInt() ?: 0
                            val p2 = (materiaData["p2"] as? Number)?.toInt() ?: 0
                            materiasList.add(Materia(nombre, p1, p2))
                        }

                        // --- ¡LA CORRECCIÓN ESTÁ AQUÍ! ---
                        // Conectamos el RecyclerView con su Adapter
                        binding.recyclerViewKardex.adapter = KardexAdapter(materiasList)

                        // Calculamos y mostramos el promedio general
                        val promediosFinales = materiasList.map { (it.calificacionP1 + it.calificacionP2) / 2.0 }
                        val promedioGeneral = if (promediosFinales.isNotEmpty()) promediosFinales.average() else 0.0
                        binding.kardexPromedioGeneral.text = "Promedio General: ${String.format("%.2f", promedioGeneral)}"
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Error al cargar el Kardex.", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
