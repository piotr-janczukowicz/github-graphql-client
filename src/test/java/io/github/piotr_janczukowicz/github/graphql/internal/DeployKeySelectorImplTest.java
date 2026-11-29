package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class DeployKeySelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enabled\":true"
            + "," + "\"id\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"readOnly\":true" + "," + "\"title\":\"x\"" + ","
            + "\"verified\":true" + "}";

    private static List<Object> readWithArguments(final DeployKeySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.enabled());
        values.add(selector.id());
        values.add(selector.key());
        values.add(selector.readOnly());
        values.add(selector.title());
        values.add(selector.verified());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final DeployKeySelectorImpl selector = SelectorReads.mapped(
                RESPONSE, DeployKeySelectorImpl::new, DeployKeySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), true, "x", "x", true, "x", true);
    }
}
