package com.example.practicaacademica01.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.practicaacademica01.Alumno
import com.example.practicaacademica01.databinding.ItemAlumnoBinding

class AlumnoViewHolder(view: View): RecyclerView.ViewHolder(view) {

    val binding = ItemAlumnoBinding.bind(view)


    fun render(alumnoModel: Alumno){
        binding.tvAlumnoNombre.text = alumnoModel.alumno
        binding.tvCuenta.text = alumnoModel.cuenta
        binding.tvCorreo.text = alumnoModel.correo
        Glide.with(binding.ivAlumno.context).load(alumnoModel.image).into(binding.ivAlumno)
    }

}