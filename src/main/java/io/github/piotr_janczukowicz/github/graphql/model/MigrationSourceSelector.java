package io.github.piotr_janczukowicz.github.graphql.model;

public interface MigrationSourceSelector {

    String id();

    String name();

    MigrationSourceType type();

    String url();
}
