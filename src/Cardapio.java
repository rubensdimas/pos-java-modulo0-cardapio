class Cardapio {
    ItemCardapio[] itens;

    Cardapio() {
        ItemCardapio item1 = new ItemCardapio(1L, "Refresco Chaves", "Suco de limão que parece tamarindo", 5.00, CategoriaCardapio.BEBIDAS);

        ItemCardapio item2 = new ItemCardapioIsento(2L, "Sanduiche de presunto", "Sanduiche de presunto simples", 10.00, CategoriaCardapio.ENTRADA);
        item2.definePromocao(5.99);

        ItemCardapio item3 = new ItemCardapio(2L, "Torta de frango", "Torta sabor frango feita com cuidado", 6.00, CategoriaCardapio.PRATOS_PRINCIPAIS);
        item3.definePromocao(4.99);

        itens = new ItemCardapio[3];
        itens[0] = item1;
        itens[1] = item2;
        itens[2] = item3;
    }

    double obtemSomaDosPrecos(){
        double totalDePrecos = 0.0;

        for (ItemCardapio item : itens) {
            totalDePrecos += item.preco;
        }

        return totalDePrecos;
    }

    int obtemTotalDeItensEmPromocao() {
        int totalItens = 0;

        for (ItemCardapio item : itens){
            if (item.emPromocao) {
                totalItens++;
            }
        }

        return totalItens;
    }

    double obtemPrimeiroPrecoMaiorQueLimite(double precoLimite) {
        double precoMaiorQueLimite = -1.0;
        for (ItemCardapio item : itens) {
            if (item.preco > precoLimite){
                precoMaiorQueLimite = item.preco;
                break;
            }
        }
        return precoMaiorQueLimite;
    }
}