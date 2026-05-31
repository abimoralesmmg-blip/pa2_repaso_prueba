package uce.edu.dos.infraestructure.interceptor;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.dos.domain.model.ViajeTren;

@SeguridadTren
@Interceptor
@Priority(1)
public class InterceptorSeguridadTren {

    @AroundInvoke
    public Object validar(InvocationContext context ) throws Exception{

        ViajeTren tren = (ViajeTren)context.getParameters()[0];

        if(tren.getPasajeroBordo()==0 || tren.getVelocidadActual()>120.0){
            System.out.println("FRENADO DE EMERGENCIA ACTIVADO: Tren vacío o exceso de velocidad");
            return null;
        }else{
            System.out.println("VERIFICACION DE SEGURIDAD");
            return context.proceed();
        }
    }

}
