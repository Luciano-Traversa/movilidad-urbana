package ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario;

public interface Plan {
     Double aplicarDescuento(double importeBase);
     default void validarPara(Usuario usuario) { }
}
