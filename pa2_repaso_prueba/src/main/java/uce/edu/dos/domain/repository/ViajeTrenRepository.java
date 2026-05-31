package uce.edu.dos.domain.repository;

import java.util.List;

import uce.edu.dos.domain.model.ViajeTren;

public interface ViajeTrenRepository {

    public void guardar(ViajeTren tren);

    //typed
    public List<ViajeTren> seleccionarViajePorDestinoTyped(String destino);

    //named
    public Double seleccionarPromedioVelocidad();

    //native
    public List<ViajeTren> seleccionarPorDestinoNative(String destino);


}
