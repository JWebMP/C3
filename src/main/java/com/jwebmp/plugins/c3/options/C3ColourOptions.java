package com.jwebmp.plugins.c3.options;

import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.List;

/**
 * @author GedMarc
 * @since 09 Mar 2016
 */
public class C3ColourOptions<J extends C3ColourOptions<J>> extends JavaScriptPart<J> {

    /**
     * List of colour patterns
     */
    private List<String> pattern;
    /**
     *
     */
    private String threshold;

    /**
     * C3 Colour options
     */
    public C3ColourOptions() {
        // Nothing needed
    }

    /**
     * Set custom color pattern.<p>
     * Default:
     * <p>
     * <p>
     * undefined<p>
     * Format:
     * <p>
     * <p>
     * color: {
     * <p>
     * pattern: ['#1f77b4', '#aec7e8', ...]
     * <p>
     * }
     * <p>
     *
     * @return
     */
    public List<String> getPattern() {
        return pattern;
    }

    /**
     * Set custom color pattern.<p>
     * Default:
     * <p>
     * <p>
     * undefined<p>
     * Format:
     * <p>
     * <p>
     * color: {
     * <p>
     * pattern: ['#1f77b4', '#aec7e8', ...]
     * <p>
     * }
     * <p>
     *
     * @param pattern
     */
    @SuppressWarnings("unchecked")
    public J setPattern(List<String> pattern) {
        this.pattern = pattern;
        return (J) this;
    }

    /**
     * Configures the threshold
     *
     * @return
     */
    public String getThreshold() {
        return threshold;
    }

    /**
     * Sets the threshold
     *
     * @param threshold
     */
    @SuppressWarnings("unchecked")
    public J setThreshold(String threshold) {
        this.threshold = threshold;
        return (J) this;
    }
}
