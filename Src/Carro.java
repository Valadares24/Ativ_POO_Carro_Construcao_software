public class Carro extends Veiculo {
    public Carro(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    private int numero_portas;


    public Carro(String marca, String modelo, int ano, int numero_portas) {
        super(marca, modelo, ano);
        this.numero_portas = numero_portas;
    }
    public int getNumero_portas() {
        return numero_portas;
    }
    public void setNumero_portas(int numero_portas) {
        this.numero_portas = numero_portas;
    }

    @Override
    public void exibir_dados() {
        super.exibir_dados();
        System.out.println("Número de portas: " + numero_portas);
    }

}
