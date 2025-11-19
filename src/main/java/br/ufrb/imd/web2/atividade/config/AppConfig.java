package br.ufrb.imd.web2.atividade.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
// pega tudo que iniciai com app
@ConfigurationProperties(prefix = "app")
public class AppConfig {

    public String name;
    public String version;
    public String emailSuporte;
    public String novoName;
    public String sec;

    // Gettes e Settes Obrigatórios

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getEmailSuporte() {
        return emailSuporte;
    }

    public void setEmailSuporte(String emailSuporte) {
        this.emailSuporte = emailSuporte;
    }

    public String getNovoName() {
        return novoName;
    }

    public void setNovoName(String novoName) {
        this.novoName = novoName;
    }

    public void setSec(String sec) {
        this.sec = sec;
    }

    public String getSec() {
        return sec;
    }
}
