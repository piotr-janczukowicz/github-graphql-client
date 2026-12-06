package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserNamespaceRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUserNamespaceRepositorySelectorImpl implements GitHubUserNamespaceRepositorySelector {

    private final Cursor cursor;

    GitHubUserNamespaceRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String nameWithOwner() {
        return cursor.requiredScalar("nameWithOwner", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubRepositoryOwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)));
    }
}
