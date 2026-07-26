// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 7
// Regenerate with: python3 tools/extract-from-latex.py

package otroPaquete;

public class NietaOtroPaquete extends HijaOtroPaquete {

    public void testInstanciaNietaOtroPaquete(NietaOtroPaquete o) {
        // No se puede acceder a 'privado' de otra instancia
        // System.out.println(o.privado);
        System.out.println(o.protegido); // Se puede acceder porque es protegido
        // No se puede acceder a 'paquete' de otra instancia porque no está en el mismo paquete
        // System.out.println(o.paquete);
        System.out.println(o.publico); // Se puede acceder porque es público
    }

    public static void testClaseNietaOtroPaquete(NietaOtroPaquete o) {
        // No se puede acceder a 'privado' de otra instancia
        // System.out.println(o.privado);
        System.out.println(o.protegido); // Se puede acceder porque es protegido
        // No se puede acceder a 'paquete' de otra instancia porque no está en el mismo paquete
        // System.out.println(o.paquete);
        System.out.println(o.publico); // Se puede acceder porque es público
    }
}
