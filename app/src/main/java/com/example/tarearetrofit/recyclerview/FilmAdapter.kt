package com.example.tarearetrofit.recyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tarearetrofit.databinding.FilmLayoutBinding
class FilmAdapter(val context: Context, var items: List<Film>): RecyclerView.Adapter<FilmAdapter.FilmViewHolder>() {
    private lateinit var mListener: OnItemClickListener


    interface OnItemClickListener {
        fun onItemClick(position: Int)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FilmViewHolder {


        val binding = FilmLayoutBinding.inflate(LayoutInflater.from(context), parent, false)
        return FilmViewHolder(context, binding)
    }

    override fun getItemCount(): Int {
        return items.size
    }


    override fun onBindViewHolder(
        holder: FilmViewHolder,
        position: Int
    ) {
        holder.bind(position,items[position])
    }


    class FilmViewHolder(val context: Context, val binding: FilmLayoutBinding): RecyclerView.ViewHolder(binding.root)
    {
        fun bind(position: Int, film: Film)
        {
            binding.nombre.text = film.title
        }
    }
}