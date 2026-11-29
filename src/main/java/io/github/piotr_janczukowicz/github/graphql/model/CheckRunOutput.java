package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckRunOutput(
        @Nullable List<CheckAnnotationData> annotations,
        @Nullable List<CheckRunOutputImage> images,
        String summary,
        @Nullable String text,
        String title) {
    public CheckRunOutput {
        annotations = ListUtils.copy(annotations);
        images = ListUtils.copy(images);
        requireNonNull(summary, "summary");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("annotations", annotations, CheckAnnotationData::toVariable)
                .values("images", images, CheckRunOutputImage::toVariable)
                .value("summary", summary)
                .value("text", text)
                .value("title", title)
                .build();
    }
}
