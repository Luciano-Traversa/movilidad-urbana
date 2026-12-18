package ar.edu.unahur.obj2.movilidad.Bicicletas;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.BateriaInsuficienteException;

public class BicicletaElectrica extends vehiculoElectrico {
    public BicicletaElectrica(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }
    @Override protected String prefijo() { return "ELE"; }
    @Override protected int consumoPorMinuto() { return 1; }
    @Override protected double cargoFijo() { return 300; }
}    

    

