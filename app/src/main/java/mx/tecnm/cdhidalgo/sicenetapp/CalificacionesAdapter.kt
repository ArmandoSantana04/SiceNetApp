package mx.tecnm.cdhidalgo.sicenetapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import mx.tecnm.cdhidalgo.sicenetapp.databinding.ItemCalificacionBinding

class CalificacionesAdapter(private val materias: List<Materia>) : RecyclerView.Adapter<CalificacionesAdapter.CalificacionViewHolder>() {

    // Esta clase interna representa una sola fila en la lista y sus vistas
    class CalificacionViewHolder(val binding: ItemCalificacionBinding) : RecyclerView.ViewHolder(binding.root)

    // Se llama cuando el RecyclerView necesita crear una nueva fila vacía
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalificacionViewHolder {
        val binding = ItemCalificacionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CalificacionViewHolder(binding)
    }

    // Se llama para rellenar una fila con los datos de una materia específica
    override fun onBindViewHolder(holder: CalificacionViewHolder, position: Int) {
        // Obtenemos la materia para esta fila
        val materia = materias[position]

        // Rellenamos las vistas (los TextViews) con los datos de la materia
        holder.binding.itemMateriaNombre.text = materia.nombre
        holder.binding.itemMateriaP1.text = materia.calificacionP1.toString()
        holder.binding.itemMateriaP2.text = materia.calificacionP2.toString()

        // Calculamos el promedio para esta fila y lo mostramos
        val promedio = (materia.calificacionP1 + materia.calificacionP2) / 2
        holder.binding.itemMateriaFinal.text = promedio.toString()
    }

    // Le dice al RecyclerView cuántas filas debe dibujar en total
    override fun getItemCount() = materias.size
}

