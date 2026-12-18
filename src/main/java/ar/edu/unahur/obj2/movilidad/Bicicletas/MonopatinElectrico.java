package ar.edu.unahur.obj2.movilidad.Bicicletas;

public class MonopatinElectrico extends vehiculoElectrico {

    public MonopatinElectrico(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }
    @Override protected String prefijo() { return "MON"; }
    @Override protected Integer consumoPorMinuto() { return 2; }
    @Override protected Integer minutosFacturables(Integer minutos) { return Math.max(10, minutos); }

    @Override
    protected void despuesDeAlquilar() {
        if (getBateria() < 20) marcarPendienteDeRecarga();  
    }
}
