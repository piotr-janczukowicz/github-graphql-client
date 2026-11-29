package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record OrganizationEnterpriseOwnersFilter(
        @Nullable OrgEnterpriseOwnerOrder orderBy,
        @Nullable RoleInOrganization organizationRole,
        @Nullable String query) {}
