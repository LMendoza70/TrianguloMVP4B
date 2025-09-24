package com.example.triangulomvp4b

import com.example.triangulomvp4b.Presenter.TrianguloPresenter
import com.example.triangulomvp4b.View.TrianguloView

fun main(){
    var objeto= TrianguloView()
    var presentador= TrianguloPresenter(objeto)
    objeto.setPresenter(presentador)
    println("Punto de entrada...")
    objeto.inicio()
}