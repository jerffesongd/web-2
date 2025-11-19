package br.ufrb.imd.web2.atividade.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DataBase {

    @Value("${spring.datasource.url}")
    private String springDatasourceUrll;

    @Value("${spring.datasource.driverClassName}")
    private String springDatasourceDriverClassName;
    @Value("${spring.datasource.username}")
    private String springDatasourceUsername;
    @Value("${spring.datasource.password}")
    private String springDatasourcePassword;

    @Bean
    public DataSource getDataSource() {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(springDatasourceUrll);
        config.setDriverClassName(springDatasourceDriverClassName);
        config.setUsername(springDatasourceUsername);
        config.setPassword(springDatasourcePassword);

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(1);
        config.setPoolName("jdbc-h2");

        return new HikariDataSource(config);

    }

}
