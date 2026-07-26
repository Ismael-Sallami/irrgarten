// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 3
// Regenerate with: python3 tools/extract-from-latex.py

package otroPaquete;

public class HijaOtroPaquete extends Padre {

    public void testInstanciaHijaOtroPaquete(Padre o) {
        // Acceso a elementos heredados
        System.out.println(privado);    // (Línea 7) Error: "privado" no es accesible fuera de la clase.
        System.out.println(paquete);   // (Línea 8) Error: "paquete" no es accesible desde otro paquete.
        System.out.println(protegido); // (Línea 9) Acceso permitido: "protegido" es visible en subclases.

        // Acceso a elementos de otra instancia
        System.out.println(o.privado);   // (Línea 12) Error: "privado" no es accesible desde otra instancia.
        System.out.println(o.protegido);// (Línea 13) Error: "protegido" no es accesible desde otra instancia en otro paquete.
        System.out.println(o.paquete);  // (Línea 14) Error: "paquete" no es accesible desde otro paquete.
        System.out.println(o.publico);  // (Línea 15) Acceso permitido: "publico" es accesible desde cualquier lugar.
    }

    public static void testClaseHijaOtroPaquete(Padre o) {
        // Acceso a elementos de otra instancia
        System.out.println(o.privado);   // (Línea 20) Error: "privado" no es accesible desde otra clase.
        System.out.println(o.protegido);// (Línea 21) Error: "protegido" no es accesible desde otra instancia en otro paquete.
        System.out.println(o.paquete);  // (Línea 22) Error: "paquete" no es accesible desde otro paquete.
        System.out.println(o.publico);  // (Línea 23) Acceso permitido: "publico" es accesible desde cualquier lugar.
    }
}
