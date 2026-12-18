package ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago;

public class Efectivo implements MedioDePago {
   
    @Override
    public double abono(Double importeDescontado) {
       return importeDescontado;
    }
}
 


