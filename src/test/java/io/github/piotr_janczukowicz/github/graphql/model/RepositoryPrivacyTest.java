package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryPrivacyTest extends AbstractClosedStringEnumTest<RepositoryPrivacy> {

    RepositoryPrivacyTest() {
        super(RepositoryPrivacy.class, RepositoryPrivacy::of, RepositoryPrivacy::value, "unknown-value");
    }
}
