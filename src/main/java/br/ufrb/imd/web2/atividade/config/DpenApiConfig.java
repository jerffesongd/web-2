package br.ufrb.imd.web2.atividade.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Minha API com Documentação",
                version = "v1",
                contact = @Contact(name = "Jerffeson Gomes", email = "jerffeson.gomes@imd.ufrn.br"),
                description = "Minha API é de um projeto de sala de aula",
                summary = "Resumo de tudo"
        )
)
public class DpenApiConfig {
}

