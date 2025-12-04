import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Estacionamento {

    private static final int vagasTotais = 20;
    private static final double custoprimeiraHora = 12.00;
    private static final double custoHoraadicional = 8.00;

    private final ArrayList<Veiculo> carrosEstacionados;
    private double faturamentoTotal;
//construtor padrão//
    public Estacionamento() {
        //criação da lista de carros estacionados/
        this.carrosEstacionados = new ArrayList<>();
        this.faturamentoTotal = 0;
    }
    //metodo de busca de um carro pela placa//
    public Veiculo buscarVeiculo(String placa) {
        for (Veiculo v : carrosEstacionados) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }// se não encontrar o carro, retorna sem valor
        return null;
    }
    public int getVagasTotais() {
        return vagasTotais - this.carrosEstacionados.size();
    }
    public double getfaturamentoTotal() {
        return faturamentoTotal;
    }
    //metodo para registrar a entrada de um veículo//
    public boolean registrarVeiculo(Veiculo veiculo) {
        if(getVagasTotais() > 0) {
        this.carrosEstacionados.add(veiculo);
        return true;// Se retornar com sucesso é por que ainda tem vagas//
    }
    return false;//Se retornar falso é porque o estacionamento está cheio//
        }

        //parte copiada do chat gpt:

    public String registrarSaida(String placa, LocalDateTime horaSaida){

        Veiculo veiculoAsair = buscarVeiculo(placa);

        if (veiculoAsair == null){
            return "Erro: O carro com placa " + placa + " não foi encontrado.";
        }

        long minutos = veiculoAsair.getHoradeentrada().until(horaSaida, ChronoUnit.MINUTES);

        long horas = (long) Math.ceil(minutos / 60.0);
        if (horas == 0) horas = 1;

        double valor = calcularValor(horas);

        faturamentoTotal += valor;
        carrosEstacionados.remove(veiculoAsair);

        return "Saída registrada!\n" +
                "Placa: " + placa + "\n" +
                "Tempo: " + horas + " hora(s)\n" +
                "Valor: R$ " + valor;
    }
//adaptado com chatgpt

    private double calcularValor(long horas){
        if (horas <= 1) {
            return custoprimeiraHora;
        }
        return custoprimeiraHora + (horas - 1) * custoHoraadicional;
    }

public String listarVeiculos(){
    if (carrosEstacionados.isEmpty()){
        return "Nenhum veiculo encontrado.";
    }
    StringBuilder lista = new StringBuilder("--- VEÍCULOS ATUAIS ---\n");
    for (Veiculo v : carrosEstacionados) {
        lista.append("- ").append(v.toString()).append("\n");
    }
    return lista.toString();
}
}









