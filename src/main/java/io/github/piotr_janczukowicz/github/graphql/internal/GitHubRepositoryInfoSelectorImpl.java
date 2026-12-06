package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoShortDescriptionHTMLFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryInfoSelectorImpl implements GitHubRepositoryInfoSelector {

    private final Cursor cursor;

    GitHubRepositoryInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant archivedAt() {
        return cursor.scalar("archivedAt", LeafType.INSTANT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String descriptionHTML() {
        return cursor.requiredScalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public int forkCount() {
        return cursor.requiredScalar("forkCount", LeafType.INT);
    }

    @Override
    public boolean hasDiscussionsEnabled() {
        return cursor.requiredScalar("hasDiscussionsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIssuesEnabled() {
        return cursor.requiredScalar("hasIssuesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasProjectsEnabled() {
        return cursor.requiredScalar("hasProjectsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasPullRequestsEnabled() {
        return cursor.requiredScalar("hasPullRequestsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasSponsorshipsEnabled() {
        return cursor.requiredScalar("hasSponsorshipsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasWikiEnabled() {
        return cursor.requiredScalar("hasWikiEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String homepageUrl() {
        return cursor.scalar("homepageUrl", LeafType.STRING);
    }

    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Override
    public boolean isFork() {
        return cursor.requiredScalar("isFork", LeafType.BOOLEAN);
    }

    @Override
    public boolean isInOrganization() {
        return cursor.requiredScalar("isInOrganization", LeafType.BOOLEAN);
    }

    @Override
    public boolean isLocked() {
        return cursor.requiredScalar("isLocked", LeafType.BOOLEAN);
    }

    @Override
    public boolean isMirror() {
        return cursor.requiredScalar("isMirror", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPrivate() {
        return cursor.requiredScalar("isPrivate", LeafType.BOOLEAN);
    }

    @Override
    public boolean isTemplate() {
        return cursor.requiredScalar("isTemplate", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitHubIssueCreationPolicy issueCreationPolicy() {
        return cursor.scalar(
                "issueCreationPolicy", LeafType.ofEnum(GitHubIssueCreationPolicy::of, GitHubIssueCreationPolicy.ALL));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R licenseInfo(final Function<GitHubLicenseSelector, R> selection) {
        return cursor.object("licenseInfo", child -> selection.apply(new GitHubLicenseSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubRepositoryLockReason lockReason() {
        return cursor.scalar(
                "lockReason", LeafType.ofEnum(GitHubRepositoryLockReason::of, GitHubRepositoryLockReason.BILLING));
    }

    @Override
    public @Nullable String mirrorUrl() {
        return cursor.scalar("mirrorUrl", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String nameWithOwner() {
        return cursor.requiredScalar("nameWithOwner", LeafType.STRING);
    }

    @Override
    public String openGraphImageUrl() {
        return cursor.requiredScalar("openGraphImageUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubRepositoryOwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy() {
        return cursor.scalar(
                "pullRequestCreationPolicy",
                LeafType.ofEnum(GitHubPullRequestCreationPolicy::of, GitHubPullRequestCreationPolicy.ALL));
    }

    @Override
    public @Nullable Instant pushedAt() {
        return cursor.scalar("pushedAt", LeafType.INSTANT);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String shortDescriptionHTML(final GitHubRepositoryInfoShortDescriptionHTMLFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar(
                "shortDescriptionHTML", LeafType.STRING, Argument.of("limit", "Int", filter.limit()));
    }

    @Override
    public String shortDescriptionHTML() {
        return shortDescriptionHTML(
                GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder.builder().build());
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean usesCustomOpenGraphImage() {
        return cursor.requiredScalar("usesCustomOpenGraphImage", LeafType.BOOLEAN);
    }

    @Override
    public GitHubRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility", LeafType.ofEnum(GitHubRepositoryVisibility::of, GitHubRepositoryVisibility.INTERNAL));
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubRepositoryInfoSelector.class, type, selection);
    }
}
