package app.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CityInfoDTO {
    private String id;
    @JsonProperty("primærtnavn")
    private String primaryName;
    @JsonProperty("visueltcenter")
    private List<Double> visueltCenter;
    @JsonProperty("inbyggerantal")
    private String population;
   @JsonProperty("kommuner")
    public Municipality[] municipality;
}
