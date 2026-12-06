package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTagSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTagSelectorImpl implements GitHubTagSelector {

    private final Cursor cursor;

    GitHubTagSelectorImpl(final Cursor cursor) {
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tagger(final Function<GitHubGitActorSelector, R> selection) {
        return cursor.object("tagger", child -> selection.apply(new GitHubGitActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R target(final Function<GitHubGitObjectSelector, R> selection) {
        return cursor.requiredObject("target", child -> selection.apply(new GitHubGitObjectSelectorImpl(child)));
    }
}
