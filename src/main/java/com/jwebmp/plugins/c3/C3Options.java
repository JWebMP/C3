package com.jwebmp.plugins.c3;

import com.jwebmp.core.Component;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.c3.options.*;
import com.jwebmp.plugins.c3.options.data.C3DataOptions;

/**
 * All the options for the C3 Library
 * <p>
 *
 * @author GedMarc
 * @version 1.0
 * 		<p>
 * 		<p>
 * @since Mar 9, 2016
 */
public class C3Options<J extends C3Options<J>> extends JavaScriptPart<J> {

    private String bindto;
    private C3SizeOptions<?> size;
    private C3PaddingOptions<?> padding;
    private C3ColourOptions<?> color;
    private C3InteractionsOptions<?> interaction;
    private C3TransitionOptions<?> transition;

    private C3DataOptions<?> data;
    private C3AxisOptions axis;
    private C3GridOptions grid;
    private C3RegionOptions region;
    private C3LegendOptions legend;
    private C3TooltipOptions tooltip;
    private C3SubchartOptions subchart;
    private C3ZoomOptions zoom;
    private C3PointOptions point;

    // oninit onrendered
    // onmouseover onmouseout
    // onresize onresized

    /**
     * Construct a new C3 Options Object. The chart is bound to its component by {@link C3Feature} when it renders, unless {@link
     * #setBindto(String)} names another target.
     *
     * @param bindTo the component the options belong to, may be null
     */
    public C3Options(IComponentHierarchyBase<?, ?> bindTo) {}

    /**
     * The CSS selector or the element which the chart will be set to. D3 selection object can be specified. If other chart is set already, it will be replaced with the new one
     * (only one chart can be
     * set in one element).
     * <p>
     * If this option is not specified, the chart will be generated but not be set. Instead, we can access the element by chart.element and set it by ourselves.
     * Note:
     * <p>
     * When chart is not binded, c3 starts observing if chart.element is binded by MutationObserver. In this case, polyfill is required in IE9 and IE10 becuase they do not support
     * MutationObserver. On
     * the other hand, if chart always will be binded, polyfill will not be required because MutationObserver will never be called.
     * Default:
     * #chart
     *
     * @return
     */
    public String getBindto() {
        return bindto;
    }

    /**
     * The CSS selector or the element which the chart will be set to. D3 selection object can be specified. If other chart is set already, it will be replaced with the new one
     * (only one chart can
     * be set in one element)
     * <p>
     * If this option is not specified, the chart will be generated but not be set. Instead, we can access the element by chart.element and set it by ourselves.<p>
     * Note:
     * <p>
     * <p>
     * When chart is not binded, c3 starts observing if chart.element is binded by MutationObserver. In this case, polyfill is required in IE9 and IE10 becuase they do not support
     * MutationObserver.
     * On<p>
     * the other hand, if chart always will be binded, polyfill will not be required because MutationObserver will never be called.<p>
     * Default:
     * <p>
     * #chart<p>
     *
     * @param bindto
     */
    @SuppressWarnings("unchecked")
    public J setBindto(Component bindto) {
        this.bindto = bindto.getID(true);
        return (J) this;
    }

    /**
     * The CSS selector or the element which the chart will be set to. D3 selection object can be specified. If other chart is set already, it will be replaced with the new one
     * (only one chart can be
     * set in one element).
     * <p>
     * If this option is not specified, the chart will be generated but not be set. Instead, we can access the element by chart.element and set it by ourselves.
     * Note:
     * <p>
     * When chart is not binded, c3 starts observing if chart.element is binded by MutationObserver. In this case, polyfill is required in IE9 and IE10 becuase they do not support
     * MutationObserver. On
     * the other hand, if chart always will be binded, polyfill will not be required because MutationObserver will never be called.
     * Default:
     * #chart
     *
     * @param bindto
     */
    @SuppressWarnings("unchecked")
    public J setBindto(String bindto) {
        this.bindto = bindto;
        return (J) this;
    }

    /**
     * Gets the size object for the chart, never null
     *
     * @return
     */
    public C3SizeOptions<?> getSize() {
        if (size == null) {
            size = new C3SizeOptions<>();
        }
        return size;
    }

