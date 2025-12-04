import java.time.LocalDateTime;

//Criação da classe do veículo//
public class Veiculo {

// Atributos que inglobam a classe veículo//
    private String placa;
    private LocalDateTime horadeEntrada;
//Metodo construtor com 2 parametros//
    public Veiculo (String placa, LocalDateTime horadeentrada){
     this.placa = placa;
        this.horadeEntrada = horadeentrada;
}
//Metodo que retorna a placa do veículo e o horário que o veículo entrou (2 metodos)//
        public String getPlaca() {
            return this.placa;
}
             public LocalDateTime getHoradeentrada() {
                 return this.horadeEntrada;
    }
    @Override
    public String toString() {
        // Formata a data para remover o 'T'
        return "Placa: " + this.placa + ", Entrou em: " + this.horadeEntrada.toString().replace('T', ' ').substring(0, 16);
    }

}
