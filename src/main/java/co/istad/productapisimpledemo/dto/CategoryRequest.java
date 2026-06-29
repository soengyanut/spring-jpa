package co.istad.productapisimpledemo.dto;


import jakarta.validation.constraints.Size;
import lombok.Builder;
import org.springframework.web.servlet.view.script.ScriptTemplateConfig;

@Builder
public record CategoryRequest(
        @Size(min = 1, max = 100)
        String name,
        @Size(min = 1, max = 255)
        String description,
        String icon,
        Integer parentCategoryId

) {
}
