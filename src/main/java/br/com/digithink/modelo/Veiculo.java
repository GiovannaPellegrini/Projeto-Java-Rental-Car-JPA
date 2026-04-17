package br.com.digithink.modelo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_veiculo")
public class Veiculo {

    public Veiculo(){
    }

    public Veiculo(Integer id){
        this.id = id;
    }
    
    public Veiculo(String marca, String nome, Integer anoFabricacao, Double valorDiaria) {
        this.marca = marca;
        this.nome = nome;
        this.anoFabricacao = anoFabricacao;
        this.valorDiaria = valorDiaria;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter
    private Integer id;

    @Getter @Setter
    private String marca;

    @Getter @Setter
    private String nome;

    @Getter @Setter
    private Integer anoFabricacao;
    
    @Getter @Setter
    private Double valorDiaria;


}