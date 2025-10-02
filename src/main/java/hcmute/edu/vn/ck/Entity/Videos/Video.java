package hcmute.edu.vn.ck.Entity.Videos;

import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "videos")
public class Video {
    @Id
    private String videoId;

    @DBRef
    private ProductDetail productDetail;

    private ObjectId videoFileId; // Assuming similar to imageFileId in Product for file storage (e.g., GridFS)

    // Additional fields if needed, e.g., description or duration
    private String description;
}