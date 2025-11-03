package org.example;

import io.cucumber.java.en.*;

import static org.assertj.core.api.Assertions.assertThat;

public class StepDefinitions {

    @Given("que tenho um resultado de teste de performance")
    public int que_tenho_um_resultado_de_teste_de_performance() {

       return 1;
    }


    @When("caso a ser validado for {String}")
    public String caso_a_ser_validado_for_excelente(String caso) {

       return "excelente";
    }
    @Then("valor de apdex deve ser = {int}")
    public int valor_de_apdex_deve_ser(Integer resultado) {

        return 1;
    }


}
