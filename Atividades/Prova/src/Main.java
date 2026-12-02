import java.text.DecimalFormat;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro("Volkswagen","Gol","FTX2A45",2010,21000, LocalDate.of(2025,3,14));
        Carro c2 = new Carro("Chevrolet","Onix","JKM9B12",2015,38000, LocalDate.of(2025,11,29));
        Carro c3 = new Carro("Honda","Civic","LPR4C67",2010,34000, LocalDate.of(2024,6,7));
        Carro c4 = new Carro("Chevrolet","Cruze","QWE7D89",2019,79000, LocalDate.of(2026,1,18));
        Carro c5 = new Carro("Volkswagen","Polo","ZTR1F23",2019,58000, LocalDate.of(2025,8,25));
        Revendedora loja = new Revendedora();
        loja.adicionarCarro(c1);
        loja.adicionarCarro(c2);
        loja.adicionarCarro(c3);
        loja.adicionarCarro(c4);
        loja.adicionarCarro(c5);
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("Procurar Placa == "+loja.procurarPlaca("JKM9B12"));
        System.out.println("Procurar Carro mais caro a partir de tal ano == "+loja.procurarCarroCaroAno(2010));
        System.out.println("Procurar Marca e intervalo de valor X e Y == "+loja.procurarMarcaPreco("Chevrolet",79000,37000));
        System.out.println("Calcular deprecição de valor de veículo == "+ df.format(c1.calcularDeprecicao(2030)));
    }
}
