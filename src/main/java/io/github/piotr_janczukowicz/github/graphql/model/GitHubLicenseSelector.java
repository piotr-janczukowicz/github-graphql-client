package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubLicenseSelector {

    String body();

    <R extends @Nullable Object> List<R> conditions(Function<GitHubLicenseRuleSelector, R> selection);

    @Nullable String description();

    boolean featured();

    boolean hidden();

    String id();

    @Nullable String implementation();

    String key();

    <R extends @Nullable Object> List<R> limitations(Function<GitHubLicenseRuleSelector, R> selection);

    String name();

    @Nullable String nickname();

    <R extends @Nullable Object> List<R> permissions(Function<GitHubLicenseRuleSelector, R> selection);

    boolean pseudoLicense();

    @Nullable String spdxId();

    @Nullable String url();
}
