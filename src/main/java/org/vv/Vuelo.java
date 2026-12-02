package org.vv;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Vuelo {
    private int id;
    private String origen;
    private String destino;
    private int plazas;
    private double precio;

    public Vuelo(String origen, String destino, int plazas, double precio) {
        this.origen = origen;
        this.destino = destino;
        this.plazas = plazas;
        this.precio = precio;
    }
}