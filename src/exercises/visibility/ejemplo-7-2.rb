# Extracted from the LaTeX write-up.
# Source: docs/latex/visibilidad.tex — Ejemplo 7
# Regenerate with: python3 tools/extract-from-latex.py

class A
  protected
  def protegidoA
  end
end

class B < A
  protected
  def protegidoB
  end
end

class C < B
  protected
  def protegidoC
  end

  public
  def test
    A.new.protegidoA
    B.new.protegidoA
    B.new.protegidoB
    C.new.protegidoA
    C.new.protegidoB
    C.new.protegidoC
    D.new.protegidoA
    # D.new.protegidoD
    # No puedo debido a que estoy en C y es D la que hereda de C, puedo acceder de D a C, pero no de C a D
  end
end

class D < C
  protected
  def protegidoD
  end
end

C.new.test
# C.new.protegidoC
# No se puede acceder a un método protegido fuera de la clase o subclases
