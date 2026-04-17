package br.com.digithink.dao;

import java.util.List;

import javax.persistence.EntityManager;

import br.com.digithink.modelo.Veiculo;

public class VeiculoDAO {

  public VeiculoDAO(){}

  EntityManager em;

  public VeiculoDAO(EntityManager em){
    this.em = em;
  }

  public List<Veiculo> listarVeiculos(){
    return em.createQuery("FROM Veiculo v", Veiculo.class).getResultList();
  }

  public void salvarVeiculo(Veiculo veiculo) {
    em.getTransaction().begin();
    em.persist(veiculo);
    em.getTransaction().commit();
    em.close();
  }

  public Veiculo buscarPorId(int codigoVeiculo){
    return em.find(Veiculo.class, codigoVeiculo);
  }

  public void deletarVeiculo(int idVeiculo){
    Veiculo veiculo = buscarPorId(idVeiculo);
    em.getTransaction().begin();
    em.remove(veiculo);
    em.getTransaction().commit(); 
    em.close();
  }

    public void atualizarVeiculo(Veiculo veiculo){
    em.getTransaction().begin();
    em.merge(veiculo);
    em.getTransaction().commit(); 
    em.close();
  }

}
