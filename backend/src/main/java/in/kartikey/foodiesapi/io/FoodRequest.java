package in.kartikey.foodiesapi.io;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FoodRequest {
    private String name;
    private String description;
    private double price;
    private String category;
}


