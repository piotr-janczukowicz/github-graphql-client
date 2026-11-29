package io.github.piotr_janczukowicz.github.graphql.model;

public interface EnterpriseRepositoryInfoSelector {

    String id();

    boolean isPrivate();

    String name();

    String nameWithOwner();
}
