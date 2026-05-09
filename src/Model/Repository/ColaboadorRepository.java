package Model.Repository;


import Model.Entity.Colaborador;

import java.util.HashMap;

public class ColaboadorRepository {

    static Integer id = 0;

    HashMap<Integer, Colaborador> bancoDeColaborador = new HashMap<>();

    public boolean cadastrar(String nome, String email){
        Colaborador colaborador = new Colaborador(nome, email);
        bancoDeColaborador.put(++id,colaborador);
        return true;
    }

}
