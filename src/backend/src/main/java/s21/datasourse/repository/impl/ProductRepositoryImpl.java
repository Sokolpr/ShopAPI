package s21.datasourse.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.ProductMapper;
import s21.datasourse.repository.ProductRepository;
import s21.datasourse.repository.rowmapper.ProductRowMapper;
import s21.datasourse.repository.rowmapper.SupplierRowMapper;
import s21.domain.model.Product;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {
    private final NamedParameterJdbcTemplate template;
    private final ProductMapper productMapper;
    private final ProductRowMapper rowMapper;

    @Override
    public UUID save(Product product) {
        var productEntity= productMapper.productToEntity(product);
        String sql = "INSERT into product (id,name,category_id,price,available_stock,last_update_date,supplier_id,image_id) " +
                "values(:id,:name,:categoryId,:price,:availableStock,:lastUpdateDate,:supplierId,:imageId) returning id;";
        SqlParameterSource source = new MapSqlParameterSource("id",productEntity.getId())
                .addValue("name",productEntity.getName())
                .addValue("categoryId",productEntity.getCategoryId())
                .addValue("price", productEntity.getPrice())
                .addValue("availableStock",productEntity.getAvailableStock())
                .addValue("lastUpdateDate",productEntity.getLastUpdateDate())
                .addValue("supplierId",productEntity.getSupplierId())
                .addValue("imageId",productEntity.getImageId());

        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public Product get(UUID id) {
        String sql = "Select * from product where id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        var productEntity = template.queryForObject(sql,source,rowMapper);
        return productMapper.entityToProduct(productEntity);
    }


    @Override
    public void delete(UUID id) {
        String sql = "delete from product where id = :id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        template.update(sql,source);
    }

    @Override
    public Integer decreaseCount(UUID id, Integer count) {
        String sql = "update product set available_stock= available_stock - :count, last_update_date = :date where id=:id returning available_stock;";
        SqlParameterSource source = new MapSqlParameterSource("id",id)
                .addValue("count", count)
                .addValue("date", LocalDate.now());
        return template.queryForObject(sql,source,Integer.class);
    }

    @Override
    public List<Product> getAll() {
        String sql = "select * from product;";
        var list = template.query(sql,rowMapper);
        return list.stream()
                .map(productMapper::entityToProduct)
                .toList();
    }

    @Override
    public Integer updatePrice(UUID id, Integer price) {
        String sql = "update product set price = :count, last_update_date = :date where id=:id returning price;";
        SqlParameterSource source = new MapSqlParameterSource("id",id)
                .addValue("count", price)
                .addValue("date", LocalDate.now());
        return template.queryForObject(sql,source,Integer.class);
    }

    @Override
    public Integer appendStock(UUID id, Integer count) {
        String sql = "update product set available_stock= available_stock + :count, last_update_date = :date where id=:id returning available_stock;";
        SqlParameterSource source = new MapSqlParameterSource("id",id)
                .addValue("count", count)
                .addValue("date", LocalDate.now());
        return template.queryForObject(sql,source,Integer.class);
    }
}
