package uce.edu.ec;

import java.time.LocalDate;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.application.service.VehiculoService;
import uce.edu.ec.domain.model.Vehiculo;
import uce.edu.ec.domain.repository.VehiculoRepository;


public class Main {

    public static void main(String ...arg){
        Quarkus.run(App.class,arg);

    }

    public static class App implements QuarkusApplication {

         @Inject
         private VehiculoService service;

        @Override
        public int run(String... args) throws Exception {

            Vehiculo vehi1 = new Vehiculo();
            vehi1.setPlaca("bbbb-000");
            vehi1.setTipo("Carro");
            vehi1.setFechaPaso(LocalDate.of(2010, 01, 02));
            vehi1.setProvincia("Pichincha");
            vehi1.setValorPeaje(20.0);
            vehi1.setTagDispositivo(null);
            this.service.guardar(vehi1);

            Vehiculo vehi2 = new Vehiculo();
            vehi2.setPlaca("bbbb-000");
            vehi2.setTipo("Carro");
            vehi2.setFechaPaso(LocalDate.of(2020, 01, 02));
            vehi2.setProvincia("Pichincha");
            vehi2.setValorPeaje(20.0);
            vehi2.setTagDispositivo("TAG-1212");
            this.service.guardar(vehi2);
           
            //typed
            System.out.println("TYPED");

            System.out.println("Seleccionar por tipo");
            List <Vehiculo> v1= service.buscarPorTipo("Carro");
            for( Vehiculo ve : v1){
                System.out.println(ve);
            }

            System.out.println("seleccionar por Rango de peaje");
            List<Vehiculo> v2= service.buscarPorRangoDePeaje(5.0,20.0);
            for (Vehiculo ve: v2){
                System.out.println(ve);
            }

            System.out.println("Seleccionar vehiculo sin tag");
            List<Vehiculo> v3= service.buscarVehiculoSinTag();
            for( Vehiculo ve: v3){
                System.out.println(ve);
            }

            //basicos
            System.out.println("BASICOS");

            System.out.println("Seleccionar por id");
            Vehiculo vehiculo = service.buscarPorId(2);
            System.out.println(vehiculo);

            System.out.println("Eliminar 2");
            this.service.remover(2);

            System.out.println("Actualizar");
            Vehiculo act= new Vehiculo();
            act.setPlaca("bb44-000");
            act.setTipo("Camion");
            act.setFechaPaso(LocalDate.of(2020, 01, 02));
            act.setProvincia("Pichincha");
            act.setValorPeaje(20.0);
            act.setTagDispositivo("TAG-1212");
            this.service.guardar(act);

            this.service.actualizar(act);
            

            System.out.println("Mostrar todos");
            List <Vehiculo> v4= service.buscarTodos();
            for(Vehiculo ve :v4){
                System.out.println(ve);
            }

            //named
            System.out.println("NAMED");


            System.out.println("Buscar placa Diferente a la Provincia");
            List< Vehiculo> v5 = service.buscarPlacaDiferenteProvinciaNamed();
            for( Vehiculo ve: v5){
                System.out.println(ve);
            }

            System.out.println("Recaudacion Total");
            Double total= service.buscarRecaudacionTotalNamed();
            System.out.println(total);

            //native

            System.out.println("NATIVE");

            System.out.println("Buscar por provincia");
            List< Vehiculo> v6 = service.buscarPorProvinciaNative("Pichincha");
            for( Vehiculo ve: v6){
                System.out.println(ve);
            }

            System.out.println("Buscar por FECHA Y PEAJE ALTO");
            List< Vehiculo> v7 = service.buscarPorFechaYPeajeAltoNative(LocalDate.of(2015, 01  , 01),15.0);

            for( Vehiculo ve: v7){
                System.out.println(ve);
            }

            return 0;
        }

    }


}
