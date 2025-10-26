# Estruturas de Dados em Java

##  Trabalho de Composição da 2ª Nota – Estrutura de Dados  
**Curso:** Engenharia de Software  
**Instituição:** Centro Universitário Santo Agostinho  
**Aluno:** *Carlos Arthur Moraes Gonçalves*  
**Data de entrega:** 2/10/2025  

---

## 🎯 Objetivo
O objetivo deste trabalho é consolidar os conhecimentos sobre **estruturas de dados dinâmicas**, por meio da **implementação manual** de três tipos de **listas encadeadas** em Java:
1. Lista Encadeada Simples  
2. Lista Duplamente Encadeada  
3. Lista Encadeada Circular  
---

## 🗂️ Estrutura do Repositório
*Criei uma pasta para cada lista e depois coloquei todas dentro de uma só pasta. Na Lista Simples temos os arquivos Node.java, Main.java e LIstaSimples.java, Na circular temos Node.Java, MAin.java e ListaCircular.java, e na lista dupla temos ListaDupla.java, Main.java e Node.java*


---

## 🧠 Estruturas Implementadas

### 1️⃣ Lista Encadeada Simples
- Cada nó armazena um valor e uma referência para o **próximo** nó.
- Permite percorrer a lista apenas **em um sentido**.
- Operações:
  - Inserção no início e fim
  - Busca por valor
  - Remoção de elemento
  - Listagem completa dos nós

📸 *Exemplo de saída no console:*
--- LISTA ENCADEADA SIMPLES ---
Lista: 10 20 30
Elemento 20 removido.
Lista: 10 30


---

### 2️⃣ Lista Duplamente Encadeada
- Cada nó possui ponteiros para o **anterior** e o **próximo**.
- Permite percorrer a lista **em ambos os sentidos**.
- Operações:
  - Inserção no início e fim
  - Busca e remoção de elementos
  - Exibição da lista do início ao fim e vice-versa

📸 *Exemplo de saída:*
--- LISTA DUPLAMENTE ENCADEADA ---
Lista (início → fim): 5 10 15
Lista (fim → início): 15 10 5
Elemento 10 removido.


---

### 3️⃣ Lista Encadeada Circular
- O **último nó aponta de volta para o primeiro**, formando um ciclo.
- Não há um fim “nulo” — a lista é contínua.
- Operações:
  - Inserção no início e fim
  - Busca e remoção de elementos
  - Listagem circular

📸 *Exemplo de saída:*
--- LISTA ENCADEADA CIRCULAR ---
Lista Circular: 1 2 3 4
Elemento 2 removido.
Lista Circular: 1 3 4

## Comparativo entre as Estruturas
Estrutura	Sentido da Navegação	Ligações	Característica Principal
Simples	Apenas para frente	next	Estrutura básica e leve
Dupla	Para frente e para trás	next e previous	Permite navegação reversa
Circular	Contínua (sem fim)	next	O último nó liga ao primeiro

## Autor

Desenvolvido por Carlos Arthur, aluno de Engenharia de Software,
como parte da disciplina de Estrutura de Dados.

⭐ Observação

O projeto foi desenvolvido sem o uso de coleções prontas,
seguindo as boas práticas de POO e comentando cada trecho do código
para facilitar o entendimento do funcionamento interno das listas.

📽️Link do vídeo explicativo no YouTube: https://youtu.be/cHfRUwLskU4?si=IWB2z626FrbQB-ch
