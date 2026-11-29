package io.github.piotr_janczukowicz.github.graphql.model;

public interface SecurityAdvisoryPackageSelector {

    SecurityAdvisoryEcosystem ecosystem();

    String name();
}
