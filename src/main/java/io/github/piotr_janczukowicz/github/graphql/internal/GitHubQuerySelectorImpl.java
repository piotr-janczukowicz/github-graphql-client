package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeOfConductSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLicenseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMetadataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNodeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryEnterpriseFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryEnterpriseFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceCategoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceListingsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryMarketplaceListingsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRateLimitFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRateLimitFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQueryRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityAdvisoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityAdvisoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityVulnerabilitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySecurityVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySponsorablesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySponsorablesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRateLimitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSearchResultItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSearchType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUniformResourceLocatableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubQuerySelectorImpl implements GitHubQuerySelector {

    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String PARAM_KEY = "key";
    private static final String PARAM_SLUG = "slug";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_INVITATION_TOKEN = "invitationToken";
    private static final String PARAM_ENTERPRISE_SLUG = "enterpriseSlug";
    private static final String PARAM_USER_LOGIN = "userLogin";
    private static final String PARAM_ID = "id";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_LOGIN = "login";
    private static final String PARAM_NAME = "name";
    private static final String ORDER_BY = "orderBy";

    private final Cursor cursor;

    GitHubQuerySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeOfConduct(
            final String key, final Function<GitHubCodeOfConductSelector, R> selection) {
        requireNonNull(key, PARAM_KEY);
        return cursor.object(
                "codeOfConduct",
                child -> selection.apply(new GitHubCodeOfConductSelectorImpl(child)),
                Argument.of(PARAM_KEY, TYPE_STRING_NON_NULL, key));
    }

    @Override
    public <R extends @Nullable Object> List<R> codesOfConduct(
            final Function<GitHubCodeOfConductSelector, R> selection) {
        return cursor.list("codesOfConduct", child -> selection.apply(new GitHubCodeOfConductSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(
            final String slug,
            final GitHubQueryEnterpriseFilter filter,
            final Function<GitHubEnterpriseSelector, R> selection) {
        requireNonNull(slug, PARAM_SLUG);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "enterprise",
                child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)),
                Argument.of(PARAM_INVITATION_TOKEN, TYPE_STRING, filter.invitationToken()),
                Argument.of(PARAM_SLUG, TYPE_STRING_NON_NULL, slug));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(
            final String slug, final Function<GitHubEnterpriseSelector, R> selection) {
        return enterprise(slug, GitHubQueryEnterpriseFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterpriseAdministratorInvitation(
            final String enterpriseSlug,
            final GitHubEnterpriseAdministratorRole role,
            final String userLogin,
            final Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection) {
        requireNonNull(enterpriseSlug, PARAM_ENTERPRISE_SLUG);
        requireNonNull(role, "role");
        requireNonNull(userLogin, PARAM_USER_LOGIN);
        return cursor.object(
                "enterpriseAdministratorInvitation",
                child -> selection.apply(new GitHubEnterpriseAdministratorInvitationSelectorImpl(child)),
                Argument.of(PARAM_ENTERPRISE_SLUG, TYPE_STRING_NON_NULL, enterpriseSlug),
                Argument.of("role", "EnterpriseAdministratorRole!", role, GitHubEnterpriseAdministratorRole::value),
                Argument.of(PARAM_USER_LOGIN, TYPE_STRING_NON_NULL, userLogin));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterpriseAdministratorInvitationByToken(
            final String invitationToken,
            final Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection) {
        requireNonNull(invitationToken, PARAM_INVITATION_TOKEN);
        return cursor.object(
                "enterpriseAdministratorInvitationByToken",
                child -> selection.apply(new GitHubEnterpriseAdministratorInvitationSelectorImpl(child)),
                Argument.of(PARAM_INVITATION_TOKEN, TYPE_STRING_NON_NULL, invitationToken));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterpriseMemberInvitation(
            final String enterpriseSlug,
            final String userLogin,
            final Function<GitHubEnterpriseMemberInvitationSelector, R> selection) {
        requireNonNull(enterpriseSlug, PARAM_ENTERPRISE_SLUG);
        requireNonNull(userLogin, PARAM_USER_LOGIN);
        return cursor.object(
                "enterpriseMemberInvitation",
                child -> selection.apply(new GitHubEnterpriseMemberInvitationSelectorImpl(child)),
                Argument.of(PARAM_ENTERPRISE_SLUG, TYPE_STRING_NON_NULL, enterpriseSlug),
                Argument.of(PARAM_USER_LOGIN, TYPE_STRING_NON_NULL, userLogin));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterpriseMemberInvitationByToken(
            final String invitationToken, final Function<GitHubEnterpriseMemberInvitationSelector, R> selection) {
        requireNonNull(invitationToken, PARAM_INVITATION_TOKEN);
        return cursor.object(
                "enterpriseMemberInvitationByToken",
                child -> selection.apply(new GitHubEnterpriseMemberInvitationSelectorImpl(child)),
                Argument.of(PARAM_INVITATION_TOKEN, TYPE_STRING_NON_NULL, invitationToken));
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R license(
            final String key, final Function<GitHubLicenseSelector, R> selection) {
        requireNonNull(key, PARAM_KEY);
        return cursor.object(
                "license",
                child -> selection.apply(new GitHubLicenseSelectorImpl(child)),
                Argument.of(PARAM_KEY, TYPE_STRING_NON_NULL, key));
    }

    @Override
    public <R extends @Nullable Object> List<R> licenses(final Function<GitHubLicenseSelector, R> selection) {
        return cursor.requiredList("licenses", child -> selection.apply(new GitHubLicenseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> marketplaceCategories(
            final GitHubQueryMarketplaceCategoriesFilter filter,
            final Function<GitHubMarketplaceCategorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "marketplaceCategories",
                child -> selection.apply(new GitHubMarketplaceCategorySelectorImpl(child)),
                Argument.of("excludeEmpty", TYPE_BOOLEAN, filter.excludeEmpty()),
                Argument.of("excludeSubcategories", TYPE_BOOLEAN, filter.excludeSubcategories()),
                Argument.of("includeCategories", "[String!]", filter.includeCategories()));
    }

    @Override
    public <R extends @Nullable Object> List<R> marketplaceCategories(
            final Function<GitHubMarketplaceCategorySelector, R> selection) {
        return marketplaceCategories(
                GitHubQueryMarketplaceCategoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R marketplaceCategory(
            final String slug,
            final GitHubQueryMarketplaceCategoryFilter filter,
            final Function<GitHubMarketplaceCategorySelector, R> selection) {
        requireNonNull(slug, PARAM_SLUG);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "marketplaceCategory",
                child -> selection.apply(new GitHubMarketplaceCategorySelectorImpl(child)),
                Argument.of(PARAM_SLUG, TYPE_STRING_NON_NULL, slug),
                Argument.of("useTopicAliases", TYPE_BOOLEAN, filter.useTopicAliases()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R marketplaceCategory(
            final String slug, final Function<GitHubMarketplaceCategorySelector, R> selection) {
        return marketplaceCategory(
                slug, GitHubQueryMarketplaceCategoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R marketplaceListing(
            final String slug, final Function<GitHubMarketplaceListingSelector, R> selection) {
        requireNonNull(slug, PARAM_SLUG);
        return cursor.object(
                "marketplaceListing",
                child -> selection.apply(new GitHubMarketplaceListingSelectorImpl(child)),
                Argument.of(PARAM_SLUG, TYPE_STRING_NON_NULL, slug));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> marketplaceListings(
            final Paging paging,
            final GitHubQueryMarketplaceListingsFilter filter,
            final Function<GitHubMarketplaceListingSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "marketplaceListings",
                child -> selection.apply(new GitHubMarketplaceListingSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("adminId", "ID", filter.adminId()),
                Argument.of("allStates", TYPE_BOOLEAN, filter.allStates()),
                Argument.of("categorySlug", TYPE_STRING, filter.categorySlug()),
                Argument.of("organizationId", "ID", filter.organizationId()),
                Argument.of("primaryCategoryOnly", TYPE_BOOLEAN, filter.primaryCategoryOnly()),
                Argument.of("slugs", "[String]", filter.slugs()),
                Argument.of("useTopicAliases", TYPE_BOOLEAN, filter.useTopicAliases()),
                Argument.of("viewerCanAdmin", TYPE_BOOLEAN, filter.viewerCanAdmin()),
                Argument.of("withFreeTrialsOnly", TYPE_BOOLEAN, filter.withFreeTrialsOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> marketplaceListings(
            final Paging paging, final Function<GitHubMarketplaceListingSelector, R> selection) {
        return marketplaceListings(
                paging, GitHubQueryMarketplaceListingsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R meta(final Function<GitHubMetadataSelector, R> selection) {
        return cursor.requiredObject("meta", child -> selection.apply(new GitHubMetadataSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(
            final String id, final Function<GitHubNodeSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "node", child -> selection.apply(new GitHubNodeSelectorImpl(child)), Argument.of(PARAM_ID, "ID!", id));
    }

    @Override
    public <R extends @Nullable Object> List<R> nodes(
            final List<String> ids, final Function<GitHubNodeSelector, R> selection) {
        requireNonNull(ids, "ids");
        return cursor.requiredList(
                "nodes",
                child -> selection.apply(new GitHubNodeSelectorImpl(child)),
                Argument.of("ids", "[ID!]!", ids));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final String login, final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.object(
                "organization",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rateLimit(
            final GitHubQueryRateLimitFilter filter, final Function<GitHubRateLimitSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "rateLimit",
                child -> selection.apply(new GitHubRateLimitSelectorImpl(child)),
                Argument.of("dryRun", TYPE_BOOLEAN, filter.dryRun()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rateLimit(final Function<GitHubRateLimitSelector, R> selection) {
        return rateLimit(GitHubQueryRateLimitFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R relay(final Function<GitHubQuerySelector, R> selection) {
        return cursor.requiredObject("relay", child -> selection.apply(new GitHubQuerySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name,
            final String owner,
            final GitHubQueryRepositoryFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        requireNonNull(owner, "owner");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "repository",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of("followRenames", TYPE_BOOLEAN, filter.followRenames()),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name),
                Argument.of("owner", TYPE_STRING_NON_NULL, owner));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name, final String owner, final Function<GitHubRepositorySelector, R> selection) {
        return repository(
                name, owner, GitHubQueryRepositoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryOwner(
            final String login, final Function<GitHubRepositoryOwnerSelector, R> selection) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.object(
                "repositoryOwner",
                child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)),
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R resource(
            final String url, final Function<GitHubUniformResourceLocatableSelector, R> selection) {
        requireNonNull(url, "url");
        return cursor.object(
                "resource",
                child -> selection.apply(new GitHubUniformResourceLocatableSelectorImpl(child)),
                Argument.of("url", "URI!", url));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> search(
            final String query,
            final GitHubSearchType type,
            final Paging paging,
            final Function<GitHubSearchResultItemSelector, R> selection) {
        requireNonNull(query, "query");
        requireNonNull(type, "type");
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "search",
                child -> selection.apply(new GitHubSearchResultItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("query", TYPE_STRING_NON_NULL, query),
                Argument.of("type", "SearchType!", type, GitHubSearchType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityAdvisories(
            final Paging paging,
            final GitHubQuerySecurityAdvisoriesFilter filter,
            final Function<GitHubSecurityAdvisorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "securityAdvisories",
                child -> selection.apply(new GitHubSecurityAdvisorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "classifications",
                        "[SecurityAdvisoryClassification!]",
                        filter.classifications(),
                        GitHubSecurityAdvisoryClassification::value),
                Argument.of("epssPercentage", "Float", filter.epssPercentage()),
                Argument.of("epssPercentile", "Float", filter.epssPercentile()),
                Argument.of(
                        "identifier",
                        "SecurityAdvisoryIdentifierFilter",
                        filter.identifier(),
                        GitHubSecurityAdvisoryIdentifierFilter::toVariable),
                Argument.of("isWithdrawn", TYPE_BOOLEAN, filter.isWithdrawn()),
                Argument.of(
                        ORDER_BY, "SecurityAdvisoryOrder", filter.orderBy(), GitHubSecurityAdvisoryOrder::toVariable),
                Argument.of("publishedSince", "DateTime", filter.publishedSince()),
                Argument.of(
                        "severities",
                        "[SecurityAdvisorySeverity!]",
                        filter.severities(),
                        GitHubSecurityAdvisorySeverity::value),
                Argument.of("updatedSince", "DateTime", filter.updatedSince()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityAdvisories(
            final Paging paging, final Function<GitHubSecurityAdvisorySelector, R> selection) {
        return securityAdvisories(
                paging, GitHubQuerySecurityAdvisoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityAdvisory(
            final String ghsaId, final Function<GitHubSecurityAdvisorySelector, R> selection) {
        requireNonNull(ghsaId, "ghsaId");
        return cursor.object(
                "securityAdvisory",
                child -> selection.apply(new GitHubSecurityAdvisorySelectorImpl(child)),
                Argument.of("ghsaId", TYPE_STRING_NON_NULL, ghsaId));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityVulnerabilities(
            final Paging paging,
            final GitHubQuerySecurityVulnerabilitiesFilter filter,
            final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "securityVulnerabilities",
                child -> selection.apply(new GitHubSecurityVulnerabilitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "classifications",
                        "[SecurityAdvisoryClassification!]",
                        filter.classifications(),
                        GitHubSecurityAdvisoryClassification::value),
                Argument.of(
                        "ecosystem",
                        "SecurityAdvisoryEcosystem",
                        filter.ecosystem(),
                        GitHubSecurityAdvisoryEcosystem::value),
                Argument.of(
                        ORDER_BY,
                        "SecurityVulnerabilityOrder",
                        filter.orderBy(),
                        GitHubSecurityVulnerabilityOrder::toVariable),
                Argument.of("package", TYPE_STRING, filter.packageValue()),
                Argument.of(
                        "severities",
                        "[SecurityAdvisorySeverity!]",
                        filter.severities(),
                        GitHubSecurityAdvisorySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> securityVulnerabilities(
            final Paging paging, final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        return securityVulnerabilities(
                paging,
                GitHubQuerySecurityVulnerabilitiesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorables(
            final Paging paging,
            final GitHubQuerySponsorablesFilter filter,
            final Function<GitHubSponsorableItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorables",
                child -> selection.apply(new GitHubSponsorableItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "dependencyEcosystem",
                        "SecurityAdvisoryEcosystem",
                        filter.dependencyEcosystem(),
                        GitHubSecurityAdvisoryEcosystem::value),
                Argument.of(
                        "ecosystem",
                        "DependencyGraphEcosystem",
                        filter.ecosystem(),
                        GitHubDependencyGraphEcosystem::value),
                Argument.of("onlyDependencies", TYPE_BOOLEAN, filter.onlyDependencies()),
                Argument.of(ORDER_BY, "SponsorableOrder", filter.orderBy(), GitHubSponsorableOrder::toVariable),
                Argument.of("orgLoginForDependencies", TYPE_STRING, filter.orgLoginForDependencies()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorables(
            final Paging paging, final Function<GitHubSponsorableItemSelector, R> selection) {
        return sponsorables(
                paging, GitHubQuerySponsorablesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R topic(
            final String name, final Function<GitHubTopicSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "topic",
                child -> selection.apply(new GitHubTopicSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(
            final String login, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.object(
                "user",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public <R extends @Nullable Object> R viewer(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("viewer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
