// Extracted from the LaTeX write-up.
// Source: docs/latex/relacion-3.tex — Solución
// Regenerate with: python3 tools/extract-from-latex.py

class PruebaLigadura {
    public static void main ( String args[]){
        Coche c1 = new Coche();
        c1.llevarCosas();
        c1.correr();
        Barco b = new Barco();
        b.llevarCosas();
        b.navegar();
        b.correr(); // Error: Barco no tiene el método correr
        b=c1; // Error: No se puede asignar un Coche a un Barco
        Pesquero p = new Pesquero();
        p.navegar();
        p.pescar();
        p.llevarCosas();
        p=b; // Error: No se puede asignar un Barco a un Pesquero
        b=p;
        b.navegar();    
        b.pescar(); // Error: Barco no tiene el método pescar
        ArrayList<Transporte> v= new ArrayList<>();
        v.add(c1);
        v.add(p);
        ((Barco) v.get(1)).navegar();
        v.get(1).llevarCosas();
    }
}

//-----------Implementación de las clases------------------

class Transporte {
    public void llevarCosas() {
        System.out.println("Llevando cosas");
    }
    public void parar() {
        System.out.println("Parando");
    }
}

class Coche extends Transporte {
    public void correr() {
        System.out.println("Corriendo");
    }
}

class Barco extends Transporte {
    public void navegar() {
        System.out.println("Navegando");
    }
}

class Pesquero extends Barco {
    public void pescar() {
        System.out.println("Pescando");
    }
}
