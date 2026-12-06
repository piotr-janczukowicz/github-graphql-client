package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTreeEntrySelector {

    @Nullable String extension();

    boolean isGenerated();

    <R extends @Nullable Object> @Nullable R language(Function<GitHubLanguageSelector, R> selection);

    @Nullable Integer lineCount();

    int mode();

    String name();

    String nameRaw();

    <R extends @Nullable Object> @Nullable R object(Function<GitHubGitObjectSelector, R> selection);

    String oid();

    @Nullable String path();

    @Nullable String pathRaw();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    int size();

    <R extends @Nullable Object> @Nullable R submodule(Function<GitHubSubmoduleSelector, R> selection);

    String type();
}
