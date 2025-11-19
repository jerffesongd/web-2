package br.ufrb.imd.web2.atividade.config;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class EnvConfig {

    Environment env;

    public EnvConfig(Environment env) {
        this.env = env;
    }

    public String getResumoConfiguracoes() {

        String appName = env.getProperty("IntelliJ IDEA"); // Variável do SO
        String appPath = env.getProperty("server.servlet.context-path"); // Variável do application.propeties

        return appName + " - " + appPath;
    }
}


