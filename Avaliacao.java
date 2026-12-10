
//Autor: Lucas Souza Xavier
//subrotina para verificar nomes duplicados
    boolean verificar(String nomes[], String nomeProcurado, int totCad){
        int count = 0;
        boolean encontrado = true;

        while (!encontrado && (count < totCad)){
            if (nomes[count] .equalsIgnoreCase(nomeProcurado))
                encontrado = true;
            else
                count++;
        }
        return encontrado;
    }
    //subrotina de cadastro de nomes e quantidade
    int cadastro(String nomes[], int quantidade[]){
        int qtdItens;
        do{
            qtdItens = Integer.parseInt(IO.readln("Deseja cadastrar quantos medicamentos? *Atenção, tenha em mente que o suportado é a faixa de 1 a 20"));
            if (qtdItens < 1 || qtdItens > 20)
                IO.println("Quantidade inválida, por favor digite uma valor na faixa de 1 a 20");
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
                estoque = Integer.parseInt(IO.readln("Estoque em: *Atenção, tenha em mente que o suportado é a faixa de 0 a 500"));
                if (estoque < 0 || estoque > 500)
                    IO.println("A quantidade digitada é inválida, por favor digitar na faixa de 0 a 500");
            }
            while(estoque < 0 || estoque > 500);

            quantidade[count] = estoque;
        }
        return qtdItens;
    }
    //subrotina de ordenação 
    void ordenar(String nomes[], int quantidade[], int totCad){
        String nomeAuxiliar;
        int quantidadeAuxiliar;

        for (int count = 0; count < (totCad - 1); count++){
            for (int cont = 1; cont < totCad; cont++){
                if (nomes[count] .compareToIgnoreCase(nomes[cont]) > 0){
                    nomeAuxiliar = nomes[cont];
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
    void listagemMed(String nomes[], int quantidade[], int totCad){
        if (totCad == 0)
            IO.println("Medicamento não cadastro no estoque");
        else {
            IO.println("Lista dos medicamentos: ");
            for (int count = 0; count < totCad; count++){
                String status;
                if (quantidade[count] < 10)
                    status = "Repor estoque";
                else
                    status = "Disponível";
                IO.println(nomes[count] + " - " + quantidade[count] + " - " + status);  
            }
                 
        }
    }
    //subrotina de pesquisa binária
    int pesqMed(String nomeProcurado, String nomes[], int totCad){
        int inicio = 0;
        int fim = totCad - 1;
        int meio = 0;
        boolean encontrado = false;

        while(inicio <= fim && !encontrado){
            meio = (inicio + fim) / 2;
            if (nomes[meio] .equalsIgnoreCase(nomeProcurado))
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
        //menu

    }