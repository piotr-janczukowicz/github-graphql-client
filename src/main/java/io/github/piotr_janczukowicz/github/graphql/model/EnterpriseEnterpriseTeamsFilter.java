package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record EnterpriseEnterpriseTeamsFilter(
        @Nullable EnterpriseTeamOrder orderBy,
        @Nullable String query,
        @Nullable List<String> userLogins) {
    public EnterpriseEnterpriseTeamsFilter {
        userLogins = ListUtils.copy(userLogins);
    }
}
