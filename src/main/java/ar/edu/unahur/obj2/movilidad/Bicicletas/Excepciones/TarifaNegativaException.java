package ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones;

public class TarifaNegativaException extends RuntimeException {
    public TarifaNegativaException(String message) {
        super(message);
    }
}
