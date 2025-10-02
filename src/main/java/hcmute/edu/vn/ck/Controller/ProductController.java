// Updated ProductController.java (add video-related endpoints)
package hcmute.edu.vn.ck.Controller;

import hcmute.edu.vn.ck.Entity.PRODUCT.Category;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import hcmute.edu.vn.ck.Entity.Videos.Video;
import hcmute.edu.vn.ck.Service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Validated
public class ProductController {
    private final ProductService productService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> createProduct(
            @Valid @RequestPart("product") Product product,
            @RequestParam @NotBlank(message = "Category ID is required") String categoryId,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        return new ResponseEntity<>(productService.createProduct(product, categoryId, imageFile), HttpStatus.CREATED);
    }

    @PostMapping("/{productId}/details")
    public ResponseEntity<ProductDetail> createProductDetail(
            @PathVariable @NotBlank(message = "Product ID is required") String productId,
            @Valid @RequestBody ProductDetail detail) {
        return new ResponseEntity<>(productService.createProductDetail(productId, detail), HttpStatus.CREATED);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>> getProductsByCategory(
            @PathVariable @NotBlank(message = "Category ID is required") String categoryId) {
        return ResponseEntity.ok(productService.getProductsByCategory(categoryId));
    }

    @GetMapping("/available")
    public ResponseEntity<List<Product>> getAvailableProducts() {
        return ResponseEntity.ok(productService.getAvailableProducts());
    }

    @PutMapping(value = "/{productId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> updateProduct(
            @PathVariable @NotBlank(message = "Product ID is required") String productId,
            @Valid @RequestPart("product") Product product,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        return ResponseEntity.ok(productService.updateProduct(productId, product, imageFile));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable @NotBlank(message = "Product ID is required") String productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable @NotBlank(message = "Product ID is required") String productId) throws IOException {
        byte[] image = productService.getProductImage(productId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(image);
    }

    // Video-related endpoints
    @PostMapping(value = "/details/{productDetailId}/videos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Video> createVideo(
            @PathVariable @NotBlank(message = "Product Detail ID is required") String productDetailId,
            @RequestPart("videoFile") MultipartFile videoFile,
            @RequestParam(required = false) String description) throws IOException {
        return new ResponseEntity<>(productService.createVideo(productDetailId, videoFile, description), HttpStatus.CREATED);
    }

    @GetMapping("/details/{productDetailId}/videos")
    public ResponseEntity<List<Video>> getVideosByProductDetail(
            @PathVariable @NotBlank(message = "Product Detail ID is required") String productDetailId) {
        return ResponseEntity.ok(productService.getVideosByProductDetail(productDetailId));
    }

    @PutMapping(value = "/videos/{videoId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Video> updateVideo(
            @PathVariable @NotBlank(message = "Video ID is required") String videoId,
            @RequestPart(value = "videoFile", required = false) MultipartFile videoFile,
            @RequestParam(required = false) String description) throws IOException {
        return ResponseEntity.ok(productService.updateVideo(videoId, videoFile, description));
    }

    @DeleteMapping("/videos/{videoId}")
    public ResponseEntity<Void> deleteVideo(@PathVariable @NotBlank(message = "Video ID is required") String videoId) {
        productService.deleteVideo(videoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/videos/{videoId}/file")
    public ResponseEntity<byte[]> getVideoFile(@PathVariable @NotBlank(message = "Video ID is required") String videoId) throws IOException {
        byte[] video = productService.getVideoFile(videoId);
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf("video/mp4"))
                .body(video);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(productService.getAllCategories());
    }
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@Valid @RequestBody Category category) {
        return new ResponseEntity<>(productService.createCategory(category), HttpStatus.CREATED);
    }

    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable @NotBlank(message = "Category ID is required") String categoryId,
            @Valid @RequestBody Category category) {
        return ResponseEntity.ok(productService.updateCategory(categoryId, category));
    }

    @DeleteMapping("/categories/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable @NotBlank(message = "Category ID is required") String categoryId) {
        productService.deleteCategory(categoryId);
        return ResponseEntity.noContent().build();
    }


}