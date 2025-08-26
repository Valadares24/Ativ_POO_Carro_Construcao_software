public class Main {
    // definir atributos
    //     definir metodos
    //criar construtor
    // criar objetos
    // criar metodos get e set  

    public static void main(String[] args) {
        System.out.println("---Recebendo novo carro---");

        Carro meuCarro = new Carro("Toyota", "Corolla", 2020, 4);
        meuCarro.exibir_dados();

        System.out.println("\n--- Registro novo carro ---");
        meuCarro.exibir_dados();


    }
}