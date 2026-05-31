package uce.edu.dos;

import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.dos.application.service.ControladorViajeService;
import uce.edu.dos.domain.model.ViajeTren;


@QuarkusMain
public class Principal {

    public static void main( String ... arg){
        Quarkus.run(App.class,arg);
    }

    public static class App implements QuarkusApplication{
        @Inject
        private ControladorViajeService service;

        @Override
        public int run(String... args) throws Exception {

            // creando
            ViajeTren tren1= new ViajeTren();
            tren1.setNombre("Tren-004");
            tren1.setVelocidadActual(20.0);
            tren1.setPrecioBoleto(2.0);
            tren1.setPasajeroBordo(2);
            tren1.setDestino("Loja");
            service.crrear(tren1);

            service.despacharTren(tren1);

            //typed
            System.out.println("TYPED");
            List <ViajeTren> v1= service.buscarPorDestino("Quito");
            for(ViajeTren ve: v1){
                System.out.println(ve);
            }

            //named
            System.out.println("NAMED");
            Double promedio= service.buscarPromedioVelocidad();
            System.out.println("Promedio de velocidad: "+ promedio);

            //native
            System.out.println("NATIVE");
            List <ViajeTren> v2= service.buscarPorDestinoNative("QUito");
            for(ViajeTren ve: v2){
                System.out.println(ve);
            }
            return 0;
        }

    }
}
