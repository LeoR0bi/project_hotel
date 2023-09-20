package hu.progmasters.hotel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomCreateCommand {

    @NotNull(message = "Room name must not be empty")
    @Size(min = 1, max = 200, message = "Room name must be between 1 and 200 characters")
    @Schema(description = "Number of the room", example = "2023-10-18")
    private String name;

    @NotNull(message = "Number of beds must be between 1 and 50")
    @Min(value = 1, message = "Number of beds must be between 1 and 50")
    @Max(value = 50, message = "Number of beds must be between 1 and 50")
    @Schema(description = "Number of beds in the room", example = "3")
    private Integer numberOfBeds;

    @NotNull(message = "Price must be between 1 and 1000000")
    @Min(value = 1, message = "Price must be between 1 and 1000000")
    @Max(value = 1000000, message = "Price must be between 1 and 1000000")
    @Schema(description = "The price of the room for one day", example = "2023-10-18")
    private Integer pricePerNight;

    @Schema(description = "description for the room", example = "Luxus lakosztály")
    private String description;


}
