package ar.edu.unahur.obj2.movilidad.Bicicletas;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Alquiler.Alquiler;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.MinutosInvalidosException;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.TarifaNegativaException;
import ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago.MedioDePago;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario.Usuario;

public abstract class Bicicleta {
    private final String codigo;
    private final Double tarifaPorMinuto;
    private Integer cantidadAlquileres = 0;

    protected Bicicleta(String codigo, double tarifaPorMinuto) {
        if (tarifaPorMinuto < 0) {
            throw new TarifaNegativaException("La tarifa por minuto no puede ser negativa");
        }
        this.codigo = codigo;
        this.tarifaPorMinuto = tarifaPorMinuto;
    }

    public String getCodigo() { return codigo; }

    public Double getTarifaPorMinuto() { return tarifaPorMinuto; }

    public Integer getCantidadAlquileres() { return cantidadAlquileres; }

    
    public final Alquiler alquilar(Usuario usuario, int minutos, MedioDePago medio) {
        
        if (minutos <= 0) {
            throw new MinutosInvalidosException("Los minutos deben ser mayores a cero");
        }
        validarAlquiler(minutos);

        
        Double base = tarifaPorMinuto * minutosFacturables(minutos) + cargoFijo();
        Double total = medio.abono(usuario.aplicarDescuentoDelPlan(base));

        consumirRecursos(minutos);
        cantidadAlquileres++;
        String comprobante = "ALQ-" + prefijo() + "-" + cantidadAlquileres;

        Alquiler alquiler = new Alquiler(usuario, this, minutos, total, comprobante);
        usuario.registrar(alquiler);
        despuesDeAlquilar();
        return alquiler;
    }

    
    protected abstract String prefijo();

    
    protected void validarAlquiler(Integer minutos) { }
    protected Integer minutosFacturables(Integer minutos) { return minutos; }
    protected Double cargoFijo() { return 0.0; }
    protected void consumirRecursos(Integer minutos) { }
    protected void despuesDeAlquilar() { }

}


