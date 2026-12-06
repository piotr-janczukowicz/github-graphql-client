package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCheckRunOutput(
        @Nullable List<GitHubCheckAnnotationData> annotations,
        @Nullable List<GitHubCheckRunOutputImage> images,
        String summary,
        @Nullable String text,
        String title) {
    public GitHubCheckRunOutput {
        annotations = ListUtils.copy(annotations);
        images = ListUtils.copy(images);
        requireNonNull(summary, "summary");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("annotations", annotations, GitHubCheckAnnotationData::toVariable)
                .values("images", images, GitHubCheckRunOutputImage::toVariable)
                .value("summary", summary)
                .value("text", text)
                .value("title", title)
                .build();
    }
}
