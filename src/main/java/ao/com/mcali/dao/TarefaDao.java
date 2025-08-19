package main.java.ao.com.mcali.dao;

import main.java.ao.com.mcali.domain.Tarefa;
import java.sql.SQLException;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import org.hibernate.exception.ConstraintViolationException;

/**
 *
 * @author mcalinhiqui
 */
public class TarefaDao implements ITarefaDao {

    @Override
    public Tarefa cadastrar(Tarefa tarefa) throws SQLException{
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TarefasJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();
        entityManager.persist(tarefa);
        entityManager.getTransaction().commit();

        entityManager.close();
        entityManagerFactory.close();

        return tarefa;
    }

    @Override
    public Tarefa consultar(Long id) throws SQLException{
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TarefasJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();
        Tarefa tarefa = entityManager.find(Tarefa.class, id);
        entityManager.getTransaction().commit();

        entityManager.close();
        entityManagerFactory.close();

        return tarefa;
    }

    @Override
    public Tarefa atualizar(Tarefa tarefa) throws SQLException{
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TarefasJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();
        tarefa = entityManager.merge(tarefa);
        entityManager.getTransaction().commit();

        entityManager.close();
        entityManagerFactory.close();
        
        return tarefa;
    }

    @Override
    public void deletar(Tarefa tarefa) throws SQLException{
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TarefasJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();
        tarefa = entityManager.merge(tarefa);
        entityManager.remove(tarefa);
        entityManager.getTransaction().commit();

        entityManager.close();
        entityManagerFactory.close();
    }

    @Override
    public List<Tarefa> consultarTodas() throws SQLException{
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("TarefasJPA");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();
        List<Tarefa> list = entityManager.createQuery("SELECT t FROM Tarefa t", Tarefa.class).getResultList();
        entityManager.getTransaction().commit();

        entityManager.close();
        entityManagerFactory.close();

        return list;
    }

}
