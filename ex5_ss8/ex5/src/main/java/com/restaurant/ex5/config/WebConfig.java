package com.restaurant.ex5.config;

import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;
import org.thymeleaf.spring6.*;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration @EnableWebMvc @ComponentScan(basePackages = "com.restaurant.ex5")
public class WebConfig implements WebMvcConfigurer {
    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver r = new SpringResourceTemplateResolver();
        r.setPrefix("/WEB-INF/views/"); r.setSuffix(".html"); r.setCharacterEncoding("UTF-8");
        return r;
    }
    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine e = new SpringTemplateEngine();
        e.setTemplateResolver(templateResolver()); return e;
    }
    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver v = new ThymeleafViewResolver();
        v.setTemplateEngine(templateEngine()); v.setCharacterEncoding("UTF-8");
        return v;
    }
}