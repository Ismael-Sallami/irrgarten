# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 2
# Regenerate with: python3 tools/extract-from-latex.py

# Fuera de cualquier clase

Padre.new.test(Padre.new)
p = Padre.new

# Acceso a métodos fuera de la clase o subclases

# p.privado # No se puede acceder a un método privado fuera de la clase
# p.protegido # No se puede acceder a un método protegido fuera de la clase o subclases
p.publico # Se puede acceder a un método público
