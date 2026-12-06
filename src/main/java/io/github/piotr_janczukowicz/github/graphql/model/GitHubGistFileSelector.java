package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGistFileSelector {

    @Nullable String encodedName();

    @Nullable String encoding();

    @Nullable String extension();

    boolean isImage();

    boolean isTruncated();

    <R extends @Nullable Object> @Nullable R language(Function<GitHubLanguageSelector, R> selection);

    @Nullable String name();

    @Nullable Integer size();

    @Nullable String text(GitHubGistFileTextFilter filter);

    @Nullable String text();
}
