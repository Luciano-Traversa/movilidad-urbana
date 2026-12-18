package ar.edu.unahur.obj2.movilidad.Bicicletas;

public class BicicletaElectrica extends vehiculoElectrico {
    public BicicletaElectrica(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }
    @Override protected String prefijo() { return "ELE"; }
    @Override protected Integer consumoPorMinuto() { return 1; }
    @Override protected Double cargoFijo() { return 300.0; }
}    

    

