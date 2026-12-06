package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubSocialAccountSelector {

    String displayName();

    GitHubSocialAccountProvider provider();

    String url();
}
