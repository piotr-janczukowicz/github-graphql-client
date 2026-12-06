package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLanguageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubmoduleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTreeEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTreeEntrySelectorImpl implements GitHubTreeEntrySelector {

    private final Cursor cursor;

    GitHubTreeEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String extension() {
        return cursor.scalar("extension", LeafType.STRING);
    }

    @Override
    public boolean isGenerated() {
        return cursor.requiredScalar("isGenerated", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R language(final Function<GitHubLanguageSelector, R> selection) {
        return cursor.object("language", child -> selection.apply(new GitHubLanguageSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer lineCount() {
        return cursor.scalar("lineCount", LeafType.INT);
    }

    @Override
    public int mode() {
        return cursor.requiredScalar("mode", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String nameRaw() {
        return cursor.requiredScalar("nameRaw", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R object(final Function<GitHubGitObjectSelector, R> selection) {
        return cursor.object("object", child -> selection.apply(new GitHubGitObjectSelectorImpl(child)));
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String pathRaw() {
        return cursor.scalar("pathRaw", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public int size() {
        return cursor.requiredScalar("size", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R submodule(final Function<GitHubSubmoduleSelector, R> selection) {
        return cursor.object("submodule", child -> selection.apply(new GitHubSubmoduleSelectorImpl(child)));
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
