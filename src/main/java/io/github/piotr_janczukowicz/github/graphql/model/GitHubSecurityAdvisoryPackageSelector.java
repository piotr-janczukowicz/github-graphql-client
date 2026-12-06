package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubSecurityAdvisoryPackageSelector {

    GitHubSecurityAdvisoryEcosystem ecosystem();

    String name();
}
