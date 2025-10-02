package hcmute.edu.vn.ck.Entity.PRODUCT;

import hcmute.edu.vn.ck.Entity.Videos.Video;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "ProductDetail")
public class ProductDetail {
    @Id
    private String detailId;
    @DBRef
    private Product product;
    private String description;
    private double price;
    @Field("sizes")
    private List<SizeOption> sizes; // Embedded document

    @DBRef // Add this for one-to-many reference to videos
    private List<Video> videos;

    // Inner class for SizeOption
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SizeOption {
        private String size; // e.g., "M", "L"
        private double price;
    }
}
