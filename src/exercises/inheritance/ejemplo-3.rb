# Extracted from the LaTeX write-up.
# Source: docs/latex/herencia.tex — Ejemplo 3
# Regenerate with: python3 tools/extract-from-latex.py

# Definición de la clase C
class C
  def initialize(c) # Método initialize con un argumento
    puts "Creando C" # Imprime un mensaje indicando que se crea C
    @c = c # Asigna el valor pasado a la variable de instancia @c
  end
end

# Definición de la clase D que hereda de C
class D < C
  def initialize # Redefine el método initialize sin argumentos
    puts "Creando D" # Imprime un mensaje indicando que se crea D
    @d = 88 # Asigna 88 a la variable de instancia @d
  end
end

# Crear una instancia de C con un argumento válido
C.new(99) # Correcto: Se ejecuta initialize de C con el argumento

# Crear una instancia de D usando su initialize redefinido
d = D.new # Correcto: Se ejecuta initialize de D

# Mostrar el estado del objeto d
puts d.inspect # Muestra las variables de instancia de d
