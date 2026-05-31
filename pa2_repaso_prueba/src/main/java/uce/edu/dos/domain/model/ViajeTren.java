package uce.edu.dos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="viaje_tren")
@NamedQuery(name="ViajeTren.calcularVelocidadPromedio", query ="SELECT AVG(v.velocidadActual) FROM ViajeTren v")
public class ViajeTren {

    @Id
    @SequenceGenerator(name="seq_tren_gen", sequenceName = "seq_viaje_tren", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tren_gen")
    @Column(name= "tren_id")
    private Integer idTren;

    @Column(name= "tren_nombre")
    private String nombre;

    @Column(name="tren_velocidad")
    private Double velocidadActual;

    @Column(name="tren_precio_boleto")
    private Double precioBoleto;

    @Column(name="tren_pasajeros")
    private Integer pasajeroBordo;

    @Column(name="tren_destino")
    private String destino;
    

    public ViajeTren() {
    }


    public ViajeTren(Integer idTren, String nombre, Double velocidadActual, Double precioBoleto, Integer pasajeroBordo,
            String destino) {
        this.idTren = idTren;
        this.nombre = nombre;
        this.velocidadActual = velocidadActual;
        this.precioBoleto = precioBoleto;
        this.pasajeroBordo = pasajeroBordo;
        this.destino = destino;
    }


    public Integer getIdTren() {
        return idTren;
    }


    public void setIdTren(Integer idTren) {
        this.idTren = idTren;
    }


    public Double getVelocidadActual() {
        return velocidadActual;
    }


    public void setVelocidadActual(Double velocidadActual) {
        this.velocidadActual = velocidadActual;
    }


    public Double getPrecioBoleto() {
        return precioBoleto;
    }


    public void setPrecioBoleto(Double precioBoleto) {
        this.precioBoleto = precioBoleto;
    }


    public Integer getPasajeroBordo() {
        return pasajeroBordo;
    }


    public void setPasajeroBordo(Integer pasajeroBordo) {
        this.pasajeroBordo = pasajeroBordo;
    }


    public String getDestino() {
        return destino;
    }


    public void setDestino(String destino) {
        this.destino = destino;
    }


    @Override
    public String toString() {
        return "ViajeTren [idTren=" + idTren + ", velocidadActual=" + velocidadActual + ", precioBoleto=" + precioBoleto
                + ", pasajeroBordo=" + pasajeroBordo + ", destino=" + destino + "]";
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
    

}
