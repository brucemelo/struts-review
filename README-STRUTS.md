# Como o Struts funciona (ciclo de vida)

Este resumo mostra o fluxo de uma requisicao no Struts, do request ate a resposta.

## 1) Entrada pelo filtro
- O container (Jakarta Servlet) envia a request para o filtro `StrutsPrepareAndExecuteFilter`.
- O Struts faz o parse do URL, encontra a action e prepara o contexto de execucao.

## 2) Criacao do ActionInvocation
- O Struts cria um `ActionInvocation`, que encapsula a action, o contexto e a pilha de interceptors.
- A pilha default inclui interceptors como `params`, que popula os dados do request.

## 3) Interceptors (antes da action)
- Cada interceptor executa logica antes da action (ex: validacao, conversao, populacao de params).
- O interceptor `params` usa o ValueStack/OGNL para setar os valores nas propriedades da action.

## 4) Execucao da action
- A action roda (geralmente o metodo `execute`) e retorna um resultado logico, como `success`.

## 5) Interceptors (depois da action)
- Ao voltar da action, os interceptors podem executar logica pos-processamento.

## 6) Resolucao do Result
- O Struts mapeia o resultado para uma view (JSP, FreeMarker etc.).
- A view acessa os dados via ValueStack.

## 7) Resposta
- O container envia a resposta ao cliente com o HTML renderizado.

## Conceitos-chave
- **ActionContext/ValueStack:** armazena dados da request e permite que views leiam as propriedades.
- **OGNL:** usado para navegar e setar propriedades na pilha durante o binding de params.
- **Interceptors:** implementam logica transversal (validacao, seguranca, conversao, logging).

## Onde isso aparece no projeto
- `struts.xml`: mapeia `students` e `courses` para suas actions.
- `StudentAction` e `CourseAction`: retornam `success` e expoem listas no ValueStack.
- `students.jsp` e `courses.jsp`: consomem os dados via tags do Struts.
