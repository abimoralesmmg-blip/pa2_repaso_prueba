package uce.edu.ec.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name ="vehiculo")
//named
@NamedQueries({
    @NamedQuery(name ="Vehiculo.buscarPlacasDiferentesProvincia", query= "SELECT v FROM Vehiculo v WHERE v.placa <> v.provincia"),
    @NamedQuery( name= "Vehiculo.calcularRecaudacionTotal", query= "SELECT SUM(v.valorPeaje) FROM Vehiculo v")
})
public class Vehiculo {

    @Id
    @SequenceGenerator(name ="seq_vehiculo_generador",sequenceName = "seq_vehiculo, allocationSize=1")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculo_generador")
    @Column(name="vehi_id")
    private Integer id;

    @Column(name="vehi_placa")
    private String placa;

    @Column(name= "vehi_tipo")
    private String tipo;

    @Column(name="vehi_fecha_paso")
    private LocalDate fechaPaso;

    @Column(name="vehi_provincia")
    private String provincia;

    @Column(name="vehi_valor_peaje")
    private Double valorPeaje;

    @Column(name= "vehi_tag")
    private String tagDispositivo;

    
    public Vehiculo() {
    }


    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getPlaca() {
        return placa;
    }


    public void setPlaca(String placa) {
        this.placa = placa;
    }


    public LocalDate getFechaPaso() {
        return fechaPaso;
    }


    public void setFechaPaso(LocalDate fechaPaso) {
        this.fechaPaso = fechaPaso;
    }


    public String getProvincia() {
        return provincia;
    }


    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }


    public Double getValorPeaje() {
        return valorPeaje;
    }


    public void setValorPeaje(Double valorPeaje) {
        this.valorPeaje = valorPeaje;
    }


    public String getTagDispositivo() {
        return tagDispositivo;
    }


    public void setTagDispositivo(String tagDispositivo) {
        this.tagDispositivo = tagDispositivo;
    }

     public String getTipo() {
        return tipo;
    }


    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", tipo=" + tipo + ", fechaPaso=" + fechaPaso
                + ", provincia=" + provincia + ", valorPeaje=" + valorPeaje + ", tagDispositivo=" + tagDispositivo
                + "]";
    }

   

   


    
    
    

}
