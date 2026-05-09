package Model.Service;

import Model.Repository.ColaboadorRepository;

public class ColaboradorService {

        ColaboadorRepository repository = new ColaboadorRepository();

    public boolean cadastrar(String nome, String email){

        nomeVazio(nome);
        emailVazio(email);
        return repository.cadastrar(nome, email);

    }



    public void emailVazio(String email){
        if(!email.endsWith("@weg.net")){
            throw new IllegalArgumentException("Email invalido");
        }
    }

    public void nomeVazio(String nome){
        if(nome.isBlank()){
            throw new IllegalArgumentException("Nome não pode ser vazio!!!");
        }
    }

}
