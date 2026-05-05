public class Vacinacao {

    private TipoVacinacao tipoVacinacao;
    private Crianca crianca;

    public Vacinacao(TipoVacinacao tipoVacinacao, Crianca crianca){
        this.tipoVacinacao = tipoVacinacao;
        this.crianca = crianca;
    }

    public TipoVacinacao getTipoVacinacao(){
        return tipoVacinacao;
    }

    public void setTipoVacinacao(TipoVacinacao tipoVacinacao){
        this.tipoVacinacao = tipoVacinacao;
    }

    public Crianca getCrianca(){
        return crianca;
    }

    public void setCrianca(Crianca crianca){
        this.crianca = crianca;
    }

    @Override
    public String toString() {
        return "Vacinacao{" +
                "tipoVacinacao=" + tipoVacinacao.getClass().getSimpleName() +
                ", crianca=" + crianca.getNome() +
                '}';
    }





}
