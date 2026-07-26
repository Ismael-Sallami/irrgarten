# Extracted from the LaTeX write-up.
# Source: docs/latex/herencia.tex — Ejemplo 4
# Regenerate with: python3 tools/extract-from-latex.py

# Definición de la clase G
class G
  def initialize # Método initialize sin argumentos
    puts "Creando G" # Imprime un mensaje indicando que se crea G
    @g = 66 # Asigna 66 a la variable de instancia @g
  end
end

# Definición de la clase H que hereda de G
class H < G
  def initialize # Redefine initialize sin llamar a super
    puts "Creando H" # Imprime un mensaje indicando que se crea H
    @h = 88 # Asigna 88 a la variable de instancia @h
  end
end

# Crear una instancia de G
G.new # Correcto: Se ejecuta initialize de G

# Crear una instancia de H usando su initialize redefinido
h = H.new # Correcto: Se ejecuta initialize de H

# Mostrar el estado del objeto h
puts h.inspect # Muestra las variables de instancia de h
