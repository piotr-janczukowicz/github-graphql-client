package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleType {
    AUTHORIZATION("AUTHORIZATION"),
    BRANCH_NAME_PATTERN("BRANCH_NAME_PATTERN"),
    CODE_COVERAGE("CODE_COVERAGE"),
    CODE_QUALITY("CODE_QUALITY"),
    CODE_SCANNING("CODE_SCANNING"),
    COMMITTER_EMAIL_PATTERN("COMMITTER_EMAIL_PATTERN"),
    COMMIT_AUTHOR_EMAIL_PATTERN("COMMIT_AUTHOR_EMAIL_PATTERN"),
    COMMIT_MESSAGE_PATTERN("COMMIT_MESSAGE_PATTERN"),
    COPILOT_CODE_REVIEW("COPILOT_CODE_REVIEW"),
    CREATION("CREATION"),
    DELETION("DELETION"),
    FILE_EXTENSION_RESTRICTION("FILE_EXTENSION_RESTRICTION"),
    FILE_PATH_RESTRICTION("FILE_PATH_RESTRICTION"),
    LICENSE_COMPLIANCE_SCANNING("LICENSE_COMPLIANCE_SCANNING"),
    LOCK_BRANCH("LOCK_BRANCH"),
    MAX_FILE_PATH_LENGTH("MAX_FILE_PATH_LENGTH"),
    MAX_FILE_SIZE("MAX_FILE_SIZE"),
    MAX_REF_UPDATES("MAX_REF_UPDATES"),
    MERGE_QUEUE("MERGE_QUEUE"),
    MERGE_QUEUE_LOCKED_REF("MERGE_QUEUE_LOCKED_REF"),
    NON_FAST_FORWARD("NON_FAST_FORWARD"),
    PULL_REQUEST("PULL_REQUEST"),
    REQUIRED_DEPLOYMENTS("REQUIRED_DEPLOYMENTS"),
    REQUIRED_LINEAR_HISTORY("REQUIRED_LINEAR_HISTORY"),
    REQUIRED_REVIEW_THREAD_RESOLUTION("REQUIRED_REVIEW_THREAD_RESOLUTION"),
    REQUIRED_SIGNATURES("REQUIRED_SIGNATURES"),
    REQUIRED_STATUS_CHECKS("REQUIRED_STATUS_CHECKS"),
    REQUIRED_WORKFLOW_STATUS_CHECKS("REQUIRED_WORKFLOW_STATUS_CHECKS"),
    SECRET_SCANNING("SECRET_SCANNING"),
    TAG("TAG"),
    TAG_NAME_PATTERN("TAG_NAME_PATTERN"),
    UNKNOWN("UNKNOWN"),
    UPDATE("UPDATE"),
    WORKFLOWS("WORKFLOWS"),
    WORKFLOW_UPDATES("WORKFLOW_UPDATES"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleType> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryRuleType.class, constant -> constant.value);

    private final String value;

    GitHubRepositoryRuleType(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubRepositoryRuleType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
