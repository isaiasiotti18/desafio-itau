package br.com.isaiasiotti.desafioitau.estatistica;

import java.time.OffsetDateTime;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.isaiasiotti.desafioitau.transacao.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/estatistica")
@Slf4j
public class EstatisticaController {

    private final Integer intervaloMaximoEmSegundos = 60;

    private TransacaoRepository repository;

    public EstatisticaController(TransacaoRepository repository) {
        this.repository = repository;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity estatistica() {
        log.info("Calcular as estatisticas");

        final var horaInicial = OffsetDateTime.now().minusSeconds(intervaloMaximoEmSegundos);

        return ResponseEntity.ok(repository.estatistica(horaInicial));

    }
}
