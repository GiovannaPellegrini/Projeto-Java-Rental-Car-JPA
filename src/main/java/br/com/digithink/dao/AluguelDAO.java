package br.com.digithink.dao;

import java.util.List;

import javax.persistence.EntityManager;

import br.com.digithink.modelo.Aluguel;

public class AluguelDAO {

    public AluguelDAO(){}
    
 
    
    public AluguelDAO(EntityManager em){
        this.em = em;
    }
    
    EntityManager em;


    public void salvarAlguel(Aluguel aluguel) {
        
        em.getTransaction().begin();
        em.persist(aluguel);
        em.getTransaction().commit(); 
        em.close();
    }

    public List<Aluguel> listarAlugueis(){
        return em.createQuery("FROM Aluguel a", Aluguel.class).getResultList();
    }

    public void deletarPorCodigoCliente(int idCliente){

        String jpqlDelete = "DELETE FROM Aluguel a WHERE a.cliente.id = :idCliente ";
        em.getTransaction().begin();
        em.createQuery(jpqlDelete)
        .setParameter("idCliente", idCliente)
        .executeUpdate();
        em.getTransaction().commit(); 
        em.close();
    }

    public void deletarPorCodigoVeiculo(int idVeiculo){
        String jpqlDelete = "DELETE FROM Aluguel a WHERE a.veiculo.id = :idVeiculo";
        em.getTransaction().begin();
        em.createQuery(jpqlDelete)
        .setParameter("idVeiculo", idVeiculo)
        .executeUpdate();
        em.getTransaction().commit(); 
        em.close();
    }
    public Aluguel buscarPorId(int idAluguel) {
        return em.find(Aluguel.class, idAluguel);
    }

    public void deletarAluguel(int idAluguel){
        Aluguel aluguel = buscarPorId(idAluguel);  
        em.getTransaction().begin();       
        em.remove(aluguel);
        em.getTransaction().commit();
        em.close();
    }


    public void atualizarAlguel(Aluguel aluguel) {
        em.getTransaction().begin();
        em.merge(aluguel);
        em.getTransaction().commit(); 
        em.close();
    }
}
