package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleType> {

    GitHubRepositoryRuleTypeTest() {
        super(
                GitHubRepositoryRuleType.class,
                GitHubRepositoryRuleType::of,
                GitHubRepositoryRuleType::value,
                "unknown-value",
                GitHubRepositoryRuleType.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubRepositoryRuleType.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
