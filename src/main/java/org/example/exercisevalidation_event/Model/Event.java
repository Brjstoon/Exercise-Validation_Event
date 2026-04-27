package org.example.exercisevalidation_event.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotEmpty(message = "ID must not be empty!")
    @Size(min = 3, message = "ID should be Greater than 2")
    private String ID;

    @NotEmpty(message = "Description must not be empty!")
    @Size(min = 16, message = "Description should be Greater than 15")
    private String description;

    @NotNull
    @Min(value = 26, message = "Capacity should be Greater than 25")
    private int capacity;


    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

}
