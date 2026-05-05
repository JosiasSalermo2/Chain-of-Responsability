public class TipoVacinacaoPoliomielite implements TipoVacinacao{

    private static TipoVacinacaoPoliomielite tipoVacinacaoPoliomielite = new TipoVacinacaoPoliomielite();

    private TipoVacinacaoPoliomielite(){

    }

    public static TipoVacinacaoPoliomielite getTipoVacinacaoPoliomielite(){
        return tipoVacinacaoPoliomielite;
    }



}