// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución en Java
// Regenerate with: python3 tools/extract-from-latex.py

abstract class Documento implements Imprimible{
    private String titulo;
    private Date fechaPublicacion;
    private Autor misAutores[];
    private Documento relacionados[];


    public Documento(String titulo, Date fechaPublicacion);

    public Date getFechaPublicacion();

    public abstract int numeroPaginas();

    public void public incluirAutores(Autor[] autores);

    public void incluirDocuRelacionados(Documento[] docuRelacionados);


}
