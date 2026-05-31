package uce.edu.ec.application.service;

import java.time.LocalDate;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.domain.model.Vehiculo;
import uce.edu.ec.infraestructure.VehiculoRepositoryImpl;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl impl;

    //basicos
    public void guardar (Vehiculo vehiculo){
        this.impl.crear(vehiculo);
    }

    public Vehiculo buscarPorId (Integer id){
        return this.impl.seleccionarPorId(id);
    }

    public void remover (Integer id){
        this.impl.eliminar(id);
    }

    public void actualizar(Vehiculo vehiculo){
        this.impl.actualizar(vehiculo);
    }

    //typed
    public List<Vehiculo> buscarPorTipo(String Tipo){
        return this.impl.seleccionarPorTipo(Tipo);
    }
    public List <Vehiculo> buscarPorRangoDePeaje(Double min, Double max){
        return this.impl.seleccionarPorRangoDePeaje(min, max);
    }

    public List <Vehiculo> buscarVehiculoSinTag(){
        return this.impl.seleccionarVehiculoSinTag();
    }

    public List<Vehiculo> buscarTodos(){
        return this.impl.seleccionarTodos();
    }

    // named
    public List<Vehiculo> buscarPlacaDiferenteProvinciaNamed(){
        return this.impl.seleccionarPlacaDiferenteProvinciaNamed();
    }

    public Double buscarRecaudacionTotalNamed(){
        return this.impl.seleccionarRecaudacionTotalNamed();
    }

    //native
    public List<Vehiculo> buscarPorProvinciaNative(String provincia){
        return this.impl.seleccionarPorProvinciaNative(provincia);
    }

    public List<Vehiculo> buscarPorFechaYPeajeAltoNative(LocalDate fecha, Double peaje){
        return this.impl.seleccionarPorFechaYPeajeAltoNative(fecha, peaje);
    }
}
