package com.example.test2sda_2;

public class Masina {
    private String model;
    private String nrInmatriculare;
    private String disponibilitate;

    public Masina(String model, String nrInmatriculare, String disponibilitate) {
        this.model = model;
        this.nrInmatriculare = nrInmatriculare;
        this.disponibilitate = disponibilitate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getNrInmatriculare() {
        return nrInmatriculare;
    }

    public void setNrInmatriculare(String nrInmatriculare) {
        this.nrInmatriculare = nrInmatriculare;
    }

    public String getDisponibilitate() {
        return disponibilitate;
    }

    public void setDisponibilitate(String disponibilitate) {
        this.disponibilitate = disponibilitate;
    }

    @Override
    public String toString() {
        return model+ "    "+nrInmatriculare;
    }
}
