package uce.edu.dos.infraestructure.extension;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.dos.domain.repository.ProtocolosEstacion;

@ApplicationScoped
@Priority(1)
public class EncenderLuces implements ProtocolosEstacion{

    @Override
    public void accion() {
        System.out.println("--Encendiendo Luces--");
    }

}
