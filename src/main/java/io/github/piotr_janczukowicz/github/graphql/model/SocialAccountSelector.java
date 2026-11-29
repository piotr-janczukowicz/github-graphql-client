package io.github.piotr_janczukowicz.github.graphql.model;

public interface SocialAccountSelector {

    String displayName();

    SocialAccountProvider provider();

    String url();
}
