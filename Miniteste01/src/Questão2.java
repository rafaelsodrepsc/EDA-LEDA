/*
Modelo a ser seguido de comentario:

OBJETIVO:
IDEIA:
CASO BASE:
RECORRÊNCIA:
COMPLEXIDADE:

Não é possível aplicar o Método Mestre pois
a recorrência não possui divisão do problema.
ÁRVORE DE RECURSÃO:

ou

Explicação do Método Mestre.
*/
public boolean temPar(int[] v, int i) {
    if (i < 0) return false;
    if (v[i] % 2 == 0) return true;
    return temPar(v, i - 1);
}

/*
OBJETIVO:
Verificar se existe algum número par no vetor.

IDEIA:
Percorre o vetor recursivamente do final para o início.

CASO BASE:
Quando i < 0, significa que todos os elementos foram verificados
e nenhum número par foi encontrado.

RECORRÊNCIA:
T(n) = T(n-1) + 1

COMPLEXIDADE:
O(n)

OBS:
Não é possível aplicar o Método Mestre, pois a recorrência
não está no formato T(n) = aT(n/b) + f(n).

ÁRVORE DE RECURSÃO:

T(n)
 ↓
T(n-1)
 ↓
T(n-2)
 ↓
...
 ↓
T(1)

ANÁLISE:

Cada chamada recursiva gera apenas UMA nova chamada.

Cada nível possui custo constante O(1).

Como o problema é reduzido de 1 em 1,
existem aproximadamente n níveis.

Soma dos custos:

O(1) + O(1) + ... + O(1)

RESULTADO:

O(n)
*/

public int soma(int[] v, int i) {
    if (i < 0) return 0;
    return v[i] + soma(v, i - 1);
}

/*
OBJETIVO:
Somar todos os elementos do vetor utilizando recursão.

IDEIA:
A função soma o elemento atual com o resultado da soma
dos elementos anteriores.

CASO BASE:
Quando i < 0, significa que todos os elementos já foram somados.

RECORRÊNCIA:
T(n) = T(n-1) + 1

COMPLEXIDADE:
O(n)

OBS:
Não é possível aplicar o Método Mestre, pois a recorrência
não divide o problema em subproblemas menores proporcionais.


ÁRVORE DE RECURSÃO -- SOMA RECURSIVA:

T(n)
 ↓
T(n-1)
 ↓
T(n-2)
 ↓
...
 ↓
T(1)

ANÁLISE:

Cada chamada soma um elemento do vetor.

Existe apenas UMA chamada recursiva por nível.

Cada nível possui custo constante O(1).

Como existem n níveis:

O(1) * n

RESULTADO:

O(n)
*/

public int fatorial(int n) {
    if (n == 0) return 1;
    return n * fatorial(n - 1);
}

/*
OBJETIVO:
Calcular o fatorial de um número utilizando recursão.

IDEIA:
O fatorial de n é calculado multiplicando n pelo fatorial de n-1.

CASO BASE:
Quando n == 0, o resultado é 1.

RECORRÊNCIA:
T(n) = T(n-1) + 1

COMPLEXIDADE:
O(n)

OBS:
Não é possível aplicar o Método Mestre, pois a recorrência
não possui divisão do problema.

ÁRVORE DE RECURSÃO:

T(n)
 ↓
T(n-1)
 ↓
T(n-2)
 ↓
...
 ↓
T(1)

ANÁLISE:

Cada chamada recursiva gera apenas UMA nova chamada.

Cada nível possui custo constante O(1).

Como o problema é reduzido de 1 em 1,
existem aproximadamente n níveis.

Soma dos custos:

O(1) + O(1) + ... + O(1)

RESULTADO:

O(n)
*/

public int buscaBinaria(int[] v, int inicio, int fim, int target) {
    if (inicio > fim) return -1;

    int meio = (inicio + fim) / 2;

    if (v[meio] == target) return meio;

    if (v[meio] < target)
        return buscaBinaria(v, meio + 1, fim, target);

    return buscaBinaria(v, inicio, meio - 1, target);
}

/*
OBJETIVO:
Encontrar um elemento em um vetor ordenado utilizando busca binária.

IDEIA:
A cada chamada recursiva, o vetor é dividido pela metade,
eliminando metade dos elementos da busca.

CASO BASE:
Quando inicio > fim, significa que o elemento não existe no vetor.

RECORRÊNCIA:
T(n) = T(n/2) + 1

COMPLEXIDADE:
O(log n)

MÉTODO MESTRE:
a = 1
b = 2
f(n) = 1

n^(log_b(a)) = n^(log_2(1)) = n^0 = 1

Como f(n) = Θ(1), temos o Caso 2 do Método Mestre.

RESULTADO:
T(n) = Θ(log n)

ÁRVORE DE RECURSÃO -- BUSCA BINÁRIA:

T(n)
 ↓
T(n/2)
 ↓
T(n/4)
 ↓
T(n/8)
 ↓
...

ANÁLISE:

A cada chamada recursiva o problema é dividido pela metade.

Cada nível possui custo constante O(1).

Quantidade de níveis:

n / 2^k = 1

n = 2^k

k = log₂(n)

Soma dos custos:

O(1) * log(n)

RESULTADO:

O(log n)
*/

public int maior(int[] v, int i){
    if (i == 0) return v[i];

    int maiorAux = maior(v,i-1);

    if (v[i] > maiorAux) return v[i];

    return maiorAux;
}
/*
OBJETIVO:
Encontrar o item de maior valor em um vetor de inteiros

IDEIA:
É feito uma verificação do maior anterior (maiorAux), comparando o elemento atual com o maior valor encontrado
nos índices anteriores.

CASO BASE:
Quando i == 0, ou seja, o vetor só tem 1 elemento

RECORRÊNCIA:
T(n) = T(n-1) + 1

COMPLEXIDADE:
O(n)

OBS:
Não é possível aplicar o Método Mestre, pois a recorrência
não possui divisão do problema.

ÁRVORE DE RECURSÃO -- MAIOR ELEMENTO:

T(n)
 ↓
T(n-1)
 ↓
T(n-2)
 ↓
...
 ↓
T(1)

ANÁLISE:

Cada chamada verifica um elemento do vetor.

Existe apenas UMA chamada recursiva por nível.

Cada nível possui custo O(1).

Como existem n níveis:

O(1) * n

RESULTADO:

O(n)
*/

public int potencia(int base, int expo){
    if (expo == 0) return 1;
    return base * potencia(base, expo-1);
}
/*
OBJETIVO:
Calcular a potência de um número utilizando recursão.

IDEIA:
A cada chamada recursiva, é visto que A cada chamada recursiva, a base é multiplicada
pelo resultado da potência com expoente menor, enquanto o expoente é decrementado
até chegar em 0.

CASO BASE:
Quando expo == 0, é visto que o valor é 1, pois qualquer numero elevado a zero é igual a 1

RECORRÊNCIA:
T(n) = T(n-1) + 1

COMPLEXIDADE:
O(n)

OBS:
Não é possível aplicar o Método Mestre, pois a recorrência
não possui divisão do problema.

ÁRVORE DE RECURSÃO:

T(n)
 ↓
T(n-1)
 ↓
T(n-2)
 ↓
...
 ↓
T(1)

ANÁLISE:

A cada chamada o expoente é decrementado em 1.

Cada nível possui custo constante O(1).

Como existem n níveis:

O(1) * n

RESULTADO:

O(n)
 */

public class Questão2 {}

void main() {}
