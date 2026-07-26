# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 3
# Regenerate with: python3 tools/extract-from-latex.py

class Hija < Padre
  def test(p)
    privado
    self.privado # Correcto solo a partir de Ruby 2.7
    # p.privado # No se puede acceder a un método privado de otra instancia

    protegido
    self.protegido
    p.protegido # Se puede acceder a un método protegido de otra instancia

    publico
    self.publico
    p.publico
  end
end

# Fuera de cualquier clase

Hija.new.test(Hija.new)
Hija.new.test(Padre.new)
h = Hija.new
# h.privado # No se puede acceder a un método privado fuera de la clase
# h.protegido # No se puede acceder a un método protegido fuera de la clase o subclases
h.publico # Se puede acceder a un método público
