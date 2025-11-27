package mx.tecnm.cdhidalgo.sicenetapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ImageAdapter(private val imageList: List<Int>) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    // Esta clase representa cada "fila" de nuestra lista. Mantiene la referencia al ImageView.
    class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.gallery_image)
    }

    // El RecyclerView llama a este método cuando necesita crear una nueva fila.
    // Aquí "inflamos" (creamos) el layout de nuestra fila (item_image.xml).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    // El RecyclerView llama a este método para poblar una fila con datos.
    // Aquí tomamos el ID de la imagen de nuestra lista y la asignamos al ImageView.
    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val imageResId = imageList[position]
        holder.imageView.setImageResource(imageResId)
    }

    // Simplemente le dice al RecyclerView cuántos ítems (imágenes) hay en total en la lista.
    override fun getItemCount(): Int {
        return imageList.size
    }
}
