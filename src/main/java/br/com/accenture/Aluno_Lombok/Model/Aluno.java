package br.com.accenture.Aluno_Lombok.Model;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data 
@AllArgsConstructor(access = AccessLevel.PRIVATE) 
@NoArgsConstructor
@Table(name = "aluno")
public class Aluno implements Serializable{
	
	
	// Número de versão da classe (usado na serialização)
	private static final long serialVersionUID = 1L;
	
	// Chave primária da tabela (gerada automaticamente)
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    
    // Coluna "nome", obrigatória (não pode ser nula)
    @Column(name="nome", nullable=false)
    private String nome;

    // Coluna "email", deve ser única
    @Column(name="email", unique=true)
    private String email;

    // Coluna "cpf", também única
    @Column(name="cpf", unique=true)
    private String cpf;

    // Data em que o registro foi criado
    @Column(name = "data_criacao", nullable = false)
    private Date dataCriacao;

    // Data em que o registro foi atualizado
    @Column(name = "data_atualizacao", nullable = false)
    private Date dataAtualizacao;

    // Antes de atualizar um registro, muda a data de atualização
    @PreUpdate
    public void preUpdate() {
        dataAtualizacao = new Date();
    }

    // Antes de salvar um novo registro, define as datas de criação e atualização
    @PrePersist
    public void prePersist() {
        final Date atual = new Date();
        dataCriacao = atual;
        dataAtualizacao = atual;
    }
    
}
