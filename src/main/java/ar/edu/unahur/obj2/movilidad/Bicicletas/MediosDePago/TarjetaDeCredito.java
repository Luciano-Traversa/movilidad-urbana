package ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago;

public class TarjetaDeCredito implements MedioDePago {
    public double abono(Double importeDescontado) { return importeDescontado * 1.10; }
}
