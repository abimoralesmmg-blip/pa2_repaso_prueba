package uce.edu.ec.infraestructure;

import java.time.LocalDate;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Vehiculo;
import uce.edu.ec.domain.repository.VehiculoRepository;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager em;

    //basicos
    @Override
    public void crear(Vehiculo vehiculo) {
        this.em.persist(vehiculo);
    }

    @Override
    public Vehiculo seleccionarPorId(Integer id) {
        return this.em.find(Vehiculo.class, id);
    }
      @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id));
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.em.merge(vehiculo);
    }

    //Typed

    @Override
    public List<Vehiculo> seleccionarPorTipo(String tipo) {
        TypedQuery <Vehiculo> myQuery = this.em.createQuery("SELECT v FROM Vehiculo v WHERE LOWER(v.tipo) = LOWER(:tipo)", Vehiculo.class);
        myQuery.setParameter("tipo",tipo);
        return myQuery.getResultList();
    }

    @Override
    public List<Vehiculo> seleccionarPorRangoDePeaje(Double min, Double max) {
        TypedQuery <Vehiculo> myQuery = this.em.createQuery("SELECT v FROM Vehiculo v WHERE v.valorPeaje BETWEEN :min AND :max", Vehiculo.class);
        myQuery.setParameter("min",min);
        myQuery.setParameter("max",max);
        return myQuery.getResultList();
    }

    @Override
    public List<Vehiculo> seleccionarVehiculoSinTag() {
        TypedQuery <Vehiculo> mQuery = this.em.createQuery("SELECT v FROM Vehiculo v WHERE v.tagDispositivo IS NULL", Vehiculo.class);
        return mQuery.getResultList();
    }

    @Override
    public List<Vehiculo> seleccionarTodos() {
        TypedQuery <Vehiculo> mQuery = this.em.createQuery("SELECT v FROM Vehiculo v", Vehiculo.class);
        return mQuery.getResultList();
    }

    // namedQuery

    @Override
    public List<Vehiculo> seleccionarPlacaDiferenteProvinciaNamed() {
        TypedQuery <Vehiculo> myQuery= this.em.createNamedQuery("Vehiculo.buscarPlacasDiferentesProvincia", Vehiculo.class);
        return myQuery.getResultList();
    }

    @Override
    public Double seleccionarRecaudacionTotalNamed() {
        TypedQuery <Double> myQuery = this.em.createNamedQuery("Vehiculo.calcularRecaudacionTotal",Double.class);
        return myQuery.getSingleResult();

    }

    //native

    @Override
    @SuppressWarnings("unchecked")
    public List<Vehiculo> seleccionarPorProvinciaNative(String provincia) {
        
        Query query = this.em.createNativeQuery("SELECT * FROM vehiculo  WHERE LOWER(vehi_provincia) = LOWER(:provincia)", Vehiculo.class);
        query.setParameter("provincia", provincia);
        return query.getResultList();
    }

    
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Vehiculo> seleccionarPorFechaYPeajeAltoNative(LocalDate fecha, Double peajeMinimo) {
        Query query= this.em.createNativeQuery(" SELECT * FROM vehiculo WHERE vehi_fecha_paso > :fecha AND vehi_valor_peaje >= :peaje",Vehiculo.class);
        query.setParameter("fecha",fecha);
        query.setParameter("peaje",peajeMinimo);
        return query.getResultList();
    }

    
    
  

}
