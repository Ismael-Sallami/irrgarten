// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

class Avion extends Vehículo {
    private int numMotores;

    public void aterrizar() {
        System.out.println("Aterrizando");
    }

    @Override
    public void desplazarse() {
        System.out.println("Desplazándose por el aire");
    }
}
