package uce.edu.dos.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.dos.domain.model.ViajeTren;

@ApplicationScoped
public class CajaNegra {

    private double precioTotal=0.0;
    
    
    public synchronized void registrarIngresos(ViajeTren tren){

        double vendidos= tren.getPasajeroBordo()*tren.getPrecioBoleto();
        this.precioTotal+=vendidos;
        System.out.println("[CAJA NEGRA] Acumulado global de ingresos en la flota: $" + this.precioTotal);

    }

}
