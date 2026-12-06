package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldDataTypeTest extends AbstractOpenStringEnumTest<GitHubIssueFieldDataType> {

    GitHubIssueFieldDataTypeTest() {
        super(
                GitHubIssueFieldDataType.class,
                GitHubIssueFieldDataType::of,
                GitHubIssueFieldDataType::value,
                "unknown-value",
                GitHubIssueFieldDataType.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubIssueFieldDataType.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
