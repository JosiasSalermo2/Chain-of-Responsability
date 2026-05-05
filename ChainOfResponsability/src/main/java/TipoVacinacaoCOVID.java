public class TipoVacinacaoCOVID implements TipoVacinacao{

    private static TipoVacinacaoCOVID tipoVacinacaoCOVID = new TipoVacinacaoCOVID();

    private TipoVacinacaoCOVID(){

    }

    public static TipoVacinacaoCOVID getTipoVacinacaoCOVID(){
        return tipoVacinacaoCOVID;
    }
}
