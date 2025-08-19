package main.java.ao.com.mcali.domain;

import javax.persistence.*;

/**
 *
 * @author mcalinhiqui
 */

@Entity
@Table(name = "tb_tarefa")
public class Tarefa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 50, nullable = false, unique = true)
    private String titulo;
    
    @Column(length = 3000, nullable = true)
    private String descricao;
    
    @Enumerated(EnumType.STRING)
    @Column()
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

    public Long getId() {
        return id;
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
