import java.time.LocalDate;

public class Carro {
    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private double preco;
    private LocalDate aquisicao;

    public Carro(String marca, String modelo, String placa, int ano, double preco, LocalDate aquisicao) {
        setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setAno(ano);
        setPreco(preco);
        setAquisicao(aquisicao);
    }

    public double calcularDeprecicao(int previsao){
        int anoFuturo = previsao-2026;
        double deprecicao=0;
        if(previsao<=LocalDate.now().getYear()){
            throw new IllegalArgumentException("Data de previsao de deprecição inválida");
        }
        if(ano>=2016){
            deprecicao = preco*Math.pow(1+0.05,anoFuturo);
        }
        if(ano<2016){
            deprecicao = preco*Math.pow(1+0.07,anoFuturo);
        }
        deprecicao = (preco-deprecicao)+preco;
        return deprecicao;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if(marca==null|| marca.isBlank()){
            throw new IllegalArgumentException("Marca ínvalida");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo==null|| modelo.isBlank()){
            throw new IllegalArgumentException("Modelo ínvalida");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {

        return placa;
    }

    public void setPlaca(String placa) {
        if(placa==null|| placa.isBlank()){
            throw new IllegalArgumentException("Placa ínvalida");
        }
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if(ano<=0){
            throw new IllegalArgumentException("Ano ínvalido");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco<=0){
            throw new IllegalArgumentException("Preço ínvalido");
        }
        this.preco = preco;
    }

    public LocalDate getAquisicao() {
        return aquisicao;
    }

    public void setAquisicao(LocalDate aquisicao) {
        if(aquisicao==null || aquisicao.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Preço ínvalido");
        }
        this.aquisicao = aquisicao;
    }

    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                '}';
    }
}
