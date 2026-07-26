// Extracted from the LaTeX write-up.
// Source: docs/latex/visibilidad.tex — Ejemplo 8
// Regenerate with: python3 tools/extract-from-latex.py

// En el paquete base
package base;

public class A {
    protected int protegidoA = 0;
}

// En el paquete base
public class B extends A {
    protected int protegidoB = 1;
}

// En el paquete base2
package base2;
import base.*;

public class C extends B {
    protected int protegidoC = 2;

    public void test() {
        A a = new A();
        // No se puede acceder a 'protegidoA' de una instancia de A en un paquete diferente
        // a.protegidoA = 666;

        B b = new B();
        // No se puede acceder a 'protegidoB' de una instancia de B en un paquete diferente
        // b.protegidoB = 666;

        C c = new C();
        c.protegidoA = 555; // Se puede acceder porque C hereda de A
        c.protegidoB = 555; // Se puede acceder porque C hereda de B

        D d = new D();
        d.protegidoA = 555; // Se puede acceder porque D hereda de A
        d.protegidoB = 555; // Se puede acceder porque D hereda de B
        d.protegidoD = 555; // Se puede acceder porque es miembro de D

        D d2 = new D();
        d2.protegidoB = 555;
        // No se puede acceder a 'protegidoD' de otra instancia en un paquete diferente
        // d2.protegidoD = 555;

        this.protegidoA = 777; // Se puede acceder porque C hereda de A
        this.protegidoB = 777; // Se puede acceder porque C hereda de B
        this.protegidoC = 777; // Se puede acceder porque es miembro de C
    }
}

// En el paquete base2
package base2;

public class D extends C {
    protected int protegidoD = 3;
}
