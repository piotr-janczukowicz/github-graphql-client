package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record FileChanges(
        @Nullable List<FileAddition> additions, @Nullable List<FileDeletion> deletions) {
    public FileChanges {
        additions = ListUtils.copy(additions);
        deletions = ListUtils.copy(deletions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("additions", additions, FileAddition::toVariable)
                .values("deletions", deletions, FileDeletion::toVariable)
                .build();
    }
}
