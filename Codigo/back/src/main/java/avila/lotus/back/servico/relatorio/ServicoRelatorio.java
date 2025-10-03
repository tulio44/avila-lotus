package avila.lotus.back.servico.relatorio;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import avila.lotus.back.modelos.entidades.Agendamento;
import avila.lotus.back.repositorio.RepositorioAgendamento;
import avila.lotus.back.util.relatorio.GeradorPdfRelatorio;


@Service
public class ServicoRelatorio {

  @Autowired
  private RepositorioAgendamento repositorioAgendamento;

  public byte[] gerarRelatorioMensal(Long idProfissional, int mes, int ano) throws IOException {
    validarMes(mes);

    YearMonth anoMes = YearMonth.of(ano, mes);
    LocalDate dataInicio = anoMes.atDay(1);
    LocalDate dataFim = anoMes.atEndOfMonth();

    List<Agendamento> agendamentos = repositorioAgendamento
        .buscarPorIdProfissionalEDataEntre(idProfissional, dataInicio, dataFim);

    return GeradorPdfRelatorio.gerar(agendamentos, mes, ano);
  }

  public byte[] gerarRelatorioPeriodo(Long idProfissional, String dataInicio, String dataFim) throws IOException {
    LocalDate inicio = LocalDate.parse(dataInicio);
    LocalDate fim = LocalDate.parse(dataFim);
    List<Agendamento> agendamentos = repositorioAgendamento
        .buscarPorIdProfissionalEDataEntre(idProfissional, inicio, fim);
    
    YearMonth anoMes = YearMonth.from(inicio);
    int mes = anoMes.getMonthValue();
    int ano = anoMes.getYear();
    GeradorPdfRelatorio.gerar(agendamentos, mes, ano);

    return GeradorPdfRelatorio.gerar(agendamentos, mes, ano);
  }

  private void validarMes(int mes) {
    if (mes < 1 || mes > 12) {
      throw new IllegalArgumentException("Mês inválido. Informe um valor entre 1 e 12.");
    }
  }
}