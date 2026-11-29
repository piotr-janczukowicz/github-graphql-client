package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckRunFilter(
        @Nullable Integer appId,
        @Nullable String checkName,
        @Nullable CheckRunType checkType,
        @Nullable List<CheckConclusionState> conclusions,
        @Nullable CheckStatusState status,
        @Nullable List<CheckStatusState> statuses) {
    public CheckRunFilter {
        conclusions = ListUtils.copy(conclusions);
        statuses = ListUtils.copy(statuses);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("appId", appId)
                .value("checkName", checkName)
                .value("checkType", checkType, CheckRunType::value)
                .values("conclusions", conclusions, CheckConclusionState::value)
                .value("status", status, CheckStatusState::value)
                .values("statuses", statuses, CheckStatusState::value)
                .build();
    }
}
