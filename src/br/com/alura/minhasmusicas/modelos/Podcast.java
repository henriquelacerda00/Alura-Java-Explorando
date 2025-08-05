package br.com.alura.minhasmusicas.modelos;

public class Podcast extends Audio{
    private String descricao;
    private String apresentador;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    @Override
    public int getClassificacao() {
        if (getTotalCurtidas() > 500){
            return 10;
        }else {
            return 8;
        }
    }
}
