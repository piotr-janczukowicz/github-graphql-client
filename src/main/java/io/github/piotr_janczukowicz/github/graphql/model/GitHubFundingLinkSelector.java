package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubFundingLinkSelector {

    GitHubFundingPlatform platform();

    String url();
}
