package com.example.triangulomvp4b.Presenter

import com.example.triangulomvp4b.Contract.TrianguloContract
import com.example.triangulomvp4b.Model.TrianguloModel

class TrianguloPresenter(private val vista: TrianguloContract.TrianguloView): TrianguloContract.TrianguloPresenter {

    private val modelo: TrianguloContract.TrianguloModel= TrianguloModel()



    override fun CalcularArea(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.ValidarTriangulo(lado1,lado2,lado3)){
            val area= modelo.CalcularArea(lado1,lado2,lado3)
            vista.ShowArea(area)
        }else{
            vista.ShowError()
        }
    }

    override fun CalcularPerimetro(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.ValidarTriangulo(lado1,lado2,lado3)){
            val perimetro= modelo.CalcularPerimetro(lado1,lado2,lado3)
            vista.ShowPerimetro(perimetro)
        }else{
            vista.ShowError()
        }
    }

    override fun CalcularTipoTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ) {
        if(modelo.ValidarTriangulo(lado1,lado2,lado3)){
            val tipo=modelo.CalcularTipoTriangulo(lado1,lado2,lado3)
            vista.ShowTipoTriangulo(tipo)
        }else{
            vista.ShowError()
        }
    }

}