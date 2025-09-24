package com.example.triangulomvp4b.View

import com.example.triangulomvp4b.Contract.TrianguloContract

class TrianguloView: TrianguloContract.TrianguloView {

    private lateinit var presnter: TrianguloContract.TrianguloPresenter

    fun setPresenter(presentador: TrianguloContract.TrianguloPresenter){
        presnter=presentador
    }

    fun inicio(){
        println("--- Claculadora de Triangulos ---")
        println("Captura el lado 1...")
        val l1=readln().toFloat()
        println("Captura el lado 2...")
        val l2=readln().toFloat()
        println("Captura el lado 3...")
        val l3=readln().toFloat()

        println("... Menu de opciones ...")
        println("[1] Calcular Area...")
        println("[2] Calcular Perimetro...")
        println("[3] Calcular tipo de Triangulo...")
        println("[4] Salir")
        val op: String =readln().toString()

        when(op){
            "1"->presnter.CalcularArea(l1,l2,l3)
            "2"->presnter.CalcularPerimetro(l1,l2,l3)
            "3"->presnter.CalcularTipoTriangulo(l1,l2,l3)
            "4"->return
        }
    }

    override fun ShowArea(area: Float) {
        println("El Area del Triangulo es : ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perimetro del Triangulo es : ${perimetro}")
    }

    override fun ShowTipoTriangulo(tipo: String) {
        println("El tipo de Triangulo es : ${tipo}")
    }

    override fun ShowError() {
        println("Los lados capturados no forman un triangulo...")
    }
}