Feature: Pesquisa de artigos no Blog do Agi

  Scenario Outline: Pesquisa por termos válidos
    Given que o usuário acessa o Blog do Agi
    When ele pesquisa por "<termo>"
    Then a página deve exibir pelo menos 1 artigo relacionado a "<termo>"

    Examples:
      | termo       |
      | investir    |
      | empreender  |
      | finanças    |

  Scenario Outline: Pesquisa por termos inválidos ou vazios
    Given que o usuário acessa o Blog do Agi
    When ele pesquisa por "<termo>"
    Then a página não deve exibir artigos

    Examples:
      | termo    |
      | abcdefg  |
      | ""       |