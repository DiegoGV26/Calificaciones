package com.example.calificaciones.ui.theme

class CLSCalificaciones
{
    var calificaciones = mutableListOf<Float>();

    fun IntroduceCalf(calificacion : Float)
    {
        calificaciones.add(calificacion);
    }
    fun Imprimir()
    {
        println("las calificaciones son: ");

        for (i in 1..calificaciones.size)
        {
            println("la calificacion ${i} es : ${calificaciones[i - 1]}");
        }
    }
    fun ContarRep()
    {
        var reprobada: Int=0;
        for(i in calificaciones)
        {
            if(i<7.0F)
            {
                reprobada++;
            }
        }
        println("el numero de calificaciones reprobadas es : ${reprobada}");
    }
    fun ContarApr()
    {
        var aprobada: Int=0;
        for(i in calificaciones)
        {
            if(i>=7.0F)
            {
                aprobada++;
            }
        }
        println("el numero de calificaciones aprobadas es : ${aprobada}");
    }
    fun CalcularPromedio()
    {
        var calificacion=calificaciones.average();
        var calf=String.format("%.2f",calificacion);
        println("el promedio de las calificaciones es : ${calificacion}");
    }
    fun CalcularCalfMax()
    {
        var max=calificaciones.maxOrNull();
        println("la calificacion maxima es : ${max}");
    }
    fun CalcularCalfMin()
    {
        var min=calificaciones.minOrNull();
        println("la calificacion minima es : ${min}");
    }
}