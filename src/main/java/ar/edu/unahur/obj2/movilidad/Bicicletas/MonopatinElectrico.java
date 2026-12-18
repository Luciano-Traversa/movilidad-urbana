package ar.edu.unahur.obj2.movilidad.Bicicletas;

public class MonopatinElectrico extends vehiculoElectrico {

    public MonopatinElectrico(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }
    @Override protected String prefijo() { return "MON"; }
    @Override protected int consumoPorMinuto() { return 2; }
    @Override protected int minutosFacturables(int minutos) { return Math.max(10, minutos); }

    @Override
    protected void despuesDeAlquilar() {
        if (getBateria() < 20) marcarPendienteDeRecarga();  
    }
}
