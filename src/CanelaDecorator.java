public class CanelaDecorator extends BebidaDecorator {

    public CanelaDecorator(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Canela";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 1.50;
    }
}