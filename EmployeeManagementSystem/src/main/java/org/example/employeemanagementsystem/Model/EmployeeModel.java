package org.example.employeemanagementsystem.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class EmployeeModel {


    @NotEmpty(message = "The ID number cant be Empty")
    @Size(min=3, message = "The ID must be more than 2 char")
    private String id;

    @NotEmpty(message = "Name cant be Empty")
    @Size(min =5, message = "Name must be more than 4 char")
    @Pattern(regexp ="^[a-zA-Z ]+$", message = "Name must contain only characters" )
    private String name;

    @Email(message = "Enter valid email (Ex; abc@gmail.com)")
    @NotEmpty(message = "The email cant be empty")
    private  String email;

    @Size(max=10, message = "Enter 10 digits")
    @Pattern(regexp= "^05\\d{8}$", message = "Phone must start with '05' and be 10 digits")
    private String phone;

    @NotNull(message = "Age cant be null")
    @Positive(message = "Age must be positive")
    @Min(26)
    private int age;

    @NotEmpty(message = "The position cant be empty")
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "Position must be 'supervisor' or 'coordinator' only")
    private String position;

    @AssertFalse(message = "On Leave should initially set to false")
    private  boolean onLeave;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "Hire date must be in the present or past")
    @NotNull(message = "Hire date cannot be null")
    private LocalDate hireDate;

    @NotNull(message = "Annual Leave cant be null")
    @PositiveOrZero(message = "Annual Leave must be positive numbers or 0")
    private int annualLeave;


}
