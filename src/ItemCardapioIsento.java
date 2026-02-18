class ItemCardapioIsento extends  ItemCardapio {

    // construtor
    ItemCardapioIsento(long id, String nome, String descricao, double preco, CategoriaCardapio categoria){
        super(id, nome, descricao, preco, categoria);
    }

    // reescrita de método
    double calculaImposto() {
        return 0.0;
    }

}