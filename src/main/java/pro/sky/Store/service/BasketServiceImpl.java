package pro.sky.Store.service;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SessionScope
@Service
public class BasketServiceImpl implements BasketService {
    List<Integer> producdIds;

    public BasketServiceImpl() {
        producdIds = new ArrayList<>();
    }

    @Override
    public List<Integer> addProductsById(List<Integer> ids) {
        ids.forEach(elem -> producdIds.add(elem));
        return ids;
    }

    @Override
    public List<Integer> getBasket() {
        return Collections.unmodifiableList(producdIds);
    }
}
