package ar.edu.unahur.obj2.movilidad.Bicicletas;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.BateriaInsuficienteException;

public abstract class vehiculoElectrico extends Bicicleta {
    private Integer bateria = 100;
    private boolean pendienteDeRecarga = false;

    protected vehiculoElectrico(String codigo, double tarifaPorMinuto) {
        super(codigo, tarifaPorMinuto);
    }

    protected abstract Integer consumoPorMinuto();

    @Override
    protected void validarAlquiler(Integer minutos) {
        
        if (bateria < consumoPorMinuto() * minutos) {
            throw new BateriaInsuficienteException(
                "Batería insuficiente");
        }
    }

    @Override
    protected void consumirRecursos(Integer minutos) {
        bateria -= consumoPorMinuto() * minutos;     
    }

    public void recargar() {
        bateria = 100;
        pendienteDeRecarga = false;
    }

    public Integer getBateria() { return bateria; }
    public boolean estaPendienteDeRecarga() { return pendienteDeRecarga; }
    protected void marcarPendienteDeRecarga() { pendienteDeRecarga = true; }
}

