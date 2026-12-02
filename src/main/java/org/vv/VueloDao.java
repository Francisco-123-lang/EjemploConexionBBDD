package org.vv;

import java.util.List;

public interface VueloDao {
    Vuelo buscarPorId(int id);
    List<Vuelo> buscarTodos();
    int guardar(Vuelo v);
    void actualizar(Vuelo v);
    void eliminarPorId(int id);
}