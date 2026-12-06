package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubMigrationSourceSelector {

    String id();

    String name();

    GitHubMigrationSourceType type();

    String url();
}
