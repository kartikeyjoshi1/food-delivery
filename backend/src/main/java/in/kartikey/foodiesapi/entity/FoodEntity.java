package in.kartikey.foodiesapi.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "foods")
public class FoodEntity {

        @Id
        private String id;
        private String name;
        private String description;
        private double price;
        private String category;
        private String imageUrl;
    }

