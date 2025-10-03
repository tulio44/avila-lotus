package avila.lotus.back.util.relatorio.estrutura;

import java.util.List;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import avila.lotus.back.modelos.entidades.Agendamento;
import avila.lotus.back.util.relatorio.auxiliar.AuxiliarLancamentoFinanceiro;

public class TabelaResumoFinanceiro {

  public static void adicionarResumoFinanceiro(Document document, List<Agendamento> agendamentos, double saldoInicial) {
    adicionarSubTitulo(document, "Resumo Financeiro");

    // 🔢 Calcula os dados
    double receitasConfirmadas = AuxiliarLancamentoFinanceiro.calcularReceitasConfirmadas(agendamentos);
    double despesas = AuxiliarLancamentoFinanceiro.calcularDespesas(agendamentos);
    double faturamentoBruto = AuxiliarLancamentoFinanceiro.calcularFaturamentoBruto(receitasConfirmadas, despesas);
    double faturamentoLiquido = AuxiliarLancamentoFinanceiro.calcularFaturamentoLiquido(receitasConfirmadas);
    double saldoFinal = AuxiliarLancamentoFinanceiro.calcularSaldoFinal(agendamentos, saldoInicial);

    // 🧾 Cria a tabela
    Table tabela = criarTabelaResumoFinanceiro(receitasConfirmadas, despesas, faturamentoBruto, faturamentoLiquido,
        saldoFinal);
    document.add(tabela);

    // 🔸 Observação
    Paragraph observacao = new Paragraph(
        "🔸 Observação: O saldo final inclui valores já pagos e também agendamentos pendentes de confirmação ou pagamento.")
        .setFontSize(9)
        .setItalic()
        .setTextAlignment(TextAlignment.LEFT);
    document.add(observacao);

    document.add(new Paragraph("\n"));
  }

  private static void adicionarSubTitulo(Document document, String tituloTexto) {
    Paragraph titulo = new Paragraph(tituloTexto)
        .setFontSize(14)
        .setBold()
        .setTextAlignment(TextAlignment.LEFT);
    document.add(titulo);
  }

  private static Table criarTabelaResumoFinanceiro(double receitasConfirmadas, double despesas, double faturamentoBruto,
      double faturamentoLiquido, double saldoFinal) {
    Table table = new Table(UnitValue.createPercentArray(new float[] { 3, 1 }))
        .setWidth(UnitValue.createPercentValue(100))
        .setMarginTop(10);

    adicionarLinhaResumo(table, "Receitas Confirmadas", formatarValor(receitasConfirmadas));
    adicionarLinhaResumo(table, "Despesas (Reembolsos)", formatarValor(despesas));
    adicionarLinhaResumo(table, "Faturamento Bruto", formatarValor(faturamentoBruto));
    adicionarLinhaResumo(table, "Faturamento Líquido", formatarValor(faturamentoLiquido));
    adicionarLinhaResumo(table, "Saldo Final Disponível", formatarValor(saldoFinal));

    return table;
  }

  private static void adicionarLinhaResumo(Table table, String label, String valorFormatado) {
    table.addCell(Celula.header(label));
    table.addCell(Celula.normal(valorFormatado));
  }

  private static String formatarValor(double valor) {
    return String.format("R$ %.2f", valor);
  }
}
