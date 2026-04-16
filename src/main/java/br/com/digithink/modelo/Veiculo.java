package br.com.digithink.modelo;

import lombok.Getter;
import lombok.Setter;

public class Veiculo {

    public Veiculo(){
    }

    public Veiculo(Integer id){
        this.id = id;
    }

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