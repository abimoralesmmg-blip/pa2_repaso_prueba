package uce.edu.ec.domain.repository;

import java.time.LocalDate;
import java.util.List;

import uce.edu.ec.domain.model.Vehiculo;

public interface VehiculoRepository {

    //basico
    public void crear (Vehiculo vehiculo);
    public Vehiculo seleccionarPorId(Integer id);
    public void eliminar (Integer id);
    public void actualizar (Vehiculo vehiculo);

    //typed

    public List<Vehiculo> seleccionarPorTipo (String tipo);
    public List<Vehiculo> seleccionarPorRangoDePeaje(Double min, Double max);
    public List<Vehiculo> seleccionarVehiculoSinTag();
    public List <Vehiculo> seleccionarTodos();

    // named
    public List<Vehiculo> seleccionarPlacaDiferenteProvinciaNamed();
    public Double seleccionarRecaudacionTotalNamed();
    
    //native
    public List<Vehiculo> seleccionarPorProvinciaNative(String provincia);
    public List<Vehiculo> seleccionarPorFechaYPeajeAltoNative(LocalDate fecha, Double peajeMinimo);

}
