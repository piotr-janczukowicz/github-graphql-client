package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateIpAllowListEntryInputTest {

    private static GitHubUpdateIpAllowListEntryInputBuilder valid() {
        return GitHubUpdateIpAllowListEntryInputBuilder.builder(ModelCatalogFixtures.updateIpAllowListEntryInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("allowListValue", valid().allowListValue(null)),
                Arguments.of("ipAllowListEntryId", valid().ipAllowListEntryId(null)),
                Arguments.of("isActive", valid().isActive(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateIpAllowListEntryInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIpAllowListEntryInput input = GitHubUpdateIpAllowListEntryInputBuilder.builder()
                .allowListValue("x")
                .ipAllowListEntryId("x")
                .isActive(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowListValue", "x"), entry("ipAllowListEntryId", "x"), entry("isActive", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIpAllowListEntryInput input = GitHubUpdateIpAllowListEntryInputBuilder.builder()
                .allowListValue("x")
                .clientMutationId("x")
                .ipAllowListEntryId("x")
                .isActive(true)
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowListValue", "x"),
                        entry("clientMutationId", "x"),
                        entry("ipAllowListEntryId", "x"),
                        entry("isActive", true),
                        entry("name", "x"));
    }
}
