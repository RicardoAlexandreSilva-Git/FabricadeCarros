public class CorollaFactory implements CarroFactory {
    @Override
    public Carro criarCarro() {
        return new Corolla();
    }
}