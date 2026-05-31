package uce.edu.dos.application.service;


import java.util.List;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import uce.edu.dos.domain.model.ViajeTren;
import uce.edu.dos.domain.repository.ProtocolosEstacion;
import uce.edu.dos.domain.repository.ViajeTrenRepository;
import uce.edu.dos.infraestructure.interceptor.SeguridadTren;


@Dependent
public class ControladorViajeService {

    @Inject
    private CajaNegra caja;

    @Inject
    private Instance<ProtocolosEstacion> protocolo;

    @Inject
    private ViajeTrenRepository service;

    @SeguridadTren
    public void despacharTren(ViajeTren tren){
       
        this.caja.registrarIngresos(tren);
         System.out.println("Registrando viaje");
        for( ProtocolosEstacion pro : protocolo){
            pro.accion();

        }
        this.service.guardar(tren);

        System.out.println("[BASE DE DATOS] Viaje del tren guardado con éxito.");
    }

    //basico
    public void crrear(ViajeTren tren){
        this.service.guardar(tren);
    }

    //typed
    public List<ViajeTren> buscarPorDestino (String destino){
        return this.service.seleccionarViajePorDestinoTyped(destino);
    }
    // named
    public Double buscarPromedioVelocidad(){
        return this.service.seleccionarPromedioVelocidad();
    }
    //native 
    public List<ViajeTren> buscarPorDestinoNative(String destino){
        return this.service.seleccionarPorDestinoNative(destino);
    }

}
