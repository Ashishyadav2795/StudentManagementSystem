package com.example.studentmanagementsystem.datasource.small.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.studentmanagementsystem.datasource.large",
        entityManagerFactoryRef = "largeEntityManagerFactory",
        transactionManagerRef = "largeTransactionManager"
)
public class largeDataSourceConfig {

    @Bean(name = "largeCorpDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.largecorp")
    public DataSource largeCorpDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "largeDataSource")
    @ConfigurationProperties("spring.datasource.largecorp.hikari")
    public DataSource smallDataSource(DataSourceProperties smallDsProps) {
        return smallDsProps.initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    // EntityManager for large DB (Address only)
    @Bean(name = "largeEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean largeEntityManger(
            @Qualifier("largeDataSource") DataSource ds) {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(ds);
        emf.setPackagesToScan("com.example.studentmanagementsystem.datasource.large"); // Address
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        emf.setJpaPropertyMap(props);
        emf.setPersistenceUnitName("largePU");
        return emf;
    }

    @Bean(name = "largeTransactionManager")
    public PlatformTransactionManager largeTransactionManager(
            @Qualifier("largeEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(Objects.requireNonNull(emf.getObject()));
    }
}
