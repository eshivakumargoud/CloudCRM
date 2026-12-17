package com.cloudcrm;
import jakarta.validation.constraints.*;
public record ContactInput(@NotBlank @Size(max=120) String name,@NotBlank @Email @Size(max=200) String email,@NotBlank @Size(max=120) String company,@NotNull @Pattern(regexp="LEAD|QUALIFIED|CUSTOMER|LOST") String stage){}
