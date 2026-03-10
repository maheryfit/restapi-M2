package mg.votretp.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    @Positive
    private double price;
}
