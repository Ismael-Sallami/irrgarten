// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 2
// Regenerate with: python3 tools/extract-from-latex.py

package unPaquete;

public class HijaPaquete extends Padre {

    // Método de instancia que accede a elementos de la superclase y otra instancia.
    public void testInstanciaHijaPaquete(Padre o) {
        System.out.println(privado);      // Error: "privado" no es accesible fuera de su clase.
        System.out.println(o.privado);   // Error: "privado" no es accesible fuera de su clase.

        System.out.println(protegido);   // Acceso permitido: "protegido" es visible en subclases.
        System.out.println(o.protegido);// Acceso permitido: "protegido" es visible en el mismo paquete.

        System.out.println(o.paquete);   // Acceso permitido: "paquete" es visible dentro del paquete.
        System.out.println(o.publico);   // Acceso permitido: "publico" es accesible desde cualquier lugar.
    }

    // Método estático que accede a elementos de una instancia.
    public static void testClaseHijaPaquete(Padre o) {
        System.out.println(o.privado);   // Error: "privado" no es accesible fuera de su clase.
        System.out.println(o.protegido);// Acceso permitido: "protegido" es visible en el mismo paquete.
        System.out.println(o.paquete);  // Acceso permitido: "paquete" es visible dentro del paquete.
        System.out.println(o.publico);  // Acceso permitido: "publico" es accesible desde cualquier lugar.
    }
}
