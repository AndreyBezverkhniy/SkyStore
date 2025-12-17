package pro.sky.Store.service;

import java.util.List;

public interface BasketService {
    List<Integer> addProductsById(List<Integer> ids);

    List<Integer> getBasket();
}
