Feature: Validar performance

  Scenario Outline: Validar apdex
    Given que tenho um resultado de teste de performance
    When caso a ser validado for <caso>
    Then valor de apdex deve ser = <resultado>

    Examples:
    |caso|resultado|
    |excelente|1   |
    |bom|90        |
