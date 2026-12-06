package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMigrationSourceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"type\":\"AZURE_DEVOPS\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubMigrationSourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.type());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMigrationSourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMigrationSourceSelectorImpl::new,
                GitHubMigrationSourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitHubMigrationSourceType.AZURE_DEVOPS, "x");
    }
}
