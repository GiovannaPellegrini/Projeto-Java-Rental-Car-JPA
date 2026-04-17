package br.com.digithink.modelo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_alugueis")
public class Aluguel {

    public Aluguel() {
    }

    public Aluguel(Integer id) {
        this.id = id;
    }

    public Aluguel(Cliente cliente, Veiculo veiculo, Integer quantidadeDias, Double valorTotal) {
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.quantidadeDias = quantidadeDias;
        this.valorTotal = valorTotal;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter
    private Integer id;

    @ManyToOne
    @Getter @Setter
    private Cliente cliente;

    @ManyToOne
    @Getter @Setter
    private Veiculo veiculo;

    @Getter @Setter
    private Integer quantidadeDias;

    @Getter @Setter
    private Double valorTotal;

}



    

