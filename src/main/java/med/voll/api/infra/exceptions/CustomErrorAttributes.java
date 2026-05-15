package med.voll.api.infra.exceptions;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.DefaultErrorAttributes;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.WebRequest;

import java.util.Map;

@Component
public class CustomErrorAttributes extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(WebRequest webRequest, ErrorAttributeOptions options) {
        // Obtenemos los atributos originales
        Map<String, Object> errorAttributes = super.getErrorAttributes(webRequest, options);

        // Eliminamos el trace manualmente por código
        errorAttributes.remove("trace");

        return errorAttributes;
    }
}