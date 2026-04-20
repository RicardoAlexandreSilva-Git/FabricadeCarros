public class Mustang implements Carro {

    @Override
    public String getNome() {
        return "Mustang";
    }

    @Override
    public int getCavalos() {
        return 700;
    }

    @Override
    public int getGasolina() {
        return 50;
    }

    @Override
    public double getValor() {
        return 350000;
    }
}