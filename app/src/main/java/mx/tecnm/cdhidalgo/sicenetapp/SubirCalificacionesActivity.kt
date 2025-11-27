package mx.tecnm.cdhidalgo.sicenetapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ActivitySubirCalificacionesBinding

class SubirCalificacionesActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubirCalificacionesBinding
    private lateinit var db: FirebaseFirestore
    // Guardamos el documento COMPLETO del alumno para no tener que buscarlo de nuevo
    private var foundStudentDocument: DocumentSnapshot? = null
    // Guardamos el mapa de materias para acceder a él fácilmente
    private var materiasMap: Map<String, Map<String, Any>> = mapOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubirCalificacionesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = FirebaseFirestore.getInstance()

        binding.backButtonSubir.setOnClickListener { finish() }

        binding.searchButton.setOnClickListener {
            val noControl = binding.searchStudentEditText.text.toString().trim()
            if (noControl.isNotEmpty()) {
                searchStudent(noControl)
            } else {
                Toast.makeText(this, "Introduce un número de control", Toast.LENGTH_SHORT).show()
            }
        }

        binding.saveGradesButton.setOnClickListener {
            saveGrades()
        }
    }

    private fun searchStudent(noControl: String) {
        db.collection("users").whereEqualTo("NoControl", noControl).get()
            .addOnSuccessListener { documents ->
                if (documents.isEmpty) {
                    Toast.makeText(this, "Alumno no encontrado", Toast.LENGTH_SHORT).show()
                    binding.gradesSection.visibility = View.GONE
                    return@addOnSuccessListener
                }

                foundStudentDocument = documents.first()
                val nombre = foundStudentDocument?.getString("Nombre") ?: "N/A"
                binding.studentNameText.text = "Alumno: $nombre"

                // Extraemos el mapa completo de calificaciones
                val calificacionesData = foundStudentDocument?.get("calificaciones")
                if (calificacionesData is Map<*, *>) {
                    @Suppress("UNCHECKED_CAST")
                    materiasMap = calificacionesData as Map<String, Map<String, Any>>

                    // Obtenemos SOLO los nombres de las materias para mostrarlos en el Spinner
                    val materiaNombres = materiasMap.values.mapNotNull { it["nombre"] as? String }

                    // Configuramos el Spinner con los nombres de las materias
                    val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, materiaNombres)
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    binding.materiaSpinner.adapter = adapter

                    // Hacemos visible toda la sección de edición
                    binding.gradesSection.visibility = View.VISIBLE
                }

                // Creamos un listener para saber QUÉ materia ha seleccionado el profesor
                binding.materiaSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                        // Buscamos la materia seleccionada por su posición y cargamos sus calificaciones
                        val materiaSeleccionadaKey = materiasMap.keys.elementAt(position)
                        cargarCalificacionesDeMateria(materiaSeleccionadaKey)
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {
                        // No hacer nada si no se selecciona nada
                    }
                }
            }
    }

    // Función auxiliar para rellenar los campos de P1 y P2
    private fun cargarCalificacionesDeMateria(materiaKey: String) {
        val materiaData = materiasMap[materiaKey]
        if (materiaData != null) {
            binding.p1EditText.setText((materiaData["p1"] as? Number)?.toString() ?: "0")
            binding.p2EditText.setText((materiaData["p2"] as? Number)?.toString() ?: "0")
        }
    }

    private fun saveGrades() {
        if (foundStudentDocument == null || materiasMap.isEmpty()) {
            Toast.makeText(this, "Primero busca un alumno y selecciona una materia", Toast.LENGTH_SHORT).show()
            return
        }

        // Obtenemos la clave de la materia que está seleccionada en el Spinner
        val materiaSeleccionadaKey = materiasMap.keys.elementAt(binding.materiaSpinner.selectedItemPosition)

        val p1 = binding.p1EditText.text.toString().toIntOrNull() ?: 0
        val p2 = binding.p2EditText.text.toString().toIntOrNull() ?: 0

        // Usamos notación de punto para actualizar un campo dentro de un mapa anidado
        // Ejemplo: "calificaciones.materia_01.p1"
        val updates = mapOf(
            "calificaciones.$materiaSeleccionadaKey.p1" to p1,
            "calificaciones.$materiaSeleccionadaKey.p2" to p2
        )

        db.collection("users").document(foundStudentDocument!!.id)
            .update(updates)
            .addOnSuccessListener {
                Toast.makeText(this, "Calificaciones actualizadas con éxito", Toast.LENGTH_SHORT).show()
                finish() // Cerramos la pantalla al guardar
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
