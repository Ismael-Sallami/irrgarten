// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado
// Regenerate with: python3 tools/extract-from-latex.py

public class Persona {
    protected String nombre;
    public Persona(String nom) { this.setNombre(nom); }
    protected String getNombre() { return this.nombre; }
    public String hablar() { return "bla bla bla"; }
}
