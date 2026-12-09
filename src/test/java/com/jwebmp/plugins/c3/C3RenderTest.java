package com.jwebmp.plugins.c3;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.c3.options.data.C3ColumnData;
import com.jwebmp.plugins.c3.options.data.C3GraphTypeOptions;
import com.jwebmp.plugins.c3.series.C3DataColumnHeader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders a chart through the real page entry point and asserts on the markup the page serves and the script it serves for its
 * components.
 */
class C3RenderTest {

    private static Page<?> pageWith(C3 chart) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(chart));
        return page;
    }

    private static String html(C3 chart) {
        return pageWith(chart).toString(true);
    }

    private static String script(C3 chart) {
        return pageWith(chart).renderJavascript().toString();
    }

    @Test
    void rendersTheContainerWithItsId() {
        C3 chart = new C3();
        chart.setID("chart1");

        assertTrue(html(chart).contains("<div id=\"chart1\""), html(chart));
    }

    @Test
    void aGeneratedIdIsRenderedBecauseTheChartIsBoundToIt() {
        C3 chart = new C3();

        String html = html(chart);
        String script = script(chart);

        assertTrue(html.contains("id=\"" + chart.getID() + "\""), html);
        assertTrue(script.contains("\"bindto\" : \"#" + chart.getID() + "\""), script);
    }

    @Test
    void generatesTheChartFromTheOptionsSetAfterConstruction() {
        C3 chart = new C3();
        chart.setID("chart2");
        // set after the feature was added to the component, which has already rendered it once
        chart.getOptions().getSize().setHeight(240).setWidth(480);
        chart.getOptions().getData().setUrl("/data.json").setType(C3GraphTypeOptions.Area_Spline);

        String script = script(chart);

        assertTrue(script.startsWith("\nc3.generate(") || script.contains("c3.generate("), script);
        assertTrue(script.contains("\"bindto\" : \"#chart2\""), script);
        assertTrue(script.contains("\"height\" : 240"), script);
        assertTrue(script.contains("\"width\" : 480"), script);
        assertTrue(script.contains("\"url\" : \"/data.json\""), script);
        assertTrue(script.contains("\"type\" : \"area-spline\""), script);
    }

    @Test
    void optionsChangedBetweenRendersAreReflectedInTheNextRender() {
        C3 chart = new C3();
        chart.setID("chart3");
        chart.getOptions().getSize().setHeight(100);
        Page<?> page = pageWith(chart);
        assertTrue(page.renderJavascript().toString().contains("\"height\" : 100"));

        chart.getOptions().getSize().setHeight(300);

        String second = page.renderJavascript().toString();
        assertTrue(second.contains("\"height\" : 300"), second);
        assertFalse(second.contains("\"height\" : 100"), second);
        assertEquals(1, second.split("c3\\.generate\\(", -1).length - 1, "the chart must be generated once: " + second);
    }

    @Test
    void anExplicitBindtoIsKept() {
        C3 chart = new C3();
        chart.setID("chart4");
        chart.getOptions().setBindto("#elsewhere");

        String script = script(chart);

        assertTrue(script.contains("\"bindto\" : \"#elsewhere\""), script);
        assertFalse(script.contains("#chart4"), script);
    }

    @Test
    void theComponentBindtoIsNotWrittenBackIntoTheOptions() {
        C3 chart = new C3();
        chart.setID("before");
        assertTrue(script(chart).contains("#before"));
        assertNull(chart.getOptions().getBindto(), "the default binding is only part of the rendered script");

        chart.setID("after");

        String script = script(chart);
        assertTrue(script.contains("\"bindto\" : \"#after\""), script);
        assertFalse(script.contains("#before"), script);
    }

    @Test
    void bindtoCanBeTakenFromAnotherComponent() {
        DivSimple<?> target = new DivSimple<>();
        target.setID("target");
        C3 chart = new C3();
        chart.setID("chart5");
        chart.getOptions().setBindto(target);

        assertTrue(script(chart).contains("\"bindto\" : \"#target\""));
    }

    @Test
    void unsetOptionsAreOmittedFromTheGeneratedScript() {
        C3 chart = new C3();
        chart.setID("chart6");
        chart.getOptions().getData().setUrl("/only.json");

        String script = script(chart);

        assertTrue(script.contains("\"url\" : \"/only.json\""), script);
        for (String unset : new String[] {"padding", "size", "color", "interaction", "transition", "axis", "grid", "legend",
                "tooltip", "zoom", "subchart", "point", "region", "columns", "names", "colors", "keys", "groups", "types"}) {
            assertFalse(script.contains("\"" + unset + "\""), unset + " was not set but was rendered: " + script);
        }
    }

    @Test
    void aFreshChartHasNoOptionsOtherThanItsBinding() {
        C3 chart = new C3();
        assertEquals("", chart.getOptions().toString());
        assertNull(chart.getOptions().getBindto());
    }

    @Test
    void columnsAreRenderedAsAnArrayOfColumnsWithTheHeaderFirst() {
        C3DataColumnHeader header = new C3DataColumnHeader("data1");
        C3ColumnData<NumberValue> column = new C3ColumnData<>(header);
        column.add(new NumberValue(30));
        column.add(new NumberValue(200));
        C3 chart = new C3();
        chart.setID("chart7");
        chart.getOptions().getData().setColumns(column);

        String script = script(chart);

        assertTrue(script.contains("\"columns\" : [ [ \"data1\", 30, 200 ] ]"), script);
    }

    @Test
    void generatesOneChartPerComponentOnAPage() {
        C3 first = new C3();
        first.setID("first");
        C3 second = new C3();
        second.setID("second");
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(first).add(second);

        String script = page.renderJavascript().toString();

        assertTrue(script.contains("\"bindto\" : \"#first\""), script);
        assertTrue(script.contains("\"bindto\" : \"#second\""), script);
        assertEquals(2, script.split("c3\\.generate\\(", -1).length - 1, script);
    }
}
