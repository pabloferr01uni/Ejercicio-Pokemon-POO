public class Bulbasaur extends Pokemon implements IPlanta {

public Bulbasaur(){}

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque plcaje");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque araniazo");
    }

    @Override
    protected void atacarMordizco() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque mordizco");
    }

    @Override
    public void atacarDrenaje() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque drenaje");
    }

    @Override
    public void atacarParalizar() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque paralizar");
    }
    
}
