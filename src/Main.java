public class Main {

    public static void main(String[] args) {

        System.out.println(" CAFETERIA ");

        Bebida bebida1 = new Cafe();
        bebida1 = new LeiteExtraDecorator(bebida1);

        System.out.println("Bebida: " + bebida1.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", bebida1.getPreco());
        System.out.println();

        Bebida bebida2 = new Capuccino();
        bebida2 = new ChantillyDecorator(bebida2);
        bebida2 = new CanelaDecorator(bebida2);

        System.out.println("Bebida: " + bebida2.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", bebida2.getPreco());
        System.out.println();

        Bebida bebida3 = new ChocolateQuente();
        bebida3 = new LeiteExtraDecorator(bebida3);
        bebida3 = new ChantillyDecorator(bebida3);
        bebida3 = new CaldaChocolateDecorator(bebida3);

        System.out.println("Bebida: " + bebida3.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", bebida3.getPreco());
        System.out.println();
    }
}
