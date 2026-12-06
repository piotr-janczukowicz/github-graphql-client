package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubExternalIdentitySamlAttributesSelector {

    <R extends @Nullable Object> List<R> attributes(Function<GitHubExternalIdentityAttributeSelector, R> selection);

    <R extends @Nullable Object> List<R> emails(Function<GitHubUserEmailMetadataSelector, R> selection);

    @Nullable String familyName();

    @Nullable String givenName();

    List<String> groups();

    @Nullable String nameId();

    @Nullable String username();
}
