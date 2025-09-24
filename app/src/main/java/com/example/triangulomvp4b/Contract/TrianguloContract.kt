package com.example.triangulomvp4b.Contract

interface TrianguloContract {
    interface TrianguloView{
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro: Float)
        fun ShowTipoTriangulo(tipo: String)
        fun ShowError()
    }
    interface TrianguloModel{
        fun CalcularArea(lado1: Float,lado2: Float,lado3: Float): Float
        fun CalcularPerimetro(lado1: Float,lado2: Float,lado3: Float): Float
        fun CalcularTipoTriangulo(lado1: Float,lado2: Float,lado3: Float): String
        fun ValidarTriangulo(lado1: Float,lado2: Float,lado3: Float): Boolean
    }
    interface TrianguloPresenter{
        fun CalcularArea(lado1: Float,lado2: Float,lado3: Float)
        fun CalcularPerimetro(lado1: Float,lado2: Float,lado3: Float)
        fun CalcularTipoTriangulo(lado1: Float,lado2: Float,lado3: Float)
    }
}