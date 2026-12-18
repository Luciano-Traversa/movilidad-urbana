package ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago;

public class BilleteraVirtual implements MedioDePago {
    public double abono(Double importeDescontado) { return importeDescontado * 0.95; }
}
