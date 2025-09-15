package fakestore.fake_store.service;

import fakestore.fake_store.models.Products;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsService implements Serializable {
    private static final long serialVersionUID = 202504091649L;
    private RestTemplate restTemplate = new RestTemplate();
    private String url_base = "https://fakestoreapi.com";

    public List<Products> getAllProducts() {
        Products[] produtos = restTemplate.getForObject(url_base + "/products", Products[].class);
        return Arrays.asList(produtos);
    }

    public Products findProductById(int id) {
        return restTemplate.getForObject(url_base + "/products/" + id, Products.class);
    }

    public List<Products> findProductsByCategory(String categoriaDesejada) {
        List<Products> produtos = getAllProducts();
        List<Products> produtosFiltrados = new ArrayList<>();
        int i = 0;
        while (i < produtos.size()) {
            Products p = produtos.get(i);
            if (p.getCategory().equalsIgnoreCase(categoriaDesejada)) {
                produtosFiltrados.add(p);
            }
            i++;
        }
        return produtosFiltrados;
    }

    public List<String> getAllCategories() {
        List<Products> produtos = getAllProducts();
        List<String > categories = new ArrayList<>();
        for (Products products : produtos) {
            String categoria = products.getCategory();
            if (!categories.contains(categoria)) {
                categories.add(categoria);
            }
        }
        return categories;
    }

    public Products createProduct (Products product){
        return restTemplate.postForObject(url_base + "/products", product, Products.class);
    }

    public Products updateProduct (Products product, int id){
        var response = restTemplate.exchange(url_base + "/products/" + id, HttpMethod.PUT, new HttpEntity<>(product), Products.class);
        return response.getBody();
    }
    public void deleteProduct (int id) {
        restTemplate.delete(url_base + "/products/" + id);
    }
}
