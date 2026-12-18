package ar.edu.unahur.obj2.movilidad.Bicicletas;

public class BicicletaComun extends Bicicleta {
    public BicicletaComun(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }
    @Override protected String prefijo() { return "BIC"; }
}
