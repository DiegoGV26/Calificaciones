package com.example.calificaciones

import com.example.calificaciones.ui.theme.CLSCalificaciones

fun main ()
{
    val calf = CLSCalificaciones();

    println("captura las calificaciones...");
    for(i in 1..7)
    {
        println("captura la calificacion : ${i}");
        val calificacion=readln().toFloat();
        calf.IntroduceCalf(calificacion);
    }

    calf.Imprimir();
    println("PROMEDIO: ");
    calf.CalcularPromedio();
    println("REPROBADAS: ");
    calf.ContarRep();
    println("APROBADAS: ");
    calf.ContarApr();
    println("CALIFICACION MAXIMA: ");
    calf.CalcularCalfMax();
    println("CALIFICACION MINIMA: ");
    calf.CalcularCalfMin();
}