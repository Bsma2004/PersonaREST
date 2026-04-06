package co.edu.unipiloto.ws.services;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Promedio {

    private double promedio;

    public Promedio() {}

    public Promedio(double promedio) {
        this.promedio = promedio;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
}