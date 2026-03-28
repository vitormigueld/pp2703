public class CaldaChocolateDecorator extends BebidaDecorator {

    public CaldaChocolateDecorator(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " + Calda de Chocolate";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 2.50;
    }
}