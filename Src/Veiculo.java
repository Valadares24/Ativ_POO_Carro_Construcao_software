public class Veiculo {
    //atributos da classe 
    private String marca;
    private String modelo;
    private int ano;

    //construtor
    public Veiculo(String marca, String modelo, int ano){//apontar tipo de cada variavel que vai ser inicializada nesse construtor
        //apontar que o objeto instanciado acima vai receber um atributo com valor marca(ex)
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano; 
    }
    //getters e setters

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
    
    public void exibir_dados(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

}
