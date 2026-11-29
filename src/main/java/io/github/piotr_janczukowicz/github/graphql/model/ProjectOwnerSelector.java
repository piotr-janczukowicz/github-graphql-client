package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectOwnerSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R project(int number, Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> projects(Paging paging, ProjectOwnerProjectsFilter arguments, Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> projects(Paging paging, Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String projectsResourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String projectsUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean viewerCanCreateProjects();

    <S, R> @Nullable R on(Class<S> type, Function<S, R> selection);
}
