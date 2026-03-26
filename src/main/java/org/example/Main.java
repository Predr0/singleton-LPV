package org.example;

public class Main {
    public static void main(String[] args) {
        PlayerMusica playerNaHome = PlayerMusica.getInstance();
        PlayerMusica playerNoPerfil = PlayerMusica.getInstance();

        playerNaHome.setMusicaAtual("Não Uso Sapato - CBJR");

        System.out.println("Música na Home: " + playerNaHome.getMusicaAtual());
        System.out.println("Música no Perfil: " + playerNoPerfil.getMusicaAtual());

        if (playerNaHome == playerNoPerfil) {
            System.out.println("Sucesso!");
        }
    }
}