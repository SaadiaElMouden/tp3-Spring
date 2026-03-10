package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.Map;

@Configuration
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {

    @Value("${dao.target}")
    private String targetDao;

    @Bean("selectedDao")
    public IDao selectedDao(Map<String, IDao> daos) {
        IDao selected = daos.get(targetDao);

        if (selected == null) {
            throw new IllegalArgumentException("DAO introuvable pour dao.target = " + targetDao);
        }

        return selected;
    }
}