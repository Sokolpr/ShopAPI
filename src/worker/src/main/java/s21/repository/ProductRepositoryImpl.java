package s21.repository;


import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {
    private final NamedParameterJdbcTemplate template;

    @Override
    public List<UUID> getAllIdOfProduct() {
        String sql = "Select id from product";

        return template.query(sql, (rs, rowNum) ->
                UUID.fromString(rs.getString("id"))
        );
    }

    @Override
    public int getPriceForProductById(UUID id) {
        String sql = "Select price from product where id=:id";
        MapSqlParameterSource source = new MapSqlParameterSource("id",id);
        var price =template.queryForObject(sql,source,int.class);
        return price==null?0:price;
    }

    @Override
    public int getCountForProductById(UUID id) {
        String sql = "Select available_stock from product where id=:id";
        MapSqlParameterSource source = new MapSqlParameterSource("id",id);
        var stock =template.queryForObject(sql,source,int.class);
        return stock==null?0:stock;
    }
}
