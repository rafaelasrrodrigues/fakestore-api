package fakestore.fake_store.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Products implements Serializable {
    private static final long serialVersionUID = 202504091445L;
    private int id ;
    private String title;
    private float price;
    private String description;
    private String category;
    private String image;
}

