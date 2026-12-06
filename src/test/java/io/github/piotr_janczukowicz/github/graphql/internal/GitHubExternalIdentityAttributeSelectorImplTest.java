package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalIdentityAttributeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"metadata\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubExternalIdentityAttributeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metadata());
        values.add(selector.name());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubExternalIdentityAttributeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubExternalIdentityAttributeSelectorImpl::new,
                GitHubExternalIdentityAttributeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
