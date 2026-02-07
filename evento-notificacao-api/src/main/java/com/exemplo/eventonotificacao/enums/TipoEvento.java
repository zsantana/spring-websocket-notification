package com.exemplo.eventonotificacao.enums;

public enum TipoEvento {
    EVENTO_1("Evento do tipo 1", "Notificação para evento tipo 1"),
    EVENTO_2("Evento do tipo 2", "Notificação para evento tipo 2"),
    EVENTO_3("Evento do tipo 3", "Notificação para evento tipo 3");

    private final String descricao;
    private final String mensagemPadrao;

    TipoEvento(String descricao, String mensagemPadrao) {
        this.descricao = descricao;
        this.mensagemPadrao = mensagemPadrao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getMensagemPadrao() {
        return mensagemPadrao;
    }
}
