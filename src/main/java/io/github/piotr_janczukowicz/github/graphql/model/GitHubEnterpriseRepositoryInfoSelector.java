package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubEnterpriseRepositoryInfoSelector {

    String id();

    boolean isPrivate();

    String name();

    String nameWithOwner();
}
