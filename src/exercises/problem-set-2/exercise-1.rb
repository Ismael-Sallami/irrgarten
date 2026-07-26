# Extracted from the LaTeX write-up.
# Source: docs/latex/relacion-2.tex — b)
# Regenerate with: python3 tools/extract-from-latex.py

class Coche
  @num_coches = 0

  attr_accessor :marca, :modelo, :matricula

  def initialize(marca, modelo, matricula)
    @marca = marca
    @modelo = modelo
    @matricula = matricula
    self.class.incrementar_num_coches
  end

  def self.incrementar_num_coches
    @num_coches += 1
  end

  def self.num_coches
    @num_coches
  end

  def to_s
    "Marca: #{@marca}, Modelo: #{@modelo}, Matricula: #{@matricula}"
  end
end

COCHE1 = Coche.new("Ford", "Focus", "1234ABC")
puts "Coche 1: \n"
puts COCHE1.to_s
puts "Coche 1 es una instancia de: #{COCHE1.class}"
puts Coche.num_coches

COCHE2 = Coche.new("Chevrolet", "Corvette", "5678DEF")
puts "Coche 2: \n"
puts COCHE2.to_s
puts "Coche 2 es una instancia de: #{COCHE2.class}"
puts Coche.num_coches
