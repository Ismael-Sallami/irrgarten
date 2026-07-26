# Extracted from the LaTeX write-up.
# Source: docs/latex/herencia.tex — Ejemplo 1
# Regenerate with: python3 tools/extract-from-latex.py

# Definición de la clase Persona
class Persona
  # Método initialize para inicializar la variable de instancia @nombre
  def initialize(n)
    @nombre = n # Se asigna el valor pasado al nombre de la persona
  end

  # Método andar que simula la acción de caminar
  def andar
    "Ando como una persona" # Devuelve una cadena describiendo la acción
  end

  # Método hablar que simula la acción de hablar
  def hablar
    "Hablo como una persona" # Devuelve una cadena describiendo cómo habla
  end
end

# Definición de la clase Profesor que hereda de Persona
class Profesor < Persona
  # Sobrescribe el método hablar
  def hablar
    tmp = "Estimados alumnos:\n" # Cadena inicial específica para el profesor
    tmp += "Me llamo #{@nombre}\n" # Usa @nombre de la clase base Persona
    tmp += super # Llama al método hablar de la clase base
    tmp # Retorna la cadena completa
  end
end

# Crear una instancia de Profesor y llamar al método hablar
puts Profesor.new("Jaime").hablar
# Si Profesor no tiene un método initialize, usa el de Persona.
# En este caso, @nombre es inicializado por el método initialize heredado.
