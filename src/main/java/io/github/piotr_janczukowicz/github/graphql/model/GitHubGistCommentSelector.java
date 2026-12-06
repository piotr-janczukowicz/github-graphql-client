package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGistCommentSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    String body();

    String bodyHTML();

    String bodyText();

    Instant createdAt();

    boolean createdViaEmail();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R gist(Function<GitHubGistSelector, R> selection);

    String id();

    boolean includesCreatedEdit();

    boolean isMinimized();

    @Nullable Instant lastEditedAt();

    @Nullable String minimizedReason();

    @Nullable Instant publishedAt();

    Instant updatedAt();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanDelete();

    boolean viewerCanMinimize();

    boolean viewerCanUnminimize();

    boolean viewerCanUpdate();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();
}
