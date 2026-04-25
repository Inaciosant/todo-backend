package com.inaciodec.todo_backend.service;

import com.inaciodec.todo_backend.model.Tarefa;
import com.inaciodec.todo_backend.repository.TarefaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TarefaServiceTest {

    @Mock
    private TarefaRepository repository;

    @InjectMocks
    private TarefaService service;

    @Test
    void deveCriarTarefaComSucesso() {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Configurar Docker");

        when(repository.save(any(Tarefa.class))).thenReturn(tarefa);

        Tarefa tarefaSalva = service.criar(tarefa);

        assertNotNull(tarefaSalva);
        assertEquals("Configurar Docker", tarefaSalva.getNome());
        verify(repository, times(1)).save(tarefa);
    }

    @Test
    void deveListarTodasAsTarefas() {
        Tarefa t1 = new Tarefa();
        t1.setNome("Tarefa 1");

        Tarefa t2 = new Tarefa();
        t2.setNome("Tarefa 2");

        when(repository.findAll()).thenReturn(List.of(t1, t2));

        List<Tarefa> tarefas = service.listarTodas();

        assertEquals(2, tarefas.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void deveBuscarTarefaPorIdComSucesso() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setNome("Estudar Spring");

        when(repository.findById(1L)).thenReturn(Optional.of(tarefa));

        Tarefa resultado = service.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("Estudar Spring", resultado.getNome());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoBuscarIdInexistente() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        RuntimeException excecao = assertThrows(RuntimeException.class, () -> service.buscarPorId(999L));

        assertEquals("Tarefa não encontrada", excecao.getMessage());
        verify(repository, times(1)).findById(999L);
    }

    @Test
    void deveAtualizarTarefaComSucesso() {
        Tarefa existente = new Tarefa();
        existente.setId(1L);
        existente.setNome("Nome antigo");
        existente.setDescricao("Descrição antiga");
        existente.setStatus("PENDENTE");
        existente.setObservacoes("Obs antiga");

        Tarefa atualizada = new Tarefa();
        atualizada.setNome("Nome novo");
        atualizada.setDescricao("Descrição nova");
        atualizada.setStatus("CONCLUIDA");
        atualizada.setObservacoes("Obs nova");

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(Tarefa.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Tarefa resultado = service.atualizar(1L, atualizada);

        assertEquals("Nome novo", resultado.getNome());
        assertEquals("Descrição nova", resultado.getDescricao());
        assertEquals("CONCLUIDA", resultado.getStatus());
        assertEquals("Obs nova", resultado.getObservacoes());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(existente);
    }

    @Test
    void deveDeletarTarefaComSucesso() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(3L);

        when(repository.findById(3L)).thenReturn(Optional.of(tarefa));
        doNothing().when(repository).deleteById(3L);

        service.deletar(3L);

        verify(repository, times(1)).findById(3L);
        verify(repository, times(1)).deleteById(3L);
    }
}
