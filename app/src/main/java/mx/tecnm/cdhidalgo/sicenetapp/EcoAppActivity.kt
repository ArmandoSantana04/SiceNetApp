package mx.tecnm.cdhidalgo.sicenetapp

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class EcoAppActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eco_app)

        // --- Funcionalidad del Botón de Regresar ---
        val backButton: ImageButton = findViewById(R.id.back_button_eco)
        backButton.setOnClickListener {
            finish() // Cierra la actividad actual y regresa a la anterior
        }
        // ------------------------------------------

        // 1. Preparamos la lista de imágenes
        val imageList = listOf(
            R.drawable.foto1,
            R.drawable.foto2,
            R.drawable.foto3,
            R.drawable.foto4,
            R.drawable.foto5,
            R.drawable.foto6,
            R.drawable.foto7,
            R.drawable.foto8,
            R.drawable.foto9,
            R.drawable.foto10,
            R.drawable.foto11,
            R.drawable.foto12,
            R.drawable.foto13,
            R.drawable.foto14,
            R.drawable.foto15,
            R.drawable.foto16,
            R.drawable.foto17,
            R.drawable.foto18,
            R.drawable.foto19,
            R.drawable.foto20,
            R.drawable.foto21,
            R.drawable.foto22,
            R.drawable.foto23,
            R.drawable.foto24,
            R.drawable.foto25,
            R.drawable.foto26,
            R.drawable.foto27,
            R.drawable.foto28,
            R.drawable.foto29,
            R.drawable.foto30,
            R.drawable.foto31,
            R.drawable.foto32,
            R.drawable.foto33,
            R.drawable.foto34,
            R.drawable.foto35,
            R.drawable.foto36,
            R.drawable.foto37,
            R.drawable.foto38
        )

        // 2. Obtenemos la referencia al RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.image_recycler_view)

        // 3. Configuramos el LayoutManager (lista vertical)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. Creamos y asignamos el Adapter
        val adapter = ImageAdapter(imageList)
        recyclerView.adapter = adapter
    }
}
