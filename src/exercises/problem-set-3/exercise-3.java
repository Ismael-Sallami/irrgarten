// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado
// Regenerate with: python3 tools/extract-from-latex.py

abstract class Transporte {
    protected String marca;

    protected String getMarca() {
        return this.marca;
    }

    protected void setMarca(String marc) {
        this.marca = marc;
    }

    public abstract String hacerRuta(String origen, String destino);
}
