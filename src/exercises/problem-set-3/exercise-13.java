// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado Y Solución
// Regenerate with: python3 tools/extract-from-latex.py

    public class Club<T> {
    private Map<String, T> miembros; // key = número de licencia
    private T lider;

    // Constructor
    public Club(T lider) {
        this.lider = lider;
        this.miembros = new HashMap<>();
    }

    // Consultor de un miembro del club a partir del numero de licencia
    public T getMiembro(String numeroLicencia) {
        return miembros.get(numeroLicencia);
    }

    // Incluir un nuevo miembro en el club
    public void incluirMiembro(String numeroLicencia, T miembro) {
        miembros.put(numeroLicencia, miembro);
    }

    // Cambiar el líder
    public void setLider(T lider) {
        this.lider = lider;
    }

    // Obtener el líder
    public T getLider() {
        return lider;
    }
}
