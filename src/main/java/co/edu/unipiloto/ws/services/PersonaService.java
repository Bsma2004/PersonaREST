package co.edu.unipiloto.ws.services;

import co.edu.unipiloto.ws.model.Persona;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;

@Path("/personas")
public class PersonaService {

    private static List<Persona> lista = new ArrayList<>();

    static {
        lista.add(new Persona(1, "Juan", 20));
        lista.add(new Persona(2, "Ana", 25));
        lista.add(new Persona(3, "Luis", 30));
    }

    // 🔹 Obtener todas
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Persona> getPersonas() {
        return lista;
    }

    // 🔹 Obtener por ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Persona getPersona(@PathParam("id") int id) {
        for (Persona p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // 🔹 Agregar persona
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Persona addPersona(Persona p) {
        p.calcularSalario();
        lista.add(p);
        return p;
    }

    // 🔹 Promedio (XML)
    @GET
    @Path("/promedio")
    @Produces(MediaType.APPLICATION_XML)
    public Promedio getPromedio() {
        double suma = 0;

        for (Persona p : lista) {
            suma += p.getSalario();
        }

        double promedio = suma / lista.size();
        return new Promedio(promedio);
    }

    // 🔹 Suma (JSON)
    @GET
    @Path("/suma")
    @Produces(MediaType.APPLICATION_JSON)
    public Suma getSuma() {
        double suma = 0;

        for (Persona p : lista) {
            suma += p.getSalario();
        }

        return new Suma(suma);
    }
}