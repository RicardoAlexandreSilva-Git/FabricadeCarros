public class MustangFactory implements CarroFactory {
    @Override
    public Carro criarCarro() {
        return new Mustang();
    }
}