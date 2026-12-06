package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTreeSelectorImpl implements GitHubTreeSelector {

    private final Cursor cursor;

    GitHubTreeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String abbreviatedOid() {
        return cursor.requiredScalar("abbreviatedOid", LeafType.STRING);
    }

    @Override
    public String commitResourcePath() {
        return cursor.requiredScalar("commitResourcePath", LeafType.STRING);
    }

    @Override
    public String commitUrl() {
        return cursor.requiredScalar("commitUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> entries(final Function<GitHubTreeEntrySelector, R> selection) {
        return cursor.list("entries", child -> selection.apply(new GitHubTreeEntrySelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
