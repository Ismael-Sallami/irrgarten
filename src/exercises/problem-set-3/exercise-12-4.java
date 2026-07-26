// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución en Java
// Regenerate with: python3 tools/extract-from-latex.py

class Articulo extends Documento{
    private int paginaInicio;
    private int paginaFin;

    public Articulo(String tit, Date fecPubli, int pagI, int pagF){
        super(tit, fecPubli);
        this.paginaInicio = pagI;
        this.paginaFin = pagF;
    }
    public int numeroPaginas();
    public void imprimir();
    public void imprimir(int numeroPagina);
    public void imprimir(int pagInicio, int pagFin);
}
