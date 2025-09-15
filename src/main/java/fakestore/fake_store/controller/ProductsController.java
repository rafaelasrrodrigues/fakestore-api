package fakestore.fake_store.controller;

import fakestore.fake_store.models.Products;
import fakestore.fake_store.service.ProductsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/products")
@RequiredArgsConstructor
public class ProductsController {
    @Autowired
    private ProductsService productsService;
    public ProductsController (ProductsService productsService){
        this.productsService = productsService;
    }
    @GetMapping
    public List<Products> getAllProducts(){
        return productsService.getAllProducts();
    }
    @GetMapping ("{id}")
    public Products finProductById( @PathVariable int id){
        return productsService.findProductById(id);
    }
    @GetMapping ("/category/{category}")
    public List<Products> findProductsByCategory( @PathVariable ("category") String categoriaDesejada){
        return productsService.findProductsByCategory(categoriaDesejada);
    }
    @GetMapping ("/category")
    public List<String> getAllCategories (){
        return productsService.getAllCategories();
    }
    @PostMapping
    public Products createProduct ( @RequestBody Products product){
        return productsService.createProduct(product);
    }
    @PutMapping ("{id}")
    public Products updateProducts( @RequestBody Products product, @PathVariable int id){
        return productsService.updateProduct(product, id);
    }
    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable int id) {
        productsService.deleteProduct(id);
    }
}
