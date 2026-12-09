package com.jwebmp.plugins.c3;

import com.jwebmp.core.Component;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;

/**
 * Generates the C3 chart on its component with {@code c3.generate(options)}. The chart is bound to the component through its
 * id, unless the options already name a different {@code bindto}.
 *
 * @author MMagon
 * @version 1.0
 * @since 2013/01/16
 */
public class C3Feature extends Feature<GlobalFeatures, C3Options<?>, C3Feature> {

    private C3Options<?> options;

    /**
     * Constructs a new C3 feature for a component. The component keeps its id in the markup, because the chart is bound to it
     * <p>
     *
     * @param forComponent the component the chart is generated in
     */
    public C3Feature(Component forComponent) {
        super("C3JSFeature");
        setComponent(forComponent);
        forComponent.setRenderIDAttribute(true);
        getJavascriptReferences().add(C3JavascriptReferencePool.C3GraphCore.getReference());
        getCssReferences().add(C3CSSReferencePool.C3GraphCore.getReference());
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    /**
     * Returns all the chart options
     * <p>
     *
     * @return the options, created on demand
     */
    @Override
    public C3Options<?> getOptions() {
        if (options == null) {
            options = new C3Options<>(getComponent());
        }
        return options;
    }

    /**
     * Adding a feature to a component renders it once, before the caller has had the chance to set any options. The script is
     * therefore rebuilt from the current options every time it is rendered.
     */
    @Override
    public StringBuilder renderJavascript() {
        getQueries().clear();
        setRenderAfterLoad(false);
        return super.renderJavascript();
    }

    @Override
    public void assignFunctionsToComponent() {
        C3Options<?> chartOptions = getOptions();
        // without a bindto C3 creates the chart but never attaches it to the page
        boolean bindToComponent = chartOptions.getBindto() == null;
        if (bindToComponent) {
            chartOptions.setBindto("#" + getComponent().asBase().getID());
        }
        try {
            String requiredString = "c3.generate(" + getNewLine();
            requiredString += chartOptions.toString();
            requiredString += ");" + getNewLine();
            addQuery(requiredString);
        } finally {
            if (bindToComponent) {
                chartOptions.setBindto((String) null);
            }
        }
    }
}
