package model;

import interfaces.Publicacao;

public class Livro implements Publicacao {

    private String titulo, autor;
    private int totPag, atualPag;
    private boolean aberto;
    private Pessoa leitor;

    public Livro(String titulo, String autor, Pessoa leitor, int totPag) {
        this.titulo = titulo;
        this.autor = autor;
        this.leitor = leitor;
        this.totPag = totPag;
        this.atualPag = 0;
        this.aberto = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

    public int getTotPag() {
        return totPag;
    }

    public void setTotPag(int totPag) {
        this.totPag = totPag;
    }

    public int getAtualPag() {
        return atualPag;
    }

    public void setAtualPag(int atualPag) {
        this.atualPag = atualPag;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    @Override
    public String toString() {
        return "------ Detalhes do Livro ------\n" +
                "titulo='" + titulo + '\'' +
                "\n autor='" + autor + '\'' +
                "\n leitor=" + leitor.getNome() +
                ", idade=" + leitor.getIdade() +
                ", sexo=" + leitor.getSexo() +
                "\n atualPag=" + atualPag +
                ", totPag=" + totPag +
                "\n aberto=" + aberto;
    }

    @Override
    public void abrir() {
        aberto=true;
    }

    @Override
    public void fechar() {
        aberto=false;
    }

    @Override
    public void folhear(int pag) {
        if (pag >= 0 && pag <= totPag){
            atualPag = pag;
        }
    }

    @Override
    public void avancarPag() {
        if (aberto && atualPag > totPag){
            atualPag++;
        }
    }

    @Override
    public void voltarPag() {
        if (aberto && atualPag > 0){
            atualPag--;
        }
    }
}