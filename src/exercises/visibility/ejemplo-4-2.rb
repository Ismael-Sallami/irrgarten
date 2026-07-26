# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 4
# Regenerate with: python3 tools/extract-from-latex.py

class Padre
  private
  def privado_instancia
  end

  def self.privado_clase
  end

  private_class_method :privado_clase

  public
  def test
    # No se puede acceder a un método privado de clase con un receptor explícito
    # self.class.privado_clase
  end

  def self.test(p)
    # No se puede acceder a un método privado de instancia de otra instancia
    # p.privado_instancia
  end
end

# Fuera de cualquier clase

Padre.new.test
Padre.test(Padre.new)
