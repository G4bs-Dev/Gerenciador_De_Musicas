package com.mycompany.gerenciador_musica;

import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas = new ArrayList<>();
    
    public Playlist(String nome){
        this.nome = nome;
    }
    
    public void adicionar(Musica m){
        musicas.add(m);
    }
    
    public void remover(Musica m){
        musicas.remove(m);
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }
    
    
}
