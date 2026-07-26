// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado
// Regenerate with: python3 tools/extract-from-latex.py

public class Estudiante extends Persona {
    public String carrera;
    public int curso;
    public Estudiante(String nom, String carr, int cur) {
        super(nom);
        carrera = carr;
        curso = cur;
    }
    public void estudiar() { System.out.println("Estudiando"); }
}
