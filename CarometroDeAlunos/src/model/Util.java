package model;

public class Util {

    private static Usuario usuarioLogado = null;

    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void setUsuarioLogado(Usuario usuarioLogado) {
        Util.usuarioLogado = usuarioLogado;
    }
}
