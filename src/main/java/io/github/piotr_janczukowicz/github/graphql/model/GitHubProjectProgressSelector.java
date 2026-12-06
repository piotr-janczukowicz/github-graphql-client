package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubProjectProgressSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int doneCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    double donePercentage();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean enabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int inProgressCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    double inProgressPercentage();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int todoCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    double todoPercentage();
}
