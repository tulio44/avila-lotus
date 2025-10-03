package avila.lotus.back.util.relatorio.auxiliar;

import java.util.List;

import com.itextpdf.kernel.colors.DeviceRgb;

import avila.lotus.back.modelos.entidades.Agendamento;
import avila.lotus.back.modelos.enumeradores.SubStatus;

public class AuxiliarLancamentoFinanceiro {
  private final Agendamento lanc;
  private final double valor;
  private final boolean isCredito;

  public AuxiliarLancamentoFinanceiro(Agendamento lanc) {
    this.lanc = lanc;
    this.valor = calcularValor();
    this.isCredito = determinarCredito();
  }

  public double getValor() {
    return valor;
  }

  public boolean isCredito() {
    return isCredito;
  }

  private double calcularValor() {
    if (lanc.getSubStatus() == SubStatus.FINALIZADO) {
      return lanc.getValorRecebido() * 2;
    }
    return lanc.getValorRecebido();
  }

  private boolean determinarCredito() {
    return switch (lanc.getStatus()) {
      case APROVADO, PENDENTE -> true;
      case RECUSADO, CANCELADO, CANCELADO_PELO_CLIENTE -> false;
      default -> lanc.getSubStatus() == SubStatus.FINALIZADO || lanc.getSubStatus() == SubStatus.AUSENTE;
    };
  }

  public String getValorFormatado() {
    return String.format("%.2f", valor);
  }

  public String getTipoCreditoDebito() {
    return valor == 0.0 ? "-" : (isCredito ? "C" : "D");
  }

  public String getSubStatusTexto() {
    return lanc.getSubStatus() != null ? lanc.getSubStatus().toString() : "-";
  }

  public double calcularNovoSaldo(double saldoAtual) {
    return isCredito ? saldoAtual + valor : saldoAtual - valor;
  }

  public DeviceRgb getCorValor() {
    return isCredito ? new DeviceRgb(0, 102, 204) : new DeviceRgb(204, 0, 0);
  }

  public DeviceRgb getCorSaldo(double saldo) {
    double novoSaldo = calcularNovoSaldo(saldo);
    return novoSaldo >= 0 ? new DeviceRgb(0, 102, 204) : new DeviceRgb(204, 0, 0);
  }

  public static double calcularReceitasConfirmadas(List<Agendamento> agendamentos) {
    return agendamentos.stream()
        .map(AuxiliarLancamentoFinanceiro::new)
        .filter(AuxiliarLancamentoFinanceiro::isCredito)
        .mapToDouble(AuxiliarLancamentoFinanceiro::getValor)
        .sum();
  }

  public static double calcularDespesas(List<Agendamento> agendamentos) {
    return agendamentos.stream()
        .map(AuxiliarLancamentoFinanceiro::new)
        .filter(l -> !l.isCredito())
        .mapToDouble(AuxiliarLancamentoFinanceiro::getValor)
        .sum();
  }

  public static double calcularFaturamentoBruto(double receitas, double despesas) {
    return receitas + despesas;
  }

  public static double calcularFaturamentoLiquido(double receitas) {
    return receitas;
  }

  public static double calcularSaldoFinal(List<Agendamento> agendamentos, double saldoInicial) {
    double saldo = saldoInicial;
    for (Agendamento ag : agendamentos) {
      AuxiliarLancamentoFinanceiro lancamento = new AuxiliarLancamentoFinanceiro(ag);
      saldo = lancamento.calcularNovoSaldo(saldo);
    }
    return saldo;
  }
}
