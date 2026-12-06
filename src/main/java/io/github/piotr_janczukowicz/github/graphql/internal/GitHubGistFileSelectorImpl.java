package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFileTextFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFileTextFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubGistFileSelectorImpl implements GitHubGistFileSelector {

    private final Cursor cursor;

    GitHubGistFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String encodedName() {
        return cursor.scalar("encodedName", LeafType.STRING);
    }

    @Override
    public @Nullable String encoding() {
        return cursor.scalar("encoding", LeafType.STRING);
    }

    @Override
    public @Nullable String extension() {
        return cursor.scalar("extension", LeafType.STRING);
    }

    @Override
    public boolean isImage() {
        return cursor.requiredScalar("isImage", LeafType.BOOLEAN);
    }

    @Override
    public boolean isTruncated() {
        return cursor.requiredScalar("isTruncated", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R language(final Function<GitHubLanguageSelector, R> selection) {
        return cursor.object("language", child -> selection.apply(new GitHubLanguageSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer size() {
        return cursor.scalar("size", LeafType.INT);
    }

    @Override
    public @Nullable String text(final GitHubGistFileTextFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("text", LeafType.STRING, Argument.of("truncate", "Int", filter.truncate()));
    }

    @Override
    public @Nullable String text() {
        return text(GitHubGistFileTextFilterBuilder.builder().build());
    }
}
