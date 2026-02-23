package com.example.models;

public class Libros {
	
	private String titulo;
	private String usuario;

	
	public Libros() {
	}

	
	public Libros(String titulo) { 
	    this.titulo = titulo;
	}

	public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
