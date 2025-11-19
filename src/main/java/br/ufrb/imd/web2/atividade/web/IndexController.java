package br.ufrb.imd.web2.atividade.web;

import br.ufrb.imd.web2.atividade.config.AppConfig;
import br.ufrb.imd.web2.atividade.config.EnvConfig;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@Controller
@RequestMapping("/web")
@Tag(name = "Index")
public class IndexController {


    private static final Logger logger =
            LoggerFactory.getLogger(IndexController.class);

    @GetMapping("")
    String salvar(Model model) throws Exception {

        logger.trace("Mensagem de Trace");
        logger.debug("Mensagem de Degub");
        logger.info("Mensagem de info");
        logger.warn("Mensagem de Warn");
        logger.error("Mensagem de Error");

        return "index";

    }





}

