
//Autor: Lucas Souza Xavier, BSI 2026.2
    //subrotina de cadastrar nomes e quantidade
    int cadastrarMedicamentos(String nomes[], int quantidade[]){
        int qtdItens;
        do{
            qtdItens = Integer.parseInt(IO.readln("Deseja cadastrar quantos medicamentos? *Atenção, tenha em mente que o suportado é a faixa de 1 a 20(inclusive) "));
            if (qtdItens < 1 || qtdItens > 20)
                IO.println("Quantidade inválida, por favor digite uma valor na faixa de 1 a 20: ");
        }
        while(qtdItens < 1 || qtdItens > 20);

        for (int count = 0; count < qtdItens; count++){
            IO.println("Medicamento " + (count + 1));
            String nomeMedicamento;
            boolean duplicado;

            do{
                nomeMedicamento = IO.readln("Digite o nome do medicamento: ");
                duplicado = verificar(nomes, nomeMedicamento, count);
                if (duplicado)
                    IO.println("Esse medicamento já foi cadastrado, por favor digite outro nome");
            }
            while(duplicado);

            nomes[count] = nomeMedicamento;

            int estoque;
            do{
                estoque = Integer.parseInt(IO.readln("Estoque em: *Atenção, tenha em mente que o suportado é a faixa de 0 a 500(inclusive) "));
                if (estoque < 0 || estoque > 500)
                    IO.println("A quantidade digitada é inválida, por favor digitar na faixa de 0 a 500(inclusive)");
            }
            while(estoque < 0 || estoque > 500);

            quantidade[count] = estoque;
        }
        return qtdItens;
    }
    //subrotina para verificar nomes duplicados
    boolean verificar(String nomes[], String nomeProcurado, int totCad){
        int count = 0;
        boolean encontrado = false;

        while (!encontrado && (count < totCad)){
            if (nomes[count] .compareToIgnoreCase(nomeProcurado) == 0)
                encontrado = true;
            else
                count++;
        }
        return encontrado;
    }
    //subrotina de ordenação 
    void ordenarMedicamentos(String nomes[], int quantidade[], int totCad){
        String nomeAuxiliar;
        int quantidadeAuxiliar;

        for (int count = 0; count < (totCad - 1); count++){
            for (int cont = (count + 1); cont < totCad; cont++){
                if (nomes[count] .compareToIgnoreCase(nomes[cont]) > 0){
                    nomeAuxiliar = nomes[count];
                    nomes[count] = nomes[cont];
                    nomes[cont] = nomeAuxiliar;
                    
                    quantidadeAuxiliar = quantidade[count];
                    quantidade[count] = quantidade[cont];
                    quantidade[cont] = quantidadeAuxiliar;
                }
            }
        }
    }
    //subrotina para listagem e quantidade disponível
    void listarMedicamentos(String nomes[], int quantidade[], int totCad){
        if (totCad == 0)
            IO.println("Medicamento não cadastrado no estoque");
        else {
            IO.println("Lista dos medicamentos: ");
            int count = 0;
            while(count < totCad){
                String status;
                if (quantidade[count] < 10)  
                    status = "Repor estoque";
                else
                    status = "Disponível";
                IO.println(nomes[count] + " - " + quantidade[count] + " - " + status);
                count++;
            }
                 
        }
    }
    //subrotina de pesquisa binária
    int pesquisarMedicamento(String nomeProcurado, String nomes[], int totCad){
        int inicio = 0;
        int fim = totCad - 1;
        int meio = 0;
        boolean encontrado = false;

        while(inicio <= fim && !encontrado){
            meio = (inicio + fim) / 2;
            if (nomes[meio] .compareToIgnoreCase(nomeProcurado) == 0)
                encontrado = true;
            else
                if (nomeProcurado .compareToIgnoreCase(nomes[meio]) < 0)
                    fim = meio - 1;
                else
                    inicio = meio + 1;
        }
        if (encontrado)
            return meio;
        else
            return -1;
    }
    void main (){
        //menu visualmente igual ao que está no documento da atividade
        var nomes = new String[20];
        var quantidade = new int [20];
        int totCad = 0;
        int escolha;

        do{
            IO.println("=== MENU PRINCIPAL: ESTOQUE DA FARMÁCIA ===");
            IO.println("1 - Cadastrar Medicamentos e Quantidades");
            IO.println("2 - Exibir Lista de Medicamentos");
            IO.println("3 - Buscar Medicamento");
            IO.println("4 - Sair");
            escolha = Integer.parseInt(IO.readln("Escolha uma opção: "));

            switch (escolha) {
                case 1:
                    totCad = cadastrarMedicamentos(nomes, quantidade);
                    ordenarMedicamentos(nomes, quantidade, totCad);
                    IO.println("Cadastro realizado e estoque foi ordenado");    
                    break;
                case 2:
                    listarMedicamentos(nomes, quantidade, totCad);
                    break;
                case 3:
                    if (totCad == 0)
                        IO.println("Estoque vazio, cadastre algum medicamento");
                    else {
                        String nomeDesejado = IO.readln("Digite o nome do medicamento que deseja procurar: ");
                        int endereco = pesquisarMedicamento(nomeDesejado, nomes, totCad);
                        if (endereco != -1) {
                            String status;
                            if (quantidade[endereco] < 10)
                                status = "Repor estoque";
                            else
                                status = "Disponível";
                            IO.println("Medicamento foi encontrado: " + nomes[endereco] + " - " + quantidade[endereco] + " - " + status);
                        }
                        else
                            IO.println("O medicamento não está cadastrado no estoque");   
                    }
                    break;
                case 4:
                    IO.println("saindo...");
                    break;
                default:
                    IO.println("Essa opção não está disponível, selecione de 1 a 4");
                    break;
            }
        }
        while(escolha != 4);

    }