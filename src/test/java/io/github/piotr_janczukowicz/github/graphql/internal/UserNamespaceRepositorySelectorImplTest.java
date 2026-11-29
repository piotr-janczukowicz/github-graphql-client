package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.RepositoryOwnerSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UserNamespaceRepositorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"nameWithOwner\":\"x\"" + "," + "\"owner\":{\"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final UserNamespaceRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.nameWithOwner());
        values.add(selector.owner(RepositoryOwnerSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UserNamespaceRepositorySelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                UserNamespaceRepositorySelectorImpl::new,
                UserNamespaceRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
