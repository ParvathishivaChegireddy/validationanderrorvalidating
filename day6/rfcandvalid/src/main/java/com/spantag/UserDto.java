package com.spantag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;


public class UserDto {
	@NotBlank(message = "Name is required")
    public String name;

    @Email(message = "Invalid email")
    public String email;

}
