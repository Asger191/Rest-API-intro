package app.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeatherInfoDTO {
    @JsonProperty("LocationName")
    private String LocationName;
    @JsonProperty("CurrentData")
    private CurrentData currentData;



}
