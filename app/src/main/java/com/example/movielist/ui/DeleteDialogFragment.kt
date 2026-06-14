package com.example.movielist.ui

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

// Dialog potwierdzenia usuniecia - pojawia sie po dlugim kliknieciu
class DeleteDialogFragment(
    private val movieTitle: String,
    private val onConfirm: () -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return AlertDialog.Builder(requireContext())
            .setMessage("Usunac \"$movieTitle\" z listy?")
            .setPositiveButton("Usun") { _, _ -> onConfirm() }
            .setNegativeButton("Anuluj", null)
            .create()
    }
}
