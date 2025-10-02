package hcmute.edu.vn.ck.Service;

import hcmute.edu.vn.ck.Entity.PRODUCT.Category;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import hcmute.edu.vn.ck.Entity.Videos.Video;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {
    Product createProduct(Product product, String categoryId, MultipartFile imageFile) throws IOException;

    ProductDetail createProductDetail(String productId, ProductDetail detail);

    Product updateProduct(String productId, Product updatedProduct, MultipartFile imageFile) throws IOException;

    List<Product> getProductsByCategory(String categoryId);

    List<Product> getAvailableProducts();

    void deleteProduct(String productId);

    // Lấy hình ảnh từ GridFS
    byte[] getProductImage(String productId) throws IOException;

    // Video-related methods
    Video createVideo(String productDetailId, MultipartFile videoFile, String description) throws IOException;

    List<Video> getVideosByProductDetail(String productDetailId);

    Video updateVideo(String videoId, MultipartFile videoFile, String description) throws IOException;

    void deleteVideo(String videoId);

    byte[] getVideoFile(String videoId) throws IOException;
    List<Product> getAllProducts();
    List<Category> getAllCategories();

    Category createCategory(Category category);
    Category updateCategory(String categoryId, Category category);
    void deleteCategory(String categoryId);
}
