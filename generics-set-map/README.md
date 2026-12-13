# Generics, Set e Map — Exemplos em Java

Projeto IntelliJ com todos os exemplos do capítulo **"Generics, Set, Map"** do curso *Programação Orientada a Objetos com Java* (Prof. Dr. Nelio Alves — educandoweb.com.br).

## Como abrir no IntelliJ

1. Descompacte o `.zip`.
2. No IntelliJ: **File → Open…** e selecione a pasta `generics-set-map` (a que contém `generics-set-map.iml`).
3. Se o IntelliJ pedir um JDK: **File → Project Structure → Project → SDK** e escolha um JDK 17 ou mais recente.
4. Abra o `Program.java` de qualquer pacote e clique no ▶ verde ao lado do `main`.

> **Arquivos de entrada:** os exemplos que leem arquivo pedem o caminho. Basta apertar **ENTER** para usar o arquivo de exemplo da pasta `data/` (o diretório de trabalho padrão do IntelliJ é a raiz do projeto). Também dá para digitar um caminho completo, como `c:\temp\in.txt`.

## Estrutura

```
generics-set-map/
├── data/                  arquivos de entrada de exemplo
│   ├── products.csv       (ex02)
│   ├── log.txt            (ex11)
│   └── votes.csv          (ex15)
└── src/
    ├── util/FileInput.java
    └── exNN_.../Program.java  (um pacote por exemplo, cada um com seu main)
```

## Exemplos

| Pacote | Tema | O que demonstra |
|---|---|---|
| `ex01_generics` | Introdução aos Generics | `PrintService<T>` reutilizável e type-safe (lê N valores, imprime e mostra o primeiro) |
| `ex02_generics_delimitados` | Genéricos delimitados | `CalculationService.max` com `<T extends Comparable<? super T>>`; produto mais caro lido de arquivo |
| `ex03_curinga` | Tipos curinga | Generics são invariantes; `List<?>` como supertipo; não se pode adicionar em `List<?>` |
| `ex04_curingas_delimitados` | Curingas delimitados | `totalArea(List<? extends Shape>)` com `Circle` e `Rectangle` |
| `ex05_get_put` | Princípio get/put | Covariância (`extends`), contravariância (`super`) e `copy(source, destiny)` |
| `ex06_hashcode_equals` | hashCode e equals | `equals`/`hashCode` em `String` e numa classe `Client` personalizada |
| `ex07_set_demo1` | Set | `HashSet`, `TreeSet`, `LinkedHashSet`, `contains`, `removeIf` |
| `ex08_set_operacoes` | Set | União (`addAll`), interseção (`retainAll`), diferença (`removeAll`) |
| `ex09_set_igualdade` | Como Set testa igualdade | `HashSet<Product>.contains` com e sem `hashCode`/`equals` |
| `ex10_treeset` | Como TreeSet compara | `Product implements Comparable<Product>` ordenado pelo nome |
| `ex11_set_log_usuarios` | Exercício resolvido (Set) | Conta usuários distintos de um log (ISO 8601) |
| `ex12_set_alunos_cursos` | Exercício proposto (Set) | Total de alunos distintos nos cursos A, B e C |
| `ex13_map_cookies` | Map | `TreeMap` com `put`, `remove`, `containsKey`, `get`, `size`, `keySet` |
| `ex14_map_produtos` | Map | `HashMap<Product, Double>` com objeto personalizado como chave |
| `ex15_map_votos` | Exercício proposto (Map) | Soma de votos por candidato lidos de um `.csv` |

## Saídas esperadas

**ex01** (entrada `3`, `10`, `8`, `23`)
```
[10, 8, 23]
First: 10
```

**ex02**
```
Most expensive:
IPhone X, 910.00
```

**ex08**
```
Union: [0, 2, 4, 5, 6, 7, 8, 9, 10]
Intersection: [5, 6, 8, 10]
Difference: [0, 2, 4]
```

**ex11**
```
Total users: 4
```

**ex12** (A: 21 35 22 · B: 21 50 · C: 42 35 13)
```
Total students: 6
```

**ex15**
```
Alex Blue: 76
Maria Green: 71
Bob Brown: 61
```

## Experimentos sugeridos

- **ex09 / ex14:** comente `hashCode()` e `equals()` em `Product` e rode de novo. O resultado vira `false`, porque sem eles a comparação é feita por referência.
- **ex10:** remova o `implements Comparable<Product>`. O `TreeSet` lança `ClassCastException`.
- **ex03 / ex04 / ex05:** descomente as linhas marcadas com `// erro de compilação` para ver o erro no editor.
- **ex01:** troque `PrintService<Integer>` por `PrintService<String>` e `sc.nextInt()` por `sc.next()` para ler nomes (problema motivador 2).

## Repositórios originais do curso

- https://github.com/acenelio/generics1-java
- https://github.com/acenelio/generics2-java
- https://github.com/acenelio/generics4-java
- https://github.com/acenelio/set1-java
- https://github.com/acenelio/set2-java
- https://github.com/acenelio/map1-java
