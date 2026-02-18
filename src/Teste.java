void main() {
     Cardapio cardapio = new Cardapio();

    String linha = IO.readln("Digite um id de um item de cardápio: ");
    long idSelecionado = Long.parseLong(linha);

    ItemCardapio itemSelecionado = cardapio.itens[((int) idSelecionado) - 1];

    IO.println("== Item cardápio ==");
    IO.println("Id: " + itemSelecionado.id);
    IO.println("Nome: " + itemSelecionado.nome);
    IO.println("Descrição: " + itemSelecionado.descricao);

    if (itemSelecionado.emPromocao) {
        IO.println("Item em promoção !!!");
        double porcentagemDesconto = itemSelecionado.calculaPorcentagemDesconto();
        IO.println("Preço de "+itemSelecionado.preco+" por " + itemSelecionado.precoComDesconto);
        IO.println("Porcentagem de desconto: "+porcentagemDesconto);
    }else{
        IO.println("Preço: " + itemSelecionado.preco);
        IO.println("Item não está em promoção!");
    }

    IO.println("Categoria: " + itemSelecionado.obtemNomeCategoria());
    IO.println("Imposto: " + itemSelecionado.calculaImposto());
    IO.println("--------------");

    IO.println("Soma dos preços: " + cardapio.obtemSomaDosPrecos());
    IO.println("Total de itens em promoção: " + cardapio.obtemTotalDeItensEmPromocao());
}