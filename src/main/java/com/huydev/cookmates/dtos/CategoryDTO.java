package com.huydev.cookmates.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
	
	@NotBlank(message = "Category name cannot be blank")
	@Size(max = 100, message = "Category name must be less than 100 characters")
	private String name;
}
