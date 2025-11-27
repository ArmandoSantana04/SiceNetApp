package mx.tecnm.cdhidalgo.sicenetapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView    import mx.tecnm.cdhidalgo.sicenetapp.databinding.ItemKardexBinding // <-- Usa el nuevo binding

class KardexAdapter(private val materias: List<Materia>) : RecyclerView.Adapter<KardexAdapter.KardexViewHolder>() {

    class KardexViewHolder(val binding: ItemKardexBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KardexViewHolder {
        val binding = ItemKardexBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KardexViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KardexViewHolder, position: Int) {
        val materia = materias[position]
        holder.binding.kardexMateriaNombre.text = materia.nombre

        // En el kardex, solo mostramos el promedio de la materia
        val promedio = (materia.calificacionP1 + materia.calificacionP2) / 2
        holder.binding.kardexMateriaCalif.text = promedio.toString()
    }

    override fun getItemCount() = materias.size
}




