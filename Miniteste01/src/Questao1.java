/*
PRIMITIVAS:

- Atribuição:
    int x = 0;

- Comparação:
    i < n
    i <= n
    i == n

- Incremento / Decremento:
    i++
    i--
    n + 1

- Operações aritméticas:
    +
    -
    *
    /

- Acesso:
    v[i]

- Chamada de método:
    c.add(i)
    c.contains(x)

--------------------------------------------------

ANÁLISE DE CUSTO:

Cada operação primitiva possui custo O(1).

Estruturas de repetição multiplicam o custo:

for simples:
    O(n)

for aninhado:
    O(n²)

for triplo:
    O(n³)

--------------------------------------------------

COMPLEXIDADE DAS ESTRUTURAS:

                add()          contains()

ArrayList      O(1)*           O(n)
LinkedList     O(1)            O(n)
TreeSet        O(log n)        O(log n)
HashSet        O(1)*           O(1)*

* amortizado

-----------------------------------------------------

Exemplo da prova antiga:

boolean fazAlgo(int n) {
    Collection<Integer> c = new ArrayList<>(n);

    for (int i = 1; i <= n; i++) {
        c.add(i);
    }

    return c.contains(n + 1);
}

a)
    Primitivas:
    - Atribuição:
        i = 1
    - Comparação:
        i <= n
    - Incremento:
        i++
    - Chamada de método:
        c.add(i)
        c.contains(n + 1)
    - Operação aritmética:
        n + 1

b)
    boolean fazAlgo(int n) {
        Collection<Integer> c = new ArrayList<>(n); <--- O(1)

        for (int i = 1; i <= n; i++) {              <--- O(n) - Executa n vezes
            c.add(i);                               <--- O(1)
        }
        return c.contains(n + 1);                   <--- O(n)
    }

    Custo total = O(n) + O(n) = O(n)

c)
    boolean fazAlgo(int n) {
        Collection<Integer> c = new TreeSet<>();   <--- O(1)

        for (int i = 1; i <= n; i++) {              <--- O(n) - Executa n vezes
            c.add(i);                               <--- O(log n)
        }
        return c.contains(n + 1);                   <--- O(log n)
    }

    OBS:
        A complexidade total é determinada pelo termo dominante.

    Custo total = O(n log n) + O(log n) = O(n log n)

    Logo, a complexidade pode mudar dependendo da estrutura de dados utilizada, pois cada
    estrutura possui diferentes custos para operações como add() e contains().

*/
public class Questao1 {}