package com.revisao.encapsulamento.validacaoLogin;

public class Acesso {
    private String loginCorreto;
    private String senhaCorreta;

    public Acesso(String loginCorreto, String senhaCorreta){
        this.loginCorreto = loginCorreto;
        this.senhaCorreta = senhaCorreta;
    }

    public boolean validarAcesso(String loginDigitado, String senhaDigitada){
       return loginCorreto.equals(loginDigitado) && senhaCorreta.equals(senhaDigitada);
    }

}
