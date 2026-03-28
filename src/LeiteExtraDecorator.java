public class LeiteExtraDecorator extends BebidaDecorator {

    public LeiteExtraDecorator(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Leite Extra";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 2.00;
    }
}