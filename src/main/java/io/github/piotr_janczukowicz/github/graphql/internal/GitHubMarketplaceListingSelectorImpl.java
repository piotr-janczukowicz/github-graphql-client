package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingLogoUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingLogoUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMarketplaceListingSelectorImpl implements GitHubMarketplaceListingSelector {

    private final Cursor cursor;

    GitHubMarketplaceListingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R app(final Function<GitHubAppSelector, R> selection) {
        return cursor.object("app", child -> selection.apply(new GitHubAppSelectorImpl(child)));
    }

    @Override
    public @Nullable String companyUrl() {
        return cursor.scalar("companyUrl", LeafType.STRING);
    }

    @Override
    public String configurationResourcePath() {
        return cursor.requiredScalar("configurationResourcePath", LeafType.STRING);
    }

    @Override
    public String configurationUrl() {
        return cursor.requiredScalar("configurationUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String documentationUrl() {
        return cursor.scalar("documentationUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String extendedDescription() {
        return cursor.scalar("extendedDescription", LeafType.STRING);
    }

    @Override
    public String extendedDescriptionHTML() {
        return cursor.requiredScalar("extendedDescriptionHTML", LeafType.STRING);
    }

    @Override
    public String fullDescription() {
        return cursor.requiredScalar("fullDescription", LeafType.STRING);
    }

    @Override
    public String fullDescriptionHTML() {
        return cursor.requiredScalar("fullDescriptionHTML", LeafType.STRING);
    }

    @Override
    public boolean hasPublishedFreeTrialPlans() {
        return cursor.requiredScalar("hasPublishedFreeTrialPlans", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasTermsOfService() {
        return cursor.requiredScalar("hasTermsOfService", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasVerifiedOwner() {
        return cursor.requiredScalar("hasVerifiedOwner", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String howItWorks() {
        return cursor.scalar("howItWorks", LeafType.STRING);
    }

    @Override
    public String howItWorksHTML() {
        return cursor.requiredScalar("howItWorksHTML", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String installationUrl() {
        return cursor.scalar("installationUrl", LeafType.STRING);
    }

    @Override
    public boolean installedForViewer() {
        return cursor.requiredScalar("installedForViewer", LeafType.BOOLEAN);
    }

    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Override
    public boolean isDraft() {
        return cursor.requiredScalar("isDraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPaid() {
        return cursor.requiredScalar("isPaid", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPublic() {
        return cursor.requiredScalar("isPublic", LeafType.BOOLEAN);
    }

    @Override
    public boolean isRejected() {
        return cursor.requiredScalar("isRejected", LeafType.BOOLEAN);
    }

    @Override
    public boolean isUnverified() {
        return cursor.requiredScalar("isUnverified", LeafType.BOOLEAN);
    }

    @Override
    public boolean isUnverifiedPending() {
        return cursor.requiredScalar("isUnverifiedPending", LeafType.BOOLEAN);
    }

    @Override
    public boolean isVerificationPendingFromDraft() {
        return cursor.requiredScalar("isVerificationPendingFromDraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean isVerificationPendingFromUnverified() {
        return cursor.requiredScalar("isVerificationPendingFromUnverified", LeafType.BOOLEAN);
    }

    @Override
    public boolean isVerified() {
        return cursor.requiredScalar("isVerified", LeafType.BOOLEAN);
    }

    @Override
    public String logoBackgroundColor() {
        return cursor.requiredScalar("logoBackgroundColor", LeafType.STRING);
    }

    @Override
    public @Nullable String logoUrl(final GitHubMarketplaceListingLogoUrlFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("logoUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public @Nullable String logoUrl() {
        return logoUrl(GitHubMarketplaceListingLogoUrlFilterBuilder.builder().build());
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String normalizedShortDescription() {
        return cursor.requiredScalar("normalizedShortDescription", LeafType.STRING);
    }

    @Override
    public @Nullable String pricingUrl() {
        return cursor.scalar("pricingUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R primaryCategory(
            final Function<GitHubMarketplaceCategorySelector, R> selection) {
        return cursor.requiredObject(
                "primaryCategory", child -> selection.apply(new GitHubMarketplaceCategorySelectorImpl(child)));
    }

    @Override
    public String privacyPolicyUrl() {
        return cursor.requiredScalar("privacyPolicyUrl", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public List<String> screenshotUrls() {
        return cursor.requiredScalarList("screenshotUrls", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secondaryCategory(
            final Function<GitHubMarketplaceCategorySelector, R> selection) {
        return cursor.object(
                "secondaryCategory", child -> selection.apply(new GitHubMarketplaceCategorySelectorImpl(child)));
    }

    @Override
    public String shortDescription() {
        return cursor.requiredScalar("shortDescription", LeafType.STRING);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public @Nullable String statusUrl() {
        return cursor.scalar("statusUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String supportEmail() {
        return cursor.scalar("supportEmail", LeafType.STRING);
    }

    @Override
    public String supportUrl() {
        return cursor.requiredScalar("supportUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String termsOfServiceUrl() {
        return cursor.scalar("termsOfServiceUrl", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanAddPlans() {
        return cursor.requiredScalar("viewerCanAddPlans", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanApprove() {
        return cursor.requiredScalar("viewerCanApprove", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanDelist() {
        return cursor.requiredScalar("viewerCanDelist", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanEdit() {
        return cursor.requiredScalar("viewerCanEdit", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanEditCategories() {
        return cursor.requiredScalar("viewerCanEditCategories", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanEditPlans() {
        return cursor.requiredScalar("viewerCanEditPlans", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanRedraft() {
        return cursor.requiredScalar("viewerCanRedraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReject() {
        return cursor.requiredScalar("viewerCanReject", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanRequestApproval() {
        return cursor.requiredScalar("viewerCanRequestApproval", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerHasPurchased() {
        return cursor.requiredScalar("viewerHasPurchased", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerHasPurchasedForAllOrganizations() {
        return cursor.requiredScalar("viewerHasPurchasedForAllOrganizations", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsListingAdmin() {
        return cursor.requiredScalar("viewerIsListingAdmin", LeafType.BOOLEAN);
    }
}
