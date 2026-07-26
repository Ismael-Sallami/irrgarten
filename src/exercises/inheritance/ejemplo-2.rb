# Extracted from the LaTeX write-up.
# Source: docs/latex/herencia.tex — Ejemplo 2
# Regenerate with: python3 tools/extract-from-latex.py

# Definición de la clase A
class A
  def initialize(a) # Método initialize con un argumento
    puts "Creando A" # Imprime un mensaje indicando que se crea A
    @a = a # Asigna el valor pasado a la variable de instancia @a
  end
end

# Definición de la clase B que hereda de A
class B < A
end

# Crear una instancia de A con un argumento válido
A.new(77) # Correcto: Se ejecuta initialize de A

# Crear una instancia de B sin argumentos
B.new # Incorrecto: No se pasa el argumento esperado por initialize de A

# Crear una instancia de B con un argumento
B.new(88) # Correcto: Se ejecuta initialize heredado de A con el argumento
