package model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Venda;

public class VendaDAO extends PersistenciaJPA {

    
    public List<Venda> listaVendas() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Venda> query = em.createQuery("SELECT v FROM Venda v", Venda.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close(); 
        }
    }

  
    public boolean persist(Venda venda) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            // Se a venda ainda não tem ID, é nova → persist()
            // Se já tem ID, é edição → merge()
            if (venda.getId() == 0) {
    em.persist(venda);
} else {
    em.merge(venda);
}

            em.getTransaction().commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
        }
    }

   
    public void remover(Venda v) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            // Busca a venda gerenciada antes de remover
            Venda vendaGerenciada = em.find(Venda.class, v.getId());
            if (vendaGerenciada != null) {
                em.remove(vendaGerenciada);
            } else {
                System.err.println("Venda não encontrada para remoção: " + v.getId());
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    
    public Venda findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Venda.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

   
    public String infoVenda(Venda v) {
        if (v == null) {
            return "Venda não encontrada.";
        }

        return "Data: " + v.getDataVenda() +
               "\nCliente: " + v.getCliente() +
               "\nVeículo: " + v.getVeiculo() +
               "\nVendedor: " + v.getVendedor() +
               "\nForma de pagamento: " + v.getFormaPgto() +
               "\nValor: R$ " + v.getValorVenda();
    }
}
