package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GistPrivacyTest extends AbstractClosedStringEnumTest<GistPrivacy> {

    GistPrivacyTest() {
        super(GistPrivacy.class, GistPrivacy::of, GistPrivacy::value, "unknown-value");
    }
}
