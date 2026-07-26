// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

public class EstudianteInformatica extends Estudiante {
    private ArrayList<String> dispositivos;
    public EstudianteInformatica(string nombre, string curso){
        super(nombre, "Informatica", curso);
        dispositivos = new ArrayList<String>();
    }

    @Override
    public void Estudiar(){
        System.out.println("Informatica con " + dispositivos.get(dispositivos.size() - 1));
    }
} // Fin de la clase EstudianteInformatica
