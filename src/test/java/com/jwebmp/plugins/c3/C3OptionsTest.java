package com.jwebmp.plugins.c3;

import com.jwebmp.core.htmlbuilder.css.colours.ColourHex;
import com.jwebmp.plugins.c3.options.C3ColourOptions;
import com.jwebmp.plugins.c3.options.C3InteractionsOptions;
import com.jwebmp.plugins.c3.options.C3PaddingOptions;
import com.jwebmp.plugins.c3.options.C3SizeOptions;
import com.jwebmp.plugins.c3.options.C3TransitionOptions;
import com.jwebmp.plugins.c3.options.data.C3ColumnData;
import com.jwebmp.plugins.c3.options.data.C3DataOptions;
import com.jwebmp.plugins.c3.options.data.C3DataOrderOptions;
import com.jwebmp.plugins.c3.options.data.C3DataXAxis;
import com.jwebmp.plugins.c3.options.data.C3GraphTypeOptions;
import com.jwebmp.plugins.c3.options.data.C3RowData;
import com.jwebmp.plugins.c3.options.data.C3RowDataType;
import com.jwebmp.plugins.c3.series.C3DataColumnHeader;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class C3OptionsTest {

    @Test
    void everyInstanceSetterReturnsTheSelfTypeVariable() {
        List<String> offenders = new ArrayList<>();
        int checked = 0;
        for (Class<?> type : List.of(C3Options.class, C3SizeOptions.class, C3PaddingOptions.class, C3ColourOptions.class,
                C3InteractionsOptions.class, C3TransitionOptions.class, C3DataOptions.class)) {
            assertEquals(1, type.getTypeParameters().length, type + " must be declared X<J extends X<J>>");
            for (Method method : type.getDeclaredMethods()) {
                if (!method.getName().startsWith("set") || !Modifier.isPublic(method.getModifiers())
                        || Modifier.isStatic(method.getModifiers())) {
                    continue;
                }
                checked++;
                if (!(method.getGenericReturnType() instanceof TypeVariable<?> variable)
                        || !variable.getName().equals(type.getTypeParameters()[0].getName())) {
                    offenders.add(type.getSimpleName() + "." + method.getName() + " returns " + method.getGenericReturnType());
                }
            }
        }
        assertTrue(checked > 50, "expected to inspect the option setters, checked " + checked);
        assertTrue(offenders.isEmpty(), offenders.toString());
    }

    @Test
    void settersChainAndTheValuesCanBeReadBack() {
        C3SizeOptions<?> size = new C3SizeOptions<>().setWidth(640).setHeight(480);
        assertEquals(640, size.getWidth());
        assertEquals(480, size.getHeight());

        C3PaddingOptions<?> padding = new C3PaddingOptions<>().setTop(1).setRight(2).setBottom(3).setLeft(4);
        assertEquals(List.of(1, 2, 3, 4), List.of(padding.getTop(), padding.getRight(), padding.getBottom(), padding.getLeft()));

        C3DataOptions<?> data = new C3DataOptions<>().setUrl("/d.json").setLabels(true).setMimeType("json");
        assertEquals("/d.json", data.getUrl());
        assertEquals("json", data.getMimeType());
        assertTrue(data.getLabels());
    }

    @Test
    void theDataHoldersChainOnTheirOwnType() {
        C3DataColumnHeader header = new C3DataColumnHeader("a");
        assertSame(header, header.setName("b"));
        assertEquals("b", header.getName());
        assertEquals("b", header.toString());

        C3RowData<String> row = new C3RowData<>();
        assertSame(row, row.setType(C3RowDataType.Header));
        assertEquals(C3RowDataType.Header, row.getType());

        C3ColumnData<NumberValue> column = new C3ColumnData<>(header);
        assertSame(column, column.setColumnHeader(new C3DataColumnHeader("c")));
        assertEquals("c", column.getColumnHeader().getName());
    }

    @Test
    void settingOnlyOneSideOfThePaddingRendersOnlyThatSide() {
        C3Options<?> options = new C3Options<>(null);
        options.getPadding().setTop(5);

        String json = options.toString();

        assertTrue(json.contains("\"top\" : 5"), json);
        assertFalse(json.contains("\"left\""), json);
        assertFalse(json.contains("\"right\""), json);
        assertFalse(json.contains("\"bottom\""), json);
    }

    @Test
    void scalarAndListOptionsAreSerialisedWithTheNamesC3Expects() {
        C3Options<?> options = new C3Options<>(null);
        options.getColor().setPattern(List.of("#aaaaaa", "#bbbbbb"));
        options.getInteraction().setEnabled(false);
        options.getTransition().setDuration(0);
        options.getData().setxFormat("%Y-%m-%d").setOrder(C3DataOrderOptions.Desc).setLabels(false);

        String json = options.toString();

        assertTrue(json.contains("\"pattern\" : [ \"#aaaaaa\", \"#bbbbbb\" ]"), json);
        assertTrue(json.contains("\"enabled\" : false"), json);
        assertTrue(json.contains("\"duration\" : 0"), json);
        assertTrue(json.contains("\"xFormat\" : \"%Y-%m-%d\""), json);
        assertTrue(json.contains("\"order\" : \"desc\""), json);
        assertTrue(json.contains("\"labels\" : false"), json);
    }

    @Test
    void seriesNamesAndColoursAreKeyedByTheColumnName() {
        C3DataColumnHeader header = new C3DataColumnHeader("data1");
        C3Options<?> options = new C3Options<>(null);
        options.getData().getNames().put(header, "Series One");
        options.getData().getColors().put(header, new ColourHex("ff0000"));

        String json = options.toString();

        assertTrue(json.contains("\"names\" : {\n      \"data1\" : \"Series One\"\n    }"), json);
        assertTrue(json.contains("\"data1\" : \"#ff0000\""), json);
    }

    @Test
    void emptyCollectionsCreatedByTheGettersAreNotRendered() {
        C3Options<?> options = new C3Options<>(null);
        options.getData().setUrl("/x");
        // touching the lazily created collections must not make them appear as empty values
        options.getData().getNames();
        options.getData().getKeys();
        options.getData().getGroups();
        options.getData().getHide();
        options.getData().getColumns();

        assertEquals("{\n  \"data\" : {\n    \"url\" : \"/x\"\n  }\n}", options.toString());
    }

    @Test
    void aColumnIsRenderedAsItsHeaderFollowedByItsValuesWithoutChangingTheList() {
        C3DataColumnHeader header = new C3DataColumnHeader("data1");
        C3ColumnData<NumberValue> column = new C3ColumnData<>(header);
        column.add(new NumberValue(1));
        column.add(new NumberValue(2));
        C3DataOptions<?> data = new C3DataOptions<>();
        data.setColumns(column);

        String first = data.toString();
        String second = data.toString();

        assertTrue(first.contains("\"columns\" : [ [ \"data1\", 1, 2 ] ]"), first);
        assertEquals(first, second, "rendering must be repeatable");
        assertEquals(2, column.size(), "rendering must not insert the header into the data");
    }

    @Test
    void aColumnWithTheHeaderAddedAmongItsValuesStillStartsWithTheHeaderOnce() {
        C3DataColumnHeader header = new C3DataColumnHeader("data1");
        C3ColumnData<C3DataColumnHeader> column = new C3ColumnData<>(header);
        column.add(new C3DataColumnHeader("v1"));
        column.add(header);

        List<List<Object>> json = column.getJSON();

        assertEquals(1, json.size());
        assertEquals(List.of(header, column.get(0)), json.get(0));
    }

    @Test
    void aColumnWithoutValuesIsLeftOut() {
        C3ColumnData<NumberValue> empty = new C3ColumnData<>(new C3DataColumnHeader("data1"));

        assertTrue(empty.getJSON().isEmpty());
        C3DataOptions<?> data = new C3DataOptions<>().setUrl("/u");
        data.setColumns(empty);
        assertFalse(data.toString().contains("columns"), data.toString());
    }

    @Test
    void aColumnWithoutAHeaderGetsADefaultOne() {
        C3ColumnData<NumberValue> column = new C3ColumnData<>(null);

        assertEquals("Column 1", column.getColumnHeader().getName());
    }

    @Test
    void graphTypesUseTheNamesOfTheC3TypeOption() {
        Set<String> types = Arrays.stream(C3GraphTypeOptions.values()).map(C3GraphTypeOptions::toString)
                .collect(Collectors.toSet());

        assertEquals(Set.of("line", "spline", "step", "area", "area-spline", "area-step", "bar", "scatter", "pie", "donut",
                "gauge"), types);
    }

    @Test
    void orderAndAxisEnumsRenderLowercase() {
        assertEquals("asc", C3DataOrderOptions.Asc.toString());
        assertEquals("desc", C3DataOrderOptions.Desc.toString());
        assertEquals("x1", C3DataXAxis.X1.toString());
        assertEquals("x2", C3DataXAxis.X2.toString());
    }

    @Test
    void thePerSeriesTypeIsRenderedByColumnName() {
        C3DataColumnHeader header = new C3DataColumnHeader("sales");
        C3DataOptions<?> data = new C3DataOptions<>();
        data.getTypes().put(header, C3GraphTypeOptions.Bar);

        String json = data.toString();

        assertTrue(json.contains("\"types\" : {\n    \"sales\" : \"bar\"\n  }"), json);
    }
}
