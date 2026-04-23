package br.com.fiap3ESPF.checkpoint2.service;

import br.com.fiap3ESPF.checkpoint2.model.Pedido;
import br.com.fiap3ESPF.checkpoint2.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    /**
     * Cria e persiste um novo pedido.
     */
    public Pedido createPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    /**
     * Retorna a lista de todos os pedidos cadastrados.
     */
    public List<Pedido> readAllPedidos() {
        return pedidoRepository.findAll();
    }

    /**
     * Retorna um pedido pelo ID ou lança EntityNotFoundException.
     */
    public Pedido readPedidoById(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado para o id: " + id));
    }

    /**
     * Atualiza clienteNome e valorTotal de um pedido existente.
     */
    public Pedido updatePedido(Long id, Pedido pedido) {
        return pedidoRepository.findById(id)
                .map(existingPedido -> {
                    existingPedido.setClienteNome(pedido.getClienteNome());
                    existingPedido.setValorTotal(pedido.getValorTotal());
                    return pedidoRepository.save(existingPedido);
                })
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado para o id: " + id));
    }

    /**
     * Remove um pedido pelo ID ou lança EntityNotFoundException.
     */
    public void deletePedidoById(Long id) {
        try {
            pedidoRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException("Pedido não encontrado para o id: " + id);
        }
    }
}
