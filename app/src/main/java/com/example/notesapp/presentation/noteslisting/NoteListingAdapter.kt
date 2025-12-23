package com.example.notesapp.presentation.noteslisting

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.R
import com.example.notesapp.data.model.Note
import com.squareup.picasso.Picasso

class NoteListingAdapter(
    private val onEditNote: (Note) -> Unit,
    private val onDeleteNote: (Note) -> Unit
): RecyclerView.Adapter<NoteListingAdapter.ViewHolder>(){
    private val list = arrayListOf<Note>()

    fun update(notes: List<Note>) {
        list.clear()
        list.addAll(notes)
        notifyDataSetChanged()
    }
    

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_notes,parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
      return   list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position],
            onEditNote = {
                onEditNote(list[position])
            },
            onDeleteNote = {
                onDeleteNote(list[position])
            }
            )
    }

    class ViewHolder(private val view: View): RecyclerView.ViewHolder(view) {
        
        fun bind(note: Note, onEditNote: () -> Unit, onDeleteNote:()-> Unit) {
            view.findViewById<TextView>(R.id.title).text  = note.title
            view.findViewById<TextView>(R.id.description).text  = note.description
view.findViewById<Button>(R.id.edit).setOnClickListener {
    onEditNote()
}
            view.findViewById<Button>(R.id.delete).setOnClickListener { onDeleteNote() }
            val imangeView = view.findViewById<ImageView>(R.id.image_view)
            Picasso.get()
                .load("https://www.geeksforgeeks.org/wp-content/uploads/gfg_200X200-1.png")
                .into(imangeView);
        }
    }
}