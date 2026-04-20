public class Corolla implements Carro {
    @Override
    public String getNome() {
        return "Corolla";
    }

    @Override
    public int getCavalos() {
        return 300;
    }

    @Override
    public int getGasolina() {
        return 40;
    }

    @Override
    public double getValor() {
        return 130000;
    }
}