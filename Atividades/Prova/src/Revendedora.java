import java.util.ArrayList;
import java.util.List;

public class Revendedora {
    private List<Carro> carros;

    public Revendedora(){
        carros = new ArrayList<>();
    }
    public void adicionarCarro(Carro c){
        carros.add(c);
    }
    public Carro procurarPlaca(String placa){
        Carro finder=null;
        for(Carro c : carros){
            if(placa.equals(c.getPlaca())){
                finder=c;
            }
        }

        return finder;
    }
    public List<Carro> procurarMarcaPreco(String marca,double intervaloMaior,double intervaloMenor){
        //IntervaloMaior é responsável por definir o teto do intervalo e o IntervaloMenor é responsável pelo mínimo do intervalo
        List<Carro> finder = new ArrayList<>();
        for (Carro c : carros){
            if(marca.equals(c.getMarca()) && c.getPreco()>=intervaloMenor && c.getPreco()<=intervaloMaior){
                finder.add(c);
            }
        }
        return finder;
    }
    public Carro procurarCarroCaroAno(int ano){
        double precoMaior= Double.MIN_VALUE;
        Carro carroMaisCaro=null;
        for(Carro c : carros){
            if(c.getAno()==ano && c.getPreco()>=precoMaior){
                carroMaisCaro=c;
            }
        }
        return carroMaisCaro;
    }
}
