package com.mycompany.gerenciador_musica;

public class Musica {
    private String nome;
    private String artista;
    private String caminho;
    private String capa;   // nome do arquivo em resources, ex: "capa_hit.png"
    
    public Musica(String nome, String artista, String caminho){
        this.nome = nome;
        this.artista = artista;
        this.caminho = caminho;
    }

    public String getNome() {
        return nome;
    }

    public String getArtista() {
        return artista;
    }

    public String getCaminho() {
        return caminho;
    }
    
    @Override
    public String toString(){
        return nome + " - " + artista; 
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Musica)) return false;
        return java.util.Objects.equals(caminho, ((Musica) o).caminho);
    }

    public Musica(String nome, String artista, String caminho, String capa) {
        this(nome, artista, caminho);   // reaproveita o construtor de 3 parâmetros
        this.capa = capa;
    }

    public String getCapa() { return capa; }
}
