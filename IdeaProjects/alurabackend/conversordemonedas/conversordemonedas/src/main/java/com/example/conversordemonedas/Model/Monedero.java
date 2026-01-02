package com.example.conversordemonedas.Model;

import com.example.conversordemonedas.servicios.ConexionAPI;
import com.example.conversordemonedas.servicios.ConvierteDatos;

import java.util.List;

public class Monedero {
    private String URL = "https://v6.exchangerate-api.com/v6/39e0978bbe91af485dc6de4b/latest/USD";

    public Double convertir(Double valor, List<String> monedas) {
        ConexionAPI conexion = new ConexionAPI();
        var json = conexion.obtenerDatos(URL);
        ConvierteDatos obtenDatos = new ConvierteDatos();

        var cambios = obtenDatos.obtenerDatos(json,ConversionRate.class);

        Double rate;
        if( monedas.get(0).equals("USD") ) {
            rate = cambios.rates().get(monedas.getLast());
        }else{
            rate = 1/cambios.rates().get(monedas.getFirst());
        }

        return valor*rate;
    }


}
