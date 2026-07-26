// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Enunciado
// Regenerate with: python3 tools/extract-from-latex.py

class PruebaLigadura {
    public static void main ( String args[]){
        Coche c1 = new Coche();
        c1.llevarCosas();
        c1.correr();
        Barco b = new Barco();
        b.llevarCosas();
        b.navegar();
        b.correr();
        b=c1;
        Pesquero p = new Pesquero();
        p.navegar();
        p.pescar();
        p.llevarCosas();
        p=b;
        b=p;
        b.navegar();
        b.pescar();
        ArrayList v= new ArrayList();
        v.add(c1);
        v.add(p);
        (v.get(1)).navegar();
        (v.get(1)).llevarCosas();
    }
}
