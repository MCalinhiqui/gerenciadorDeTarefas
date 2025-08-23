package ao.com.mcali.domain;

import dev.morphia.*;
import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;

/**
 *
 * @author mcalinhiqui
 */
@Entity(value = "DB_Tarefa")
public class Tarefa {
    @Id
    private Object id;

    private String titulo;

    private String descricao;

    private Estado estado;

    private enum Estado{
        PENDENTE, CONCLUIDA, ANULADA
    };

    public Tarefa() {
    }

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.estado = Estado.PENDENTE;
    }

    public String getId() {
        return id.toString();
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getEstado() {
        return estado.name();
    }

    public void setEstado(String estado) {
        if (Estado.PENDENTE.name().equals(estado))
            this.estado = Estado.PENDENTE;
        else if (Estado.CONCLUIDA.name().equals(estado))
            this.estado = Estado.CONCLUIDA;
        else if (Estado.ANULADA.name().equals(estado))
            this.estado = Estado.ANULADA;
    }

    @Override
    public String toString() {
        return "Tarefa{" + "id=" + id + ", titulo=" + titulo + ", descricao=" + descricao + ", estado=" + estado + '}';
    }    
}
