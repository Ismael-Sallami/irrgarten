# Extracted from the LaTeX write-up.
# Source: docs/latex/relacion-3.tex — Solución
# Regenerate with: python3 tools/extract-from-latex.py

def EstudianteInformatica < Estudiante 
    def initialize (nombre, curso)
        super(nombre, "Informatica", curso)
        @dispositivos = [] # @dispositivos = Array.new
    end

    def Estudiar
        super.Estudiar
        puts "Estudiando Informatica con #{@dispositivos[-1]}"
    end
end
