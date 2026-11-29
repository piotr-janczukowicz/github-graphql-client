package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RequiredReviewerConfigurationInput(
        List<String> filePatterns, Integer minimumApprovals, String reviewerId) {
    public RequiredReviewerConfigurationInput {
        filePatterns = ListUtils.copyOf(filePatterns, "filePatterns");
        requireNonNull(minimumApprovals, "minimumApprovals");
        requireNonNull(reviewerId, "reviewerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("filePatterns", filePatterns)
                .value("minimumApprovals", minimumApprovals)
                .value("reviewerId", reviewerId)
                .build();
    }
}
