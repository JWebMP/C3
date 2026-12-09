package com.jwebmp.plugins.c3;

import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * A numeric data point; column data is generic over JavaScript parts, so a number needs one to hold it.
 */
final class NumberValue extends JavaScriptPart<NumberValue> {
    private final int value;

    NumberValue(int value) {
        this.value = value;
    }

    @JsonValue
    public int value() {
        return value;
    }
}
