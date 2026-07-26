// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

public class Bicicleta extends Transporte {
    @Override
    public String hacerRuta(String origen, String destino) {
        return "Pedaleando desde " + origen + " hasta " + destino;
    }
}


public class NaveEspacial extends Transporte {
    @Override
    public String hacerRuta(String origen, String destino) {
        return "Volando desde " + origen + " hasta " + destino + " por el espacio";
    }
}
