package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImpl
        implements GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(final Function<GitHubIpAllowListOwnerSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitHubIpAllowListOwnerSelectorImpl(child)));
    }
}
