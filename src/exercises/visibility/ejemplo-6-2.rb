# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 6
# Regenerate with: python3 tools/extract-from-latex.py

class Hija < Padre
  @instanciaDeClase = -1

  # Sobreescribimos el valor fijado anteriormente
  # Este atributo es compartido
  @@deClase = -11

  def modifica
    # Acceso a los atributos definidos en Padre
    # No se puede acceder a la variable de instancia de la clase desde una instancia
    # @duda += 111
  end #deberia de ser self.modifica
end

# Fuera de cualquier clase

Padre.salida
Hija.salida # Atención a lo que ocurre con la segunda línea

p = Padre.new
p.salida
h = Hija.new
h.salida

# h.modifica debería de ser self.modifica
h.salida
