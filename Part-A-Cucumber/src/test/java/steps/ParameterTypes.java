package steps;

import io.cucumber.java.ParameterType;
import java.math.BigDecimal;

public class ParameterTypes {

    @ParameterType("\\$[0-9]+(?:\\.[0-9]{1,2})?")
    public BigDecimal money(String value) {

        return new BigDecimal(value.substring(1));
    }
}