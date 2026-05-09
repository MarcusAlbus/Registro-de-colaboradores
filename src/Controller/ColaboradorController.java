package Controller;


import Model.Service.ColaboradorService;

public class ColaboradorController {

    ColaboradorService service = new ColaboradorService();

    public boolean cadastrar(String nome, String email){

       return service.cadastrar(nome, email);

    }


}
