package ar.edu.unahur.obj2.movilidad.Bicicletas.Alquiler;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Bicicleta;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario.Usuario;

public class Alquiler {
    private final Usuario usuario;
    private final Bicicleta vehiculo;
    private final Integer minutos;
    private final double importe;
    private final String comprobante;

    public Alquiler(Usuario usuario, Bicicleta vehiculo, Integer minutos, double importe, String comprobante) {
        this.usuario = usuario;
        this.vehiculo = vehiculo;
        this.minutos = minutos;
        this.importe = importe;
        this.comprobante = comprobante;
    }

    public Usuario getUsuario() { return usuario; }
    public Bicicleta getVehiculo() { return vehiculo; }
    public Integer getMinutos() { return minutos; }
    public Double getImporte() { return importe; }
    public String getComprobante() { return comprobante; }
}

