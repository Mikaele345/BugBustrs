package br.edu.ifpb.academico.entity;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@SuppressWarnings("serial")
@Entity
@Table(name = "TB_EMPREGADO")
public class Empregado implements Serializable {

    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Nome do Empregado Obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "Email Obrigatório")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Cargo Obrigatório")
    @Column(nullable = false)
    private String cargo;

    @Column(nullable = false)
    private Double salario;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_de_admissao", nullable = false)
    private Date dataDeAdmissao;

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public Date getDataAdmissao() {
        return dataDeAdmissao;
    }
    public void setDataAdmissao(Date dataAdmissao) {
        this.dataDeAdmissao = dataAdmissao;
    }
}
