// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 6
// Regenerate with: python3 tools/extract-from-latex.py

package otroPaquete;

public class NietaOtroPaquete extends HijaOtroPaquete {

    // Ahora probamos con un parámetro de la superclase
    public void testInstanciaNietaOtroPaquete(HijaOtroPaquete o) {
        // No se puede acceder a 'privado' de otra instancia
        // System.out.println(o.privado);
        // No se puede acceder a 'protegido' de otra instancia en un paquete diferente
        // System.out.println(o.protegido);
        // No se puede acceder a 'paquete' de otra instancia porque no está en el mismo paquete
        // System.out.println(o.paquete);
        System.out.println(o.publico); // Se puede acceder porque es público
    }

    public static void testClaseNietaOtroPaquete(HijaOtroPaquete o) {
        // No se puede acceder a 'privado' de otra instancia
        // System.out.println(o.privado);
        // No se puede acceder a 'protegido' de otra instancia en un paquete diferente
        // System.out.println(o.protegido);
        // No se puede acceder a 'paquete' de otra instancia porque no está en el mismo paquete
        // System.out.println(o.paquete);
        System.out.println(o.publico); // Se puede acceder porque es público
    }
}
