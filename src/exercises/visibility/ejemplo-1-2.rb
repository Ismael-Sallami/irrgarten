# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 1
# Regenerate with: python3 tools/extract-from-latex.py

class Padre
  private
  def privado
  end

  protected
  def protegido
  end

  public
  def publico
  end

  def test(p)
    privado
    self.privado # Correcto solo a partir de Ruby 2.7
    # p.privado # No se puede acceder a un método privado de otra instancia

    protegido
    self.protegido
    p.protegido # Se puede acceder a un método protegido de otra instancia
  end
end
