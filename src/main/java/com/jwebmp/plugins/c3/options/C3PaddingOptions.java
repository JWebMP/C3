package com.jwebmp.plugins.c3.options;

import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * @author GedMarc
 * @since 09 Mar 2016
 */
public class C3PaddingOptions<J extends C3PaddingOptions<J>> extends JavaScriptPart<J> {

    private Integer top;
    private Integer left;
    private Integer right;
    private Integer bottom;

    public C3PaddingOptions() {
        // C3 Padding Options
    }

    /**
     * Returns the padding value
     *
     * @return
     */
    public Integer getTop() {
        return top;
    }

    /**
     * Sets the padding value
     *
     * @param top
     */
    @SuppressWarnings("unchecked")
    public J setTop(Integer top) {
        this.top = top;
        return (J) this;
    }

    /**
     * Returns the padding value
     *
     * @return
     */
    public Integer getLeft() {
        return left;
    }

    /**
     * Sets the padding value
     *
     * @param left
     */
    @SuppressWarnings("unchecked")
    public J setLeft(Integer left) {
        this.left = left;
        return (J) this;
    }

    /**
     * Returns the padding value
     *
     * @return
     */
    public Integer getRight() {
        return right;
    }

    /**
     * Sets the padding value
     *
     * @param right
     */
    @SuppressWarnings("unchecked")
    public J setRight(Integer right) {
        this.right = right;
        return (J) this;
    }

    /**
     * Returns the padding value
     *
     * @return
     */
    public Integer getBottom() {
        return bottom;
    }

    /**
     * Sets the padding value
     *
     * @param bottom
     */
    @SuppressWarnings("unchecked")
    public J setBottom(Integer bottom) {
        this.bottom = bottom;
        return (J) this;
    }
}
