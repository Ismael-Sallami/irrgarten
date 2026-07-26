# Extracted from the LaTeX write-up.
# Source: docs/latex/relacion-3.tex — Solución en Ruby
# Regenerate with: python3 tools/extract-from-latex.py

class Articulo < Documento
    attr_reader :pagina_inicio, :pagina_fin

    def initialize(titulo, fecha_publicacion, pagina_inicio, pagina_fin)
        super(titulo, fecha_publicacion)
        @pagina_inicio = pagina_inicio
        @pagina_fin = pagina_fin
    end

    def numero_paginas
        @pagina_fin - @pagina_inicio + 1
    end

    def imprimir
        # Implementación
    end

    def imprimir_por_pagina(numero_pagina)
        # Implementación
    end

    def imprimir_por_rango(pagina_inicio, pagina_fin)
        # Implementación
    end
end
