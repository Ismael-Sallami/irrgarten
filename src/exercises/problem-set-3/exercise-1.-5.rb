# Extracted from the LaTeX write-up.
# Source: docs/latex/relacion-3.tex — Solución en Ruby
# Regenerate with: python3 tools/extract-from-latex.py

class Documento
    attr_reader :titulo, :fecha_publicacion

    def initialize(titulo, fecha_publicacion)
        @titulo = titulo
        @fecha_publicacion = fecha_publicacion
    end

    def numero_paginas
        raise NotImplementedError, 'Debe ser implementado en una subclase'
    end

    def incluir_autores(autores)
        # Implementación
    end

    def incluir_documentos_relacionados(documentos)
        # Implementación
    end
end
