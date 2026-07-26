// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 4
// Regenerate with: python3 tools/extract-from-latex.py

package otroPaquete;

public class HijaOtroPaquete extends Padre {

    public void testInstanciaHijaOtroPaquete(HijaOtroPaquete o) {
        System.out.println(o.privado);   // (Línea 8) Error: "privado" no es accesible fuera de la clase.
        System.out.println(o.protegido);// (Línea 9) Acceso permitido: "protegido" es visible en subclases.
        System.out.println(o.paquete);  // (Línea 10) Error: "paquete" no es accesible desde otro paquete.
        System.out.println(o.publico);  // (Línea 11) Acceso permitido: "publico" es accesible desde cualquier lugar.
    }

    public static void testClaseHijaOtroPaquete(HijaOtroPaquete o) {
        System.out.println(o.privado);   // (Línea 15) Error: "privado" no es accesible desde otra clase.
        System.out.println(o.protegido);// (Línea 16) Acceso permitido: "protegido" es visible en subclases.
        System.out.println(o.paquete);  // (Línea 17) Error: "paquete" no es accesible desde otro paquete.
        System.out.println(o.publico);  // (Línea 18) Acceso permitido: "publico" es accesible desde cualquier lugar.
    }
}
