package in.kartikey.foodiesapi.io;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class FoodResponse {
        private String id;
        private String name;
        private String description;
        private String imageUrl;
        private double price;
        private String category;
    }

