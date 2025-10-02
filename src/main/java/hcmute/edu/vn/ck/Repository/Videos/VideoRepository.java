package hcmute.edu.vn.ck.Repository.Videos;

import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import hcmute.edu.vn.ck.Entity.Videos.Video;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface VideoRepository extends MongoRepository<Video, String> {
    List<Video> findByProductDetail(ProductDetail productDetail);
}