    /**
     * Sets the size object for the chart
     *
     * @param size
     */
    @SuppressWarnings("unchecked")
    public J setSize(C3SizeOptions<?> size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Gets the padding object for the chart
     *
     * @return
     */
    public C3PaddingOptions<?> getPadding() {
        if (padding == null) {
            padding = new C3PaddingOptions<>();
        }
        return padding;
    }

    @SuppressWarnings("unchecked")
    public J setPadding(C3PaddingOptions<?> padding) {
        this.padding = padding;
        return (J) this;
    }

    /**
     * Gets the colour options
     *
     * @return
     */
    public C3ColourOptions<?> getColor() {
        if (color == null) {
            color = new C3ColourOptions<>();
        }
        return color;
    }

    /**
     * Sets the colour options
     *
     * @param color
     */
    @SuppressWarnings("unchecked")
    public J setColor(C3ColourOptions<?> color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Gets the interaction options
     *
     * @return
     */
    public C3InteractionsOptions<?> getInteraction() {
        if (interaction == null) {
            interaction = new C3InteractionsOptions<>();
        }
        return interaction;
    }

    /**
     * Sets the interaction object
     *
     * @param interaction
     */
    @SuppressWarnings("unchecked")
    public J setInteraction(C3InteractionsOptions<?> interaction) {
        this.interaction = interaction;
        return (J) this;
    }

    /**
     * Gets the transition object
     *
     * @return
     */
    public C3TransitionOptions<?> getTransition() {
        if (transition == null) {
            transition = new C3TransitionOptions<>();
        }
        return transition;
    }

    /**
     * Sets the current transition
     *
     * @param transition
     */
    @SuppressWarnings("unchecked")
    public J setTransition(C3TransitionOptions<?> transition) {
        this.transition = transition;
        return (J) this;
    }

    /**
     * Gets the data object
     *
     * @return
     */
    public C3DataOptions<?> getData() {
        if (data == null) {
            data = new C3DataOptions<>();
        }
        return data;
    }

    /*
     *
     * Sets the data object
     */
    @SuppressWarnings("unchecked")
    public J setData(C3DataOptions<?> data) {
        this.data = data;
        return (J) this;
    }

    /**
     * Gets the axis options
     *
     * @return
     */
    public C3AxisOptions getAxis() {
        if (axis == null) {
            axis = new C3AxisOptions();
        }
        return axis;
    }

    /**
     * Sets the axis options
     *
     * @param axis
     */
    @SuppressWarnings("unchecked")
    public J setAxis(C3AxisOptions axis) {
        this.axis = axis;
        return (J) this;
    }

    /**
     * Gets the grid options
     *
     * @return
     */
    public C3GridOptions getGrid() {
        if (grid == null) {
            grid = new C3GridOptions();
        }
        return grid;
    }

    /**
     * Sets the grid options
     *
     * @param grid
     */
    @SuppressWarnings("unchecked")
    public J setGrid(C3GridOptions grid) {
        this.grid = grid;
        return (J) this;
    }

    /**
     * Gets the region object
     *
     * @return
     */
    public C3RegionOptions getRegion() {
        if (region == null) {
            region = new C3RegionOptions();
        }
        return region;
    }

    /**
     * Sets the region object
     *
     * @param region
     */
    @SuppressWarnings("unchecked")
    public J setRegion(C3RegionOptions region) {
        this.region = region;
        return (J) this;
    }

    /**
     * Gets the legend object
     *
     * @return
     */
    public C3LegendOptions getLegend() {
        if (legend == null) {
            legend = new C3LegendOptions();
        }
        return legend;
    }

    /**
     * Sets the legend object
     *
     * @param legend
     */
    @SuppressWarnings("unchecked")
    public J setLegend(C3LegendOptions legend) {
        this.legend = legend;
        return (J) this;
    }

    /**
     * Gets the tooltip options
     *
     * @return
     */
    public C3TooltipOptions getTooltip() {
        if (tooltip == null) {
            tooltip = new C3TooltipOptions();
        }
        return tooltip;
    }

    /**
     * Sets the tooltip options
     *
     * @param tooltip
     */
    @SuppressWarnings("unchecked")
    public J setTooltip(C3TooltipOptions tooltip) {
        this.tooltip = tooltip;
        return (J) this;
    }

    /**
     * Gets the subchart object.
     * Creates a new one if one is not found, and adds the required js file to the build
     *
     * @return
     */
    public C3SubchartOptions getSubchart() {
        if (subchart == null) {
            subchart = new C3SubchartOptions();
        }
        return subchart;
    }

    /**
     * Gets the subchart object.
     * Creates a new one if one is not found, and adds the required js file to the build
     *
     * @param subchart
     */
    @SuppressWarnings("unchecked")
    public J setSubchart(C3SubchartOptions subchart) {
        this.subchart = subchart;
        return (J) this;
    }

    /**
     * Gets the zoom object. Adds the required js file
     *
     * @return
     */
    public C3ZoomOptions getZoom() {
        if (zoom == null) {
            zoom = new C3ZoomOptions();
        }
        return zoom;
    }

    /**
     * Sets the zoom object, adds the required js file
     *
     * @param zoom
     */
    @SuppressWarnings("unchecked")
    public J setZoom(C3ZoomOptions zoom) {
        this.zoom = zoom;
        return (J) this;
    }

    /**
     * Whether to show each point in line
     *
     * @return
     */
    public C3PointOptions getPoint() {
        if (point == null) {
            point = new C3PointOptions();
        }
        return point;
    }

    /**
     * Whether to show each point in line
     *
     * @param point
     */
    @SuppressWarnings("unchecked")
    public J setPoint(C3PointOptions point) {
        this.point = point;
        return (J) this;
    }
}
