package com.example.notesapp.presentation.noteslisting

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.NotesDI
import com.example.notesapp.R
import com.example.notesapp.data.NotesRepository
import com.example.notesapp.presentation.createnote.CreateNoteFragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class NoteListingFragment : Fragment() {

    private val adapter by lazy { NoteListingAdapter(
        onEditNote = {
            activity?.supportFragmentManager?.commit {
                replace<CreateNoteFragment>(R.id.fragmentContainerView, args = Bundle().apply {
                    putParcelable("note", it)
                })
                    .addToBackStack("createNote")
            }
        },
        onDeleteNote = {
            notesListingViewmodel.deleteNote(it)
            updateData()
        }
    )
    }
    private val notesListingViewmodel: NoteListingViewmodel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return layoutInflater.inflate(R.layout.fragement_notes_listing,container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        handelClickListener(view)

        val desc = NotesDI.getSharedPref().getString("description", "")
        view.findViewById<TextView>(R.id.tvDesc).text = desc ?: ""
        initViews()

        updateData()
    }

    private fun updateData() {
        notesListingViewmodel.getNotesV2 {
            adapter.update(it)
        }
    }

    private fun initViews() {
        val rvNotes = view?.findViewById<RecyclerView>(R.id.rvNotes)
        rvNotes?.apply {
            adapter = this@NoteListingFragment.adapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    fun handelClickListener(view: View){
        val addButton=view.findViewById<FloatingActionButton>(R.id.addNote)
        addButton.setOnClickListener{
            activity?.supportFragmentManager?.commit {
                replace<CreateNoteFragment>(R.id.fragmentContainerView).addToBackStack("createNote")
            }
        }
    }
}