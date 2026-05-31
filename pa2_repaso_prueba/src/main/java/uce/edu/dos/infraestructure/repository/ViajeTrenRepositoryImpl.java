package uce.edu.dos.infraestructure.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.dos.domain.model.ViajeTren;
import uce.edu.dos.domain.repository.ViajeTrenRepository;

@ApplicationScoped
@Transactional
public class ViajeTrenRepositoryImpl implements ViajeTrenRepository{

    @Inject
    private EntityManager em;

    @Override
    public void guardar(ViajeTren tren) {
        this.em.persist(tren);
    }

    //typed
    @Override
    public List<ViajeTren> seleccionarViajePorDestinoTyped(String destino) {
        TypedQuery <ViajeTren> myQuery= this.em.createQuery("SELECT v FROM ViajeTren v WHERE LOWER(v.destino) = LOWER(:dest)", ViajeTren.class );
        myQuery.setParameter("dest", destino);
        return myQuery.getResultList();
        }

        //named
    @Override
    public Double seleccionarPromedioVelocidad() {
        TypedQuery <Double> myQuery= this.em.createNamedQuery("ViajeTren.calcularVelocidadPromedio",Double.class);
        return myQuery.getSingleResult();
    }

    @Override
    public List<ViajeTren> seleccionarPorDestinoNative(String destino) {
        Query query = this.em.createNativeQuery("SELECT * FROM viaje_tren WHERE LOWER(tren_destino) = LOWER(:destino)",ViajeTren.class);
        query.setParameter("destino",destino);
        return query.getResultList();

    }
    }


