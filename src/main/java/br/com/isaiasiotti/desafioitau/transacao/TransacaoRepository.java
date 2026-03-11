package br.com.isaiasiotti.desafioitau.transacao;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.DoubleStream;

import org.springframework.stereotype.Repository;

import br.com.isaiasiotti.desafioitau.estatistica.EstatisticaDTO;

@Repository
public class TransacaoRepository {

    private List<TransacaoRequest> transacoes = new ArrayList<>();

    public void add(TransacaoRequest transacaoRequest) {
        transacoes.add(transacaoRequest);
    }

    public void delete() {
        transacoes.clear();
    }

    public EstatisticaDTO estatistica(OffsetDateTime horaInicial) {

        if (transacoes.isEmpty()) {
            return new EstatisticaDTO();
        } else {
            final BigDecimal[] valoresFiltrados = transacoes.stream()
                    .filter(t -> t.getDataHora().isAfter(horaInicial) || t.getDataHora().equals(horaInicial))
                    .map(t -> t.getValor())
                    .toArray(BigDecimal[]::new);

            DoubleStream doubleStream = Arrays.stream(valoresFiltrados).mapToDouble(BigDecimal::doubleValue);

            return new EstatisticaDTO(doubleStream.summaryStatistics());
        }

    }

}
