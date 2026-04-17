package br.com.digithink.dao;

import java.util.List;

import javax.persistence.EntityManager;

import br.com.digithink.modelo.Cliente;

public class ClienteDAO {

    //public ClienteDAO(){}

    
    public ClienteDAO(EntityManager em){
        this.em = em;
    }

    EntityManager em;
    
    /*Retorna a lista de clientes do banco de dados */
    public List<Cliente> listarClientes(){
        return em.createQuery("FROM Cliente c", Cliente.class).getResultList();
    }
 
    /*Salva um cliente */
    public void salvarCliente(Cliente cliente){
        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit(); //Continua gerenciado 
        em.close(); //Estado não gerenciado pelo JPA (detached)
        System.out.println(cliente);
    }

    public Cliente buscarPorId(int codigoCliente) {
        return em.find(Cliente.class, codigoCliente);
    }

    public void deletarCliente(Integer idCliente ){ 
        Cliente cliente = buscarPorId(idCliente);  
        em.getTransaction().begin();       
        em.remove(cliente);
        em.getTransaction().commit();
        em.close();
    }

    public void atualizarCliente(Cliente cliente){
        em.getTransaction().begin();
        em.merge(cliente);
        em.getTransaction().commit();
        em.close();
    }

}
