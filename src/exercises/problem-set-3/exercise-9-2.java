// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

class Barco extends Vehículo {
    private double eslora;

    public void atracar() {
        System.out.println("Atracando");
    }

    @Override
    public void desplazarse() {
        System.out.println("Desplazándose por el agua");
    }
}
