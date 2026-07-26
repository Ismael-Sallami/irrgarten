# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 5
# Regenerate with: python3 tools/extract-from-latex.py

class Padre
  @instanciaDeClase = 1
  @duda = 2
  @@deClase = 11
  @@duda = 22

  def initialize
    @deInstancia = 333
    @duda = 444
  end

  def self.salida
    # puts @instanciaDeClase + 1
    # No se puede acceder a la variable de instancia de la clase desde una subclase
    # puts @duda + 1 unless @duda.nil? # desde Hija?
    puts @@deClase + 1
    puts @@duda + 1
  end

  def salida
    #puts @deInstancia + 1
    #puts @duda + 1
    # No se puede acceder porque en Ruby todos los atributos son privados
    puts @@deClase + 1
    puts @@duda + 1
  end
end
