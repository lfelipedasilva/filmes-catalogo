package br.com.filmeshd.filmes_api.configurations;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class WebConfiguration implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        System.out.println("ENTROU NA PAGINA PELA WEB CONFIGURATION!");
        registry.addViewController("/login").setViewName("login");
        registry.addViewController("/acesso-negado").setViewName("acessoNegado");
        registry.addViewController("/erro").setViewName("erro");
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
    }
}
