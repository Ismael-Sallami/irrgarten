// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 1
// Regenerate with: python3 tools/extract-from-latex.py

package unPaquete;

public class Padre {
    private int privado;        // Campo accesible solo dentro de esta clase.
    protected int protegido;    // Campo accesible dentro del paquete y subclases.
    int paquete;                // Campo accesible solo dentro del paquete.
    public int publico;         // Campo accesible desde cualquier lugar.

    // Método de instancia que accede a elementos de otra instancia de la misma clase.
    public void testInstanciaPadre(Padre o) {
        System.out.println(o.privado);   // Acceso permitido: "privado" es visible en la misma clase.
        System.out.println(o.protegido);// Acceso permitido: "protegido" es visible dentro de la clase.
        System.out.println(o.paquete);  // Acceso permitido: "paquete" es visible dentro del paquete.
        System.out.println(o.publico);  // Acceso permitido: "publico" es accesible desde cualquier lugar.
    }

    // Método estático que intenta acceder a elementos de una instancia.
    public static void testClasePadre(Padre o) {
        System.out.println(o.privado);   // Acceso permitido: "privado" es visible dentro de la misma clase.
        System.out.println(o.protegido);// Acceso permitido: "protegido" es visible dentro de la clase.
        System.out.println(o.paquete);  // Acceso permitido: "paquete" es visible dentro del paquete.
        System.out.println(o.publico);  // Acceso permitido: "publico" es accesible desde cualquier lugar.
    }
}
