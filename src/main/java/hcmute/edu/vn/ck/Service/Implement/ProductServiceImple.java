// Updated ProductServiceImple.java (add video-related methods)
package hcmute.edu.vn.ck.Service.Implement;

import com.mongodb.client.gridfs.GridFSBucket;
import com.mongodb.client.gridfs.model.GridFSUploadOptions;
import hcmute.edu.vn.ck.Entity.PRODUCT.Category;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import hcmute.edu.vn.ck.Entity.Videos.Video;
import hcmute.edu.vn.ck.Repository.PRODUCT.CategoryRepository;
import hcmute.edu.vn.ck.Repository.PRODUCT.ProductDetailRepository;
import hcmute.edu.vn.ck.Repository.PRODUCT.ProductRepository;
import hcmute.edu.vn.ck.Repository.Videos.VideoRepository;
import hcmute.edu.vn.ck.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductServiceImple implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductDetailRepository productDetailRepository;
    private final VideoRepository videoRepository;
    private final GridFSBucket gridFSBucket;

    private static final List<String> ALLOWED_IMAGE_TYPES = Arrays.asList("image/jpeg", "image/png", "image/gif");
    private static final List<String> ALLOWED_VIDEO_TYPES = Arrays.asList("video/mp4", "video/avi", "video/mov");

    @Override
    public Product createProduct(Product product, String categoryId, MultipartFile imageFile) throws IOException {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (imageFile != null && !imageFile.isEmpty()) {
            if (!ALLOWED_IMAGE_TYPES.contains(imageFile.getContentType())) {
                throw new RuntimeException("Invalid image format. Only JPEG, PNG, and GIF are allowed.");
            }

            // Upload file vào GridFS
            GridFSUploadOptions options = new GridFSUploadOptions()
                    .metadata(new Document("contentType", imageFile.getContentType()));
            ObjectId fileId = gridFSBucket.uploadFromStream(
                    Objects.requireNonNull(imageFile.getOriginalFilename()),
                    imageFile.getInputStream(),
                    options);
            product.setImageFileId(fileId);
        }

        product.setCategory(category);
        return productRepository.save(product);
    }

    @Override
    public ProductDetail createProductDetail(String productId, ProductDetail detail) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        detail.setProduct(product);
        return productDetailRepository.save(detail);
    }

    @Override
    public Product updateProduct(String productId, Product updatedProduct, MultipartFile imageFile) throws IOException {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setAvailable(updatedProduct.isAvailable());

        if (imageFile != null && !imageFile.isEmpty()) {
            if (!ALLOWED_IMAGE_TYPES.contains(imageFile.getContentType())) {
                throw new RuntimeException("Invalid image format. Only JPEG, PNG, and GIF are allowed.");
            }

            // Xóa file cũ nếu tồn tại
            if (existingProduct.getImageFileId() != null) {
                gridFSBucket.delete(existingProduct.getImageFileId());
            }

            // Upload file mới
            GridFSUploadOptions options = new GridFSUploadOptions()
                    .metadata(new Document("contentType", imageFile.getContentType()));
            ObjectId fileId = gridFSBucket.uploadFromStream(
                    Objects.requireNonNull(imageFile.getOriginalFilename()),
                    imageFile.getInputStream(),
                    options);
            existingProduct.setImageFileId(fileId);
        }

        return productRepository.save(existingProduct);
    }

    @Override
    public List<Product> getProductsByCategory(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> getAvailableProducts() {
        return productRepository.findByIsAvailable(true);
    }

    @Override
    public void deleteProduct(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getImageFileId() != null) {
            gridFSBucket.delete(product.getImageFileId());
        }
        productRepository.deleteById(productId);
    }

    // Lấy hình ảnh từ GridFS
    @Override
    public byte[] getProductImage(String productId) throws IOException {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getImageFileId() == null) {
            throw new RuntimeException("No image found for product");
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        gridFSBucket.downloadToStream(product.getImageFileId(), outputStream);
        return outputStream.toByteArray();
    }

    // Video-related methods
    @Override
    public Video createVideo(String productDetailId, MultipartFile videoFile, String description) throws IOException {
        ProductDetail productDetail = productDetailRepository.findById(productDetailId)
                .orElseThrow(() -> new RuntimeException("Product detail not found"));

        if (videoFile != null && !videoFile.isEmpty()) {
            if (!ALLOWED_VIDEO_TYPES.contains(videoFile.getContentType())) {
                throw new RuntimeException("Invalid video format. Only MP4, AVI, and MOV are allowed.");
            }

            // Upload file vào GridFS
            GridFSUploadOptions options = new GridFSUploadOptions()
                    .metadata(new Document("contentType", videoFile.getContentType()));
            ObjectId fileId = gridFSBucket.uploadFromStream(
                    Objects.requireNonNull(videoFile.getOriginalFilename()),
                    videoFile.getInputStream(),
                    options);

            Video video = Video.builder()
                    .productDetail(productDetail)
                    .videoFileId(fileId)
                    .description(description)
                    .build();

            Video savedVideo = videoRepository.save(video);

            // Add to product detail's videos list
            List<Video> videos = productDetail.getVideos();
            if (videos == null) {
                videos = new ArrayList<>();
            }
            videos.add(savedVideo);
            productDetail.setVideos(videos);
            productDetailRepository.save(productDetail);

            return savedVideo;
        } else {
            throw new RuntimeException("Video file is required");
        }
    }

    @Override
    public List<Video> getVideosByProductDetail(String productDetailId) {
        ProductDetail productDetail = productDetailRepository.findById(productDetailId)
                .orElseThrow(() -> new RuntimeException("Product detail not found"));
        return videoRepository.findByProductDetail(productDetail);
    }

    @Override
    public Video updateVideo(String videoId, MultipartFile videoFile, String description) throws IOException {
        Video existingVideo = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        if (description != null) {
            existingVideo.setDescription(description);
        }

        if (videoFile != null && !videoFile.isEmpty()) {
            if (!ALLOWED_VIDEO_TYPES.contains(videoFile.getContentType())) {
                throw new RuntimeException("Invalid video format. Only MP4, AVI, and MOV are allowed.");
            }

            // Xóa file cũ nếu tồn tại
            if (existingVideo.getVideoFileId() != null) {
                gridFSBucket.delete(existingVideo.getVideoFileId());
            }

            // Upload file mới
            GridFSUploadOptions options = new GridFSUploadOptions()
                    .metadata(new Document("contentType", videoFile.getContentType()));
            ObjectId fileId = gridFSBucket.uploadFromStream(
                    Objects.requireNonNull(videoFile.getOriginalFilename()),
                    videoFile.getInputStream(),
                    options);
            existingVideo.setVideoFileId(fileId);
        }

        return videoRepository.save(existingVideo);
    }

    @Override
    public void deleteVideo(String videoId) {
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        if (video.getVideoFileId() != null) {
            gridFSBucket.delete(video.getVideoFileId());
        }

        // Remove from product detail's videos list
        ProductDetail productDetail = video.getProductDetail();
        if (productDetail != null) {
            List<Video> videos = productDetail.getVideos();
            if (videos != null) {
                videos.remove(video);
                productDetailRepository.save(productDetail);
            }
        }

        videoRepository.deleteById(videoId);
    }

    @Override
    public byte[] getVideoFile(String videoId) throws IOException {
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        if (video.getVideoFileId() == null) {
            throw new RuntimeException("No video file found");
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        gridFSBucket.downloadToStream(video.getVideoFileId(), outputStream);
        return outputStream.toByteArray();
    }
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    @Override
    public Category createCategory(Category category) {
        // Kiểm tra xem tên danh mục đã tồn tại chưa
        categoryRepository.findByName(category.getName())
                .ifPresent(c -> {
                    throw new RuntimeException("Category name already exists");
                });
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(String categoryId, Category category) {
        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        // Kiểm tra tên danh mục mới không trùng
        categoryRepository.findByName(category.getName())
                .filter(c -> !c.getId().equals(categoryId))
                .ifPresent(c -> {
                    throw new RuntimeException("Category name already exists");
                });
        existingCategory.setName(category.getName());
        // Cập nhật các trường khác nếu có
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        // Kiểm tra xem danh mục có sản phẩm nào không
        List<Product> products = productRepository.findByCategory(category);
        if (!products.isEmpty()) {
            throw new RuntimeException("Cannot delete category with associated products");
        }
        categoryRepository.deleteById(categoryId);
    }
}