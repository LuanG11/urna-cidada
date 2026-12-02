package br.edu.urnacidada.modelo;

public class Prefeito extends Candidato {
    public Prefeito(int numero, String nome, String sigla, String partido, String imagemPath) {
        super(numero, nome, sigla, partido, imagemPath);
    }

   
    public Prefeito(int numero, String nome, String partido) {
        this(numero, nome, "", partido, "");
    }

    @Override
    public String getCargo() { return "Prefeito"; }
}
