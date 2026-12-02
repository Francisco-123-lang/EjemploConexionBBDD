package org.vv;

public class Main {
    public static void main(String[] args) {
        VueloDao dao = new VueloDaoJdbc();
        for (Vuelo v : dao.buscarTodos()) {
            System.out.println(v);
        }
    }
}