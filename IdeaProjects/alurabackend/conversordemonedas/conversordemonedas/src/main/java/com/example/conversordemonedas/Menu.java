package com.example.conversordemonedas;

import ch.qos.logback.core.joran.sanity.Pair;
import com.example.conversordemonedas.Model.Monedero;

import java.util.*;

public class Menu {


    public int elegirMenu(Scanner cin) {
        System.out.println("""
                ***************************************
                Bienvenido al convertidor de monedas
                1) Dólar            =>> Peso argentino
                2) Peso argentino   =>> Dólar
                3) Dólar            =>> Real brasileño
                4) Real brasileño   =>> Dólar
                5) Dólar            =>> Peso colombiano
                6) Peso colombiano  =>> Dólar
                7) Salir
                
                Elija una opción
                """);
        return cin.nextInt();
    }



    public void convertirMoneda(int opcion,
                                Scanner cin) {
        System.out.println("Ingrese el valor a convertir:");
        Double valor = cin.nextDouble();

        List<String> monedas = obtenerMonedas(opcion);
        Monedero mon = new Monedero();
        Double valor2 = mon.convertir(valor,monedas);
        String sd = "sdf";


        System.out.println(
                "El valor "+valor+
                " ["+monedas.getFirst()+"]" +
                " corresponde al valor de "+
                Math.round(valor2*100)/100.0 + " ["+monedas.getLast()+"]"
        );
    }



    private List<String> obtenerMonedas(int opcion) {
        if(opcion==1)     { return Arrays.asList("USD","ARS"); }
        else if(opcion==2){ return Arrays.asList("ARS","USD"); }
        else if(opcion==3){ return Arrays.asList("USD","BRL"); }
        else if(opcion==4){ return Arrays.asList("BRL","USD"); }
        else if(opcion==5){ return Arrays.asList("USD","COP"); }
        else              { return Arrays.asList("COP","USD"); }
    }
}
