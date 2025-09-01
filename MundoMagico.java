
class Personaje {
    private String nombre;
    private int nivel;

    public Personaje(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void accion() {
        System.out.println(nombre + " hace algo...");
    }
}

class Guerrero extends Personaje {
    public Guerrero(String nombre, int nivel) {
        super(nombre, nivel); 
    }

    @Override
    public void accion() {
        System.out.println(getNombre() + " ataca con su espada ");
    }
}

class Mago extends Personaje {
    public Mago(String nombre, int nivel) {
        super(nombre, nivel);
    }

    @Override
    public void accion() {
        System.out.println(getNombre() + " lanza un hechizo de fuego");
    }
}

class Ladron extends Personaje {
    public Ladron(String nombre, int nivel) {
        super(nombre, nivel);
    }

    @Override
    public void accion() {
        System.out.println(getNombre() + " roba silenciosamente");
    }
}

public class MundoMagico {
    public static void main(String[] args) {
        Guerrero g = new Guerrero("Arthur", 5);
        Mago m = new Mago("Merlín", 10);
        Ladron l = new Ladron("Robin", 7);
        g.accion();
        m.accion();
        l.accion();
    }
}
