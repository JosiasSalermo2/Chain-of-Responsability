public class TipoVacinacaoSarampo implements TipoVacinacao{

    private static TipoVacinacaoSarampo tipoVacinacaoSarampo = new TipoVacinacaoSarampo();

    private TipoVacinacaoSarampo(){

    }

    public static TipoVacinacaoSarampo getTipoVacinacaoSarampo(){
        return tipoVacinacaoSarampo;
    }
}
