package app.dtos;

import app.enums.ExerciseType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ActivityDTO {

    private LocalDate exerciseDate;
    private ExerciseType exerciseType;
    private LocalTime timeOfDay;
    private int duration;
    private double distance;
    private String comment;

    private WeatherInfoDTO weatherInfoDTO;
    private CityInfoDTO cityInfoDTO;
}
