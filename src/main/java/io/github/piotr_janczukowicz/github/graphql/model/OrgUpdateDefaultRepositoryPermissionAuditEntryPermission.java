package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrgUpdateDefaultRepositoryPermissionAuditEntryPermission {
    ADMIN("ADMIN"),
    NONE("NONE"),
    READ("READ"),
    WRITE("WRITE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<OrgUpdateDefaultRepositoryPermissionAuditEntryPermission> VALUE_INDEX =
            EnumUtils.index(
                    OrgUpdateDefaultRepositoryPermissionAuditEntryPermission.class,
                    OrgUpdateDefaultRepositoryPermissionAuditEntryPermission::value);

    private final String value;

    OrgUpdateDefaultRepositoryPermissionAuditEntryPermission(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static OrgUpdateDefaultRepositoryPermissionAuditEntryPermission of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
