Exercício: Java Stream API ☕
Projeto prático para consolidar conhecimentos sobre a Stream API do Java, simulando o processamento de dados em um cenário de e-commerce.

🎯 Objetivo
Filtrar uma lista de pedidos com múltiplos critérios e realizar um cálculo financeiro, priorizando a legibilidade do código e a eficiência de memória.

🛠️ Conceitos Aplicados
Pipeline de Operações: Encadeamento de filtros e transformações.

Lazy Evaluation: Processamento executado apenas sob demanda (operação terminal).

Short-circuiting: Uso de .limit(2) para encerrar a iteração assim que os requisitos são atingidos.

Primitive Streams: Uso de mapToDouble para alta performance em cálculos.

🚀 Como funciona
O código filtra pedidos Pendentes da categoria Eletrônicos, limita o processamento aos 2 primeiros encontrados e retorna a soma total dos valores.
