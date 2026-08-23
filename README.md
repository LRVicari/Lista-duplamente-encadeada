# Lista-duplamente-encadeada

## Nome do aluno

Luiz Roberto Vicari

## Descrição do projeto

Este projeto implementa uma estrutura de dados de Lista Duplamente
Encadeada utilizando a linguagem Java.

A estrutura utiliza objetos da classe Node e referências entre os nós.

## Como a estrutura foi implementada

A lista possui duas referências principais:
begin: referência para o primeiro nó da lista;
end: referência para o último nó da lista.

Cada Node possui três atributos:

value: armazena o valor do nó;
ext: aponta para o próximo nó;
previous: aponta para o nó anterior.

Dessa forma, cada elemento possui uma referência tanto para o próximo
quanto para o elemento anterior.

A estrutura possui os seguintes métodos:

### insertValue

Insere um novo valor no final da lista.

Quando a lista está vazia, o novo nó passa a ser tanto o primeiro
quanto o último elemento.

### deleteValue

Remove a primeira ocorrência de um determinado valor.

O método trata os seguintes casos:

lista vazia
lista com apenas um elemento
remoção do primeiro elemento
 remoção de um elemento do meio
remoção do último elemento
valor não encontrado

### printList

Percorre a lista a partir do primeiro elemento e imprime os valores.

Exemplo:

10 <~> 20 <~> 29 <~> 57

### getSize

Percorre a lista e retorna a quantidade de elementos existentes.

## Exemplo de utilização


DoublyLinkedList list = new DoublyLinkedList();

list.insertValue(10);
list.insertValue(20);
list.insertValue(29);
list.insertValue(57);

list.printList();

list.deleteValue(29);

list.printList();

System.out.println(list.getSize());
