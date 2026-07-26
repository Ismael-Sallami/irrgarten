# Extracted from the LaTeX write-up.
# Source: docs/latex/herencia.tex — Ejemplo 4
# Regenerate with: python3 tools/extract-from-latex.py

# Definición de la clase E
class E
  def initialize(e) # Método initialize con un argumento
    puts "Creando E" # Imprime un mensaje indicando que se crea E
    @e = e # Asigna el valor pasado a la variable de instancia @e
  end
end

# Definición de la clase F que hereda de E
class F < E
  def initialize # Redefine initialize
    puts "Creando F" # Imprime un mensaje indicando que se crea F
    @f = 88 # Asigna 88 a la variable de instancia @f
    super(99) # Llama al initialize de E explícitamente con un argumento
  end
end

# Crear una instancia de E con un argumento válido
E.new(99) # Correcto: Se ejecuta initialize de E

# Crear una instancia de F usando su initialize redefinido
f = F.new # Correcto: Se ejecuta initialize de F y también el de E

# Mostrar el estado del objeto f
puts f.inspect # Muestra las variables de instancia de f
