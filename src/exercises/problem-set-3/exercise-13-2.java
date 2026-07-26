// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado Y Solución
// Regenerate with: python3 tools/extract-from-latex.py

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Creamos una instancia de Velocista
        Velocista lider = new Velocista("Usain Bolt", "001", 9.58f);

        // Creamos un club de Velocistas, con Usain Bolt como líder inicial
        Club<Velocista> clubDeVelocistas = new Club<>(lider);

        // Creamos más miembros del club
        Velocista miembro1 = new Velocista("Carl Lewis", "002", 9.86f);
        Velocista miembro2 = new Velocista("Tyson Gay", "003", 9.69f);

        // Añadimos miembros al club
        clubDeVelocistas.incluirMiembro("002", miembro1);
        clubDeVelocistas.incluirMiembro("003", miembro2);

        // Consultamos los miembros
        System.out.println("Líder del club: " + clubDeVelocistas.getLider().getNombre());
        System.out.println("Miembro con licencia 002: " + clubDeVelocistas.getMiembro("002").getNombre());
        System.out.println("Miembro con licencia 003: " + clubDeVelocistas.getMiembro("003").getNombre());

        // Cambiamos el líder del club
        clubDeVelocistas.setLider(miembro1);
        System.out.println("Nuevo líder del club: " + clubDeVelocistas.getLider().getNombre());
    }
}

// Clase Velocista
class Velocista {
    private String nombre;
    private String licencia;
    private float mejorMarca;

    // Constructor
    public Velocista(String nombre, String licencia, float mejorMarca) {
        this.nombre = nombre;
        this.licencia = licencia;
        this.mejorMarca = mejorMarca;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public float getMejorMarca() {
        return mejorMarca;
    }
}
