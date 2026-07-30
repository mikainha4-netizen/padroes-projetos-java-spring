package com.example.pedidos.controller;

import com.example.pedidos.pedido.PedidoFacade;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoFacade pedidoFacade;

    public PedidoController(PedidoFacade pedidoFacade) {
        this.pedidoFacade = pedidoFacade;
    }
    @PostMapping
    public String criarPedido(@RequestParam int quantidade,
                              @RequestParam double valorUnitario,
                              @RequestParam String metodoPagamento) {
        return pedidoFacade.processarPedido(quantidade, valorUnitario, metodoPagamento);
    }
}
