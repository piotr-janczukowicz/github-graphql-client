package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryInfoSelector {

    @Nullable Instant archivedAt();

    Instant createdAt();

    @Nullable String description();

    String descriptionHTML();

    int forkCount();

    boolean hasDiscussionsEnabled();

    boolean hasIssuesEnabled();

    boolean hasProjectsEnabled();

    boolean hasPullRequestsEnabled();

    boolean hasSponsorshipsEnabled();

    boolean hasWikiEnabled();

    @Nullable String homepageUrl();

    boolean isArchived();

    boolean isFork();

    boolean isInOrganization();

    boolean isLocked();

    boolean isMirror();

    boolean isPrivate();

    boolean isTemplate();

    @Nullable GitHubIssueCreationPolicy issueCreationPolicy();

    <R extends @Nullable Object> @Nullable R licenseInfo(Function<GitHubLicenseSelector, R> selection);

    @Nullable GitHubRepositoryLockReason lockReason();

    @Nullable String mirrorUrl();

    String name();

    String nameWithOwner();

    String openGraphImageUrl();

    <R extends @Nullable Object> R owner(Function<GitHubRepositoryOwnerSelector, R> selection);

    @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy();

    @Nullable Instant pushedAt();

    String resourcePath();

    String shortDescriptionHTML(GitHubRepositoryInfoShortDescriptionHTMLFilter filter);

    String shortDescriptionHTML();

    Instant updatedAt();

    String url();

    boolean usesCustomOpenGraphImage();

    GitHubRepositoryVisibility visibility();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
