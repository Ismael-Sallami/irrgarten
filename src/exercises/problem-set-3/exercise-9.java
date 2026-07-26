// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

class Vehículo implements Transporte {
    private String marca;
    private double capacidad;
    private String estado;

    public void desplazarse() {
        System.out.println("Desplazándose");
    }

    public void acelerar() {
        System.out.println("Acelerando");
    }
}
