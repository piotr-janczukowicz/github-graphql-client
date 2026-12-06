package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteProjectPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubDeleteProjectPayloadSelectorImpl implements GitHubDeleteProjectPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteProjectPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(final Function<GitHubProjectOwnerSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitHubProjectOwnerSelectorImpl(child)));
    }
}
