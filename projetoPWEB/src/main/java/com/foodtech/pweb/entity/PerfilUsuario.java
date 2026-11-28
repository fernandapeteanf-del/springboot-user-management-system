package com.foodtech.pweb.entity;

/**
 * Perfis de acesso suportados pelo sistema Foodtech PWEB.
 */
public enum PerfilUsuario {
    ADMIN("Administrador", "Acesso total administrativo, cadastros estruturais, financeiro e gestão de usuários"),
    USER("Usuário Comum", "Acesso operacional a pedidos, catálogo de produtos, cupons, avaliações, atendimentos e perfil próprio");

    private final String descricao;
    private final String resumoPermissoes;

    PerfilUsuario(String descricao, String resumoPermissoes) {
        this.descricao = descricao;
        this.resumoPermissoes = resumoPermissoes;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getResumoPermissoes() {
        return resumoPermissoes;
    }

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
