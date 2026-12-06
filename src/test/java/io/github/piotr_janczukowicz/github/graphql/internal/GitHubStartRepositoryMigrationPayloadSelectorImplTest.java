package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStartRepositoryMigrationPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"repositoryMigration\":{\"continueOnError\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubStartRepositoryMigrationPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.repositoryMigration(GitHubRepositoryMigrationSelector::continueOnError));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStartRepositoryMigrationPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubStartRepositoryMigrationPayloadSelectorImpl::new,
                GitHubStartRepositoryMigrationPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
