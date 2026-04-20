package com.inaciodec.todo_backend.service;

import com.inaciodec.todo_backend.model.Tarefa;
import com.inaciodec.todo_backend.repository.TarefaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TarefaServiceIntegrationTest {

    @Autowired
    private TarefaService service;

    @Autowired
    private TarefaRepository repository;

    @Test
    void deveCriarEBuscarTarefaNoBanco() {
        Tarefa nova = new Tarefa();
        nova.setNome("Integracao criar");
        nova.setDescricao("Teste de integracao");
        nova.setStatus("PENDENTE");

        Tarefa criada = service.criar(nova);
        Tarefa encontrada = service.buscarPorId(criada.getId());

        assertNotNull(criada.getId());
        assertEquals("Integracao criar", encontrada.getNome());
    }

    @Test
    void deveAtualizarTarefaNoBanco() {
        Tarefa original = new Tarefa();
        original.setNome("Nome original");
        original.setDescricao("Descricao original");
        original.setStatus("PENDENTE");
        original = repository.save(original);

        Tarefa payload = new Tarefa();
        payload.setNome("Nome atualizado");
        payload.setDescricao("Descricao atualizada");
        payload.setStatus("CONCLUIDA");
        payload.setObservacoes("Atualizada por teste de integracao");

        Tarefa atualizada = service.atualizar(original.getId(), payload);

        assertEquals("Nome atualizado", atualizada.getNome());
        assertEquals("Descricao atualizada", atualizada.getDescricao());
        assertEquals("CONCLUIDA", atualizada.getStatus());
        assertEquals("Atualizada por teste de integracao", atualizada.getObservacoes());
    }

    @Test
    void deveListarEDeletarTarefaNoBanco() {
        Tarefa t1 = new Tarefa();
        t1.setNome("Listar 1");
        t1.setStatus("PENDENTE");

        Tarefa t2 = new Tarefa();
        t2.setNome("Listar 2");
        t2.setStatus("PENDENTE");

        service.criar(t1);
        Tarefa criada2 = service.criar(t2);

        List<Tarefa> tarefas = service.listarTodas();
        assertEquals(2, tarefas.size());

        service.deletar(criada2.getId());

        RuntimeException excecao = assertThrows(RuntimeException.class, () -> service.buscarPorId(criada2.getId()));
        assertEquals("Tarefa não encontrada", excecao.getMessage());
    }
}
