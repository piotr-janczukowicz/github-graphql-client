package io.github.piotr_janczukowicz.github.graphql.model;

public interface FundingLinkSelector {

    FundingPlatform platform();

    String url();
}
