package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserNamespaceRepositorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"nameWithOwner\":\"x\"" + "," + "\"owner\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubUserNamespaceRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.nameWithOwner());
        values.add(selector.owner(GitHubRepositoryOwnerSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUserNamespaceRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUserNamespaceRepositorySelectorImpl::new,
                GitHubUserNamespaceRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
