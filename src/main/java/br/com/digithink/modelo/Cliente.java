package br.com.digithink.modelo;

import lombok.Getter;
import lombok.Setter;


public class Cliente {

    public Cliente(){ 
    }

    public Cliente(Integer id){
        this.id = id;
    }

    @Getter @Setter
    private Integer id;

    @Getter @Setter
    private String nome;

    @Getter @Setter
    private Integer idade;

    @Getter @Setter
    private String telefone;

}
