package com.example.studentmanagementsystem.datasource.large.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableLoadTimeWeaving;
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
        basePackages = "com.example.studentmanagementsystem.datasource.small",
        entityManagerFactoryRef = "smallEntityManagerFactory",
        transactionManagerRef = "smallTransactionManager"
)
public class smallDataSourceConfig {

    @Bean(name = "smallCorpDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.smallcorp")
    public DataSource smallCorpDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "smallDataSource")
    @Primary
    @ConfigurationProperties("spring.datasource.smallcorp.hikari")
    public DataSource smallDataSource(DataSourceProperties smallDsProps) {
        return smallDsProps.initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }


    @Bean(name = "smallEntityManagerFactory")
    @Primary
    public LocalContainerEntityManagerFactoryBean smallEntityManager(
            @Qualifier("smallDataSource") DataSource ds) {
        LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(ds);
        emf.setPackagesToScan("com.example.studentmanagementsystem.datasource.small"); // Student, Department, etc.
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        emf.setJpaPropertyMap(props);
        emf.setPersistenceUnitName("smallPU");
        return emf;
    }

    @Bean(name = "smallTransactionManager")
    @Primary
    public PlatformTransactionManager smallTransactionManager(
            @Qualifier LocalContainerEntityManagerFactoryBean emf) {
        return new JpaTransactionManager(Objects.requireNonNull(emf.getObject()));
    }
}
