package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubGitSignatureState {
    BAD_CERT("BAD_CERT"),
    BAD_EMAIL("BAD_EMAIL"),
    EXPIRED_KEY("EXPIRED_KEY"),
    GPGVERIFY_ERROR("GPGVERIFY_ERROR"),
    GPGVERIFY_UNAVAILABLE("GPGVERIFY_UNAVAILABLE"),
    INVALID("INVALID"),
    MALFORMED_SIG("MALFORMED_SIG"),
    NOT_SIGNING_KEY("NOT_SIGNING_KEY"),
    NO_USER("NO_USER"),
    OCSP_ERROR("OCSP_ERROR"),
    OCSP_PENDING("OCSP_PENDING"),
    OCSP_REVOKED("OCSP_REVOKED"),
    UNKNOWN_KEY("UNKNOWN_KEY"),
    UNKNOWN_SIG_TYPE("UNKNOWN_SIG_TYPE"),
    UNSIGNED("UNSIGNED"),
    UNVERIFIED_EMAIL("UNVERIFIED_EMAIL"),
    VALID("VALID"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubGitSignatureState> VALUE_INDEX =
            EnumUtils.index(GitHubGitSignatureState.class, GitHubGitSignatureState::value);

    private final String value;

    GitHubGitSignatureState(final String value) {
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
    public static GitHubGitSignatureState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
