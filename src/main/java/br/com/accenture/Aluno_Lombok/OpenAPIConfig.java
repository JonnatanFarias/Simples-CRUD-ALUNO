package br.com.accenture.Aluno_Lombok;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

//Customizando algumas informações do inicializar do Swagger
@Configuration
public class OpenAPIConfig {
	 	@Bean
	    public OpenAPI customOpenAPI() {
	        return new OpenAPI()
	            .info(new Info()
	                .title("API de Gestão de Alunos")
	                .version("1.0.0")
	                .description("Documentação da API.")
	                .license(new License().name("Apache 2.0").url("http://springdoc.org"))
	                .contact(new Contact()
	                        .name("Jonnatan Farias")
	                        .email("jonnatan.farias@maisunifacisa.com.br")
	                        .url("https://github.com/jonnatanfarias"))
	                );
	        
	    }
}
