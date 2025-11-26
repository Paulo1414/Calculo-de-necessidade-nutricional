package com.example.mysqlconnection.model;


import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;
import org.apache.logging.log4j.message.Message;
import org.springframework.lang.NonNull;

import java.util.Date;

@Entity
public class Paciente {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;




    String nome;

    double idade;

    String genero;

    double altura;

    public void setIdade(double idade) {
        this.idade = idade;
    }

    double peso;
    double CAF;

    @Column(name = "calculo_calorico")
    double calculoCalorico;



    public double getCAF() {
        return CAF;
    }

    public void setCAF(double CAF) {
        this.CAF = CAF;
    }

    public double getCalculoCalorico() {
        return calculoCalorico;
    }

    public void setCalculoCalorico(double calculoCalorico) {
        this.calculoCalorico = calculoCalorico;
    }



    public double getResultado() {
        return resultado;
    }

    public void setResultado(double resultado) {
        this.resultado = resultado;
    }

    double resultado;


    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    Date dataCadastro;

    public Paciente() {
        super();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }


    public double getIdade() {
        return idade;
    }
}
