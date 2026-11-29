package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckRunOutputImage(String alt, @Nullable String caption, String imageUrl) {
    public CheckRunOutputImage {
        requireNonNull(alt, "alt");
        requireNonNull(imageUrl, "imageUrl");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("alt", alt)
                .value("caption", caption)
                .value("imageUrl", imageUrl)
                .build();
    }
}
