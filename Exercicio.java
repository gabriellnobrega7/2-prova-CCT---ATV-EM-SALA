 import java.util.Scanner;

public class Exercicio{

    public static Scanner input = new Scanner(System.in);
//Exercício 1
    public static int buscaSequencial(Produto[] v, int tam, String x){

        for(int i = 0; i < tam; i++){
            if(v[i].descricao == x){
                System.out.println("Descrição encontrada.")
                return i;
            }
        }
        return -1;
    }

// Exercício 2
    public static int buscaBinaria(Venda[] v, int tam, int x){

        int inicio = 0;
        int meio;
        int fim = tam -1;

        while(inicio <= fim){

            meio = (fim - inicio)/ 2;

            if(x == v[meio].id){
                return meio;
            }
            else if(x < v[meio].id){
                fim = meio -1;
            }
            else{
                inicio = meio +1;
            }
        }

        return -1;
    }

// Exercício 3
    public static int alterarProduto(Produto[] v, int tam){
        input.nextLine();
        System.out.println("Digite a descrição do produto:");
        String descricaoDigitada = input.nextLine();

        for(int i = 0; i < tam; i++){

            if(v[i].descricao == descricaoDigitada){
                System.out.println("Produto encontrado!");
                System.out.println("Deixe em branco caso queira alterar");

                System.out.println("Nova descrição ( " + v[i].descricao + ") :");
                String novaDesc = input.nextLine();
                if(!novaDesc.isEmpty()){
                    v[i].descricao = novaDesc;
                }
            
             System.out.println("Nova quantidade em estoque ( " + v[i].qtdEstoque + ") :");
                String qtdTxt = input.nextLine();
                if(!qtdTxt.isEmpty()){
                    v[i].qtdEstoque = Intereger.parseInt(qtdTxt);
                }
            System.out.println("Novo valor unitário ( " + v[i].vlrUnit + ") :");
                String ValorTxt = input.nextLine();
                if(!ValorTxt.isEmpty()){
                    v[i].vlrUnit = Float.parseFloat(valorTxt);
                }
                return 1;
        }
    }
    System.out.println("Produto não encontrado");
    return 0;
}



//Exercício 4
    public static void venda(Produto[] vp, int tamProd, Venda[] vv, int tamVendas){

        int idVenda;
        int posVenda = tamVendas;

        while(true){

            System.out.println("Informe o id da venda: " );
            idVenda = input.nextInt();

            int repetido = 0;

            for(int i = 0; i < tamVendas; i++){

                if(vendas[i].id == idVenda){
                    repetido = repetido + 1;
                }
            }
            if(repetido == 0){
                break;
            }

            System.out.println("Id já existe, digite outro!");


        }
        vendas[posVenda] = new Venda();
        vendas[posVenda].id = idVenda;

        int qtdTipos;
        do{
            System.out.println("Quantos produtos diferentes ?");
            qtdTipos = input.nextInt();
            
        }
        while(qtdTipos < 1 || qtdTipos > 5);
        input.nextLine();

        for(int i = 0; i < qtdTipos; i++){

            int posProd = -1;

            while(posProd == -1){
                System.out.println("Digite a descrição do produto: ");
                String desc = input.nextLine();

                for( int j = 0; j < tamProd; j++){

                    if(produtos[j].descricao.equals(desc) && produtos[j].estoque > 0){

                        posProd = j;
                    }
                }
                if(posProd == -1){
                    System.out.println("Produto não encontrado ou sem estoque");
                }
            }

            int qtdVender;
            int estoqueAtual = produtos[posProd].estoque;

            do{

                System.out.println("Quantidade a vender (1 até " + estoqueAtual + " ) : ");
                qtdVender = input.nextInt();
            } while(qtdVender < 1 || qtdVender > estoqueAtual);


            vendas[posVenda].idProduto[i] = posProd;
            vendas[posVenda].qtdVendida[i] = qtdVender;

            input.nextLine();

        }
        System.out.println("Venda registrada com sucesso!");
}
}