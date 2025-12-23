package com.example.notesapp.presentation.createnote

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.viewModels
import com.example.notesapp.R
import com.example.notesapp.data.model.Note

class CreateNoteFragment : Fragment() {


    private val viewModel: CreateNoteViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_create_note, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val existingNote = arguments?.getParcelable<Note>("note")

        val etTitle =view.findViewById<EditText>(R.id.etTitle)
        val etDescription =view.findViewById<EditText>(R.id.etDescription)
        val  btnSave =view.findViewById<Button>(R.id.save)

        etTitle.setText(existingNote?.title.orEmpty())
        etDescription.setText(existingNote?.description.orEmpty())
        if(existingNote == null) btnSave.text = "Save" else "Update"

        btnSave.setOnClickListener {
            // extract title and description sent by user
            val title =etTitle.text.toString()
            val description =etDescription.text.toString()

            if (existingNote == null) {
                viewModel.addNote(Note(title, description))
            } else {
                viewModel.updateNote(existingNote.copy(
                    title = title,
                    description = description
                ))
            }



            // close the current screen
            activity?.supportFragmentManager?.popBackStack()
        }
}
}



