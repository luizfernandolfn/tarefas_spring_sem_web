package br.com.alura.screenmatch.model;

public class Tarefa {
    private int userId;
    private int id;
    private String titulo;
    private boolean completada;

    public Tarefa(int userId, int id, String titulo, boolean completada) {
        this.userId = userId;
        this.id = id;
        this.titulo = titulo;
        this.completada = completada;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}
