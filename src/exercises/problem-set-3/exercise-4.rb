# Extracted from the LaTeX write-up.
# Source: docs/latex/relacion-3.tex — Solución
# Regenerate with: python3 tools/extract-from-latex.py

def Bicicleta < Transporte 
    def hacerRuta(origen, destino)
        "Pedaleando desde #{origen} hasta #{destino}"
    end
end

def NaveEspacial < Transporte 
    def hacerRuta(origen, destino)
        "Volando desde #{origen} hasta #{destino} por el espacio"
    end
end
