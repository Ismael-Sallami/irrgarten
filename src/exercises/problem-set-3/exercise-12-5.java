// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución en Java
// Regenerate with: python3 tools/extract-from-latex.py

interface Imprimible {
    void imprimir();
    void imprimir(int numeroPagina);
    void imprimir(int pagInicio, int pagFin);
}
