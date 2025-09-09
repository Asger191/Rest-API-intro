package app.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CurrentData {
    //@JsonProperty("temperature")
    private double temperature;
    //@JsonProperty("skyText")
    private String skyText;
    //@JsonProperty("humidity")
    private String humidity;
    //@JsonProperty("windText")
    private String windText;
}