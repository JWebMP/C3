package com.jwebmp.plugins.c3.options.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jwebmp.core.htmlbuilder.css.colours.ColourHex;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.htmlbuilder.javascript.JavascriptFunction;
import com.jwebmp.plugins.c3.options.C3DataSelectionOptions;
import com.jwebmp.plugins.c3.options.C3RegionOptions;
import com.jwebmp.plugins.c3.series.C3DataColumnHeader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a C3 Graphing Data Structure
 *
 * @author GedMarc
 * @since 09 Mar 2016
 */
public class C3DataOptions<J extends C3DataOptions<J>> extends JavaScriptPart<J> {

    private String url;
    private JavaScriptPart json;
    private C3RowData rows;
    private C3ColumnData columns;
    private String mimeType;
    private List<String> keys;
    private C3DataColumnHeader x;
    private Map<C3DataColumnHeader, C3DataXAxis> xs;
    private String xFormat;
    private String xLocaltime;
    private String xSort;
    private Map<C3DataColumnHeader, String> names;
    private Map<C3DataColumnHeader, String> classes;
    private List<List<C3DataColumnHeader>> groups;
    private Map<C3DataColumnHeader, C3DataAxesOptions> axes;
    private C3GraphTypeOptions type;
    private Map<C3DataColumnHeader, C3GraphTypeOptions> types;
    private Boolean labels;
    private C3DataOrderOptions order;
    private Map<C3DataColumnHeader, C3RegionOptions> regions;
    private JavascriptFunction color;
    private Map<C3DataColumnHeader, ColourHex> colors;
    private List<C3DataColumnHeader> hide;
    private C3DataEmptyOptions empty;
    private C3DataSelectionOptions selection;

    @JsonIgnore
    private List<C3DataColumnHeader> columnHeaders;

    @JsonIgnore
    private boolean renderByRow;

    @JsonIgnore
    private boolean renderByColumn;

    /**
     * Constructs a new Data Options Object
     */
    public C3DataOptions() {
        // No options are required
    }

    /**
     * Constructs a new instance of data options with the column headers set
     *
     * @param columnHeaders
     */
    public C3DataOptions(List<C3DataColumnHeader> columnHeaders) {
        this.columnHeaders = columnHeaders;
    }

    /**
     * Returns the current column headers array
     *
     * @return
     */
    public List<C3DataColumnHeader> getColumnHeaders() {
        if (columnHeaders == null) {
            columnHeaders = new ArrayList<>();
        }
        return columnHeaders;
    }

    /**
     * Sets the column headers array
     *
     * @param columnHeaders
     */
    @SuppressWarnings("unchecked")
    public J setColumnHeaders(List<C3DataColumnHeader> columnHeaders) {
        this.columnHeaders = columnHeaders;
        return (J) this;
    }

    /**
     * Returns if the data should be delivered by row
     *
     * @return
     */
    public boolean isRenderByRow() {
        return renderByRow;
    }

    /**
     * Sets if the data should be delivered by row
     *
     * @param renderByRow
     */
    @SuppressWarnings("unchecked")
    public J setRenderByRow(boolean renderByRow) {
        this.renderByRow = renderByRow;
        return (J) this;
    }

    /**
     * Gets if the data should be delivered by column
     *
     * @return
     */
    public boolean isRenderByColumn() {
        return renderByColumn;
    }

    /**
     * Sets if the data should be rendered by column
     *
     * @param renderByColumn
     */
    @SuppressWarnings("unchecked")
    public J setRenderByColumn(boolean renderByColumn) {
        this.renderByColumn = renderByColumn;
        return (J) this;
    }

    /**
     * *************************************************************************************************
     * args
     ***************************************************************************************************
     */
    /**
     * Load a CSV or JSON file from a URL. Note that this will not work if loading via the "file://" protocol as most browsers with block XMLHTTPRequests.
     *
     * @return
     */
    public String getUrl() {
        return url;
    }

    /**
     * Load a CSV or JSON file from a URL. Note that this will not work if loading via the "file://" protocol as most browsers with block XMLHTTPRequests.
     *
     * @param url
     */
    @SuppressWarnings("unchecked")
    public J setUrl(String url) {
        this.url = url;
        return (J) this;
    }

    /**
     * Parse a JSON object for data. See also data.keys.
     */
    public JavaScriptPart getJson() {
        return json;
    }

    /**
     * Parse a JSON object for data. See also data.keys.
     *
     * @param json
     */
    @SuppressWarnings("unchecked")
    public J setJson(JavaScriptPart json) {
        this.json = json;
        return (J) this;
    }

    /**
     * Load data from a multidimensional array, with the first element containing the data names, the following containing related data in that order.
     *
     * @return
     */
    public C3RowData getRows() {
        if (rows == null) {
            rows = new C3RowData();
        }
        return rows;
    }

    /**
     * Load data from a multidimensional array, with the first element containing the data names, the following containing related data in that order.
     *
     * @param rows
     */
    @SuppressWarnings("unchecked")
    public J setRows(C3RowData rows) {
        this.rows = rows;
        return (J) this;
    }

    /**
     * Load data from a multidimensional array, with each element containing an array consisting of a datum name and associated data values.
     *
     * @return
     */
    public C3ColumnData getColumns() {
        if (columns == null) {
            columns = new C3ColumnData(new C3DataColumnHeader("Header"));
        }
        return columns;
    }

    /**
     * Load data from a multidimensional array, with each element containing an array consisting of a datum name and associated data values.
     *
     * @param columns
     */
    @SuppressWarnings("unchecked")
    public J setColumns(C3ColumnData columns) {
        this.columns = columns;
        return (J) this;
    }

    /**
     * Used if loading JSON via data.url:
     *
     * @return
     */
    public String getMimeType() {
        return mimeType;
    }

    /**
     * Used if loading JSON via data.url:
     *
     * @param mimeType
     */
    @SuppressWarnings("unchecked")
    public J setMimeType(String mimeType) {
        this.mimeType = mimeType;
        return (J) this;
    }

    /**
     * Choose which JSON object keys correspond to desired data.
     *
     * @return
     */
    public List<String> getKeys() {
        if (keys == null) {
            keys = new ArrayList<>();
        }
        return keys;
    }

    /**
     * Choose which JSON object keys correspond to aggregate data.
     *
     * @param keys
     */
    @SuppressWarnings("unchecked")
    public J setKeys(List<String> keys) {
        this.keys = keys;
        return (J) this;
    }

    /**
     * Specify the key of x values in the data.
     * <p>
     * We can show the data with non-index x values by this option. This option is required when the type of x axis is timeseries. If this option is set on category axis, the
     * values of the data on the
     * key will be used for category names
     *
     * @return
     */
    public C3DataColumnHeader getX() {
        return x;
    }

    /**
     * Specify the key of x values in the data.
     * <p>
     * We can show the data with non-index x values by this option. This option is required when the type of x axis is timeseries. If this option is set on category axis, the
     * values of the data on the
     * key will be used for category names
     *
     * @param x
     */
    @SuppressWarnings("unchecked")
    public J setX(C3DataColumnHeader x) {
        this.x = x;
        return (J) this;
    }

    /**
     * Specify the keys of the x values for each data.
     * <p>
     * This option can be used if we want to show the data that has different x values.
     *
     * @return
     */
    public Map<C3DataColumnHeader, C3DataXAxis> getXs() {
        if (xs == null) {
            xs = new HashMap<>();
        }
        return xs;
    }

    /**
     * Specify the keys of the x values for each data.
     * <p>
     * This option can be used if we want to show the data that has different x values.
     *
     * @param xs
     */
    @SuppressWarnings("unchecked")
    public J setXs(Map<C3DataColumnHeader, C3DataXAxis> xs) {
        this.xs = xs;
        return (J) this;
    }

    /**
     * Set a format to parse string specifed as x.
     *
     * @return
     */
    public String getxFormat() {
        return xFormat;
    }

    /**
     * Set a format to parse string specifed as x.
     *
     * @param xFormat
     */
    @SuppressWarnings("unchecked")
    public J setxFormat(String xFormat) {
        this.xFormat = xFormat;
        return (J) this;
    }

    /**
     * not yet
     *
     * @return
     */
    public String getxLocaltime() {
        return xLocaltime;
    }

    /**
     * not yet
     *
     * @param xLocaltime
     */
    @SuppressWarnings("unchecked")
    public J setxLocaltime(String xLocaltime) {
        this.xLocaltime = xLocaltime;
        return (J) this;
    }

    /**
     * not yet
     *
     * @return
     */
    public String getxSort() {
        return xSort;
    }

    /**
     * not yet
     *
     * @param xSort
     */
    @SuppressWarnings("unchecked")
    public J setxSort(String xSort) {
        this.xSort = xSort;
        return (J) this;
    }

    /**
     * Set custom data name.
     *
     * @return
     */
    public Map<C3DataColumnHeader, String> getNames() {
        if (names == null) {
            names = new HashMap<>();
        }
        return names;
    }

    /**
     * Set custom data name.
     *
     * @param names
     */
    @SuppressWarnings("unchecked")
    public J setNames(Map<C3DataColumnHeader, String> names) {
        this.names = names;
        return (J) this;
    }

    /**
     * Set custom data class.
     * <p>
     * If this option is specified, the element g for the data has an additional class that has the prefix c3-target- (e.g. c3-target-additional-data1-class).
     *
     * @return
     */
    public Map<C3DataColumnHeader, String> getClasses() {
        if (classes == null) {
            classes = new HashMap<>();
        }
        return classes;
    }

    /**
     * Set custom data class.
     * <p>
     * If this option is specified, the element g for the data has an additional class that has the prefix c3-target- (e.g. c3-target-additional-data1-class).
     *
     * @param classes
     */
    @SuppressWarnings("unchecked")
    public J setClasses(Map<C3DataColumnHeader, String> classes) {
        this.classes = classes;
        return (J) this;
    }

    /**
     * Sets the columns that are grouped together for the stacked effect
     *
     * @return
     */
    public List<List<C3DataColumnHeader>> getGroups() {
        if (groups == null) {
            groups = new ArrayList<>();
        }
        return groups;
    }

    /**
     * Sets the columns that are grouped together for the stacked effect
     *
     * @param groups
     */
    @SuppressWarnings("unchecked")
    public J setGroups(List<List<C3DataColumnHeader>> groups) {
        this.groups = groups;
        return (J) this;
    }

    /**
     * Set y axis the data related to. y and y2 can be used.
     *
     * @return
     */
    public Map<C3DataColumnHeader, C3DataAxesOptions> getAxes() {
        if (axes == null) {
            axes = new HashMap<>();
        }
        return axes;
    }

    /**
     * Set y axis the data related to. y and y2 can be used.
     *
     * @param axes
     */
    @SuppressWarnings("unchecked")
    public J setAxes(Map<C3DataColumnHeader, C3DataAxesOptions> axes) {
        this.axes = axes;
        return (J) this;
    }

    /**
     * Set chart type at once.
     * <p>
     * If this option is specified, the type will be applied to every data. This setting can be overwritten by data.types.
     *
     * @return
     */
    public C3GraphTypeOptions getType() {
        return type;
    }

    /**
     * Set chart type at once.
     * <p>
     * If this option is specified, the type will be applied to every data. This setting can be overwritten by data.types.
     *
     * @param type
     */
    @SuppressWarnings("unchecked")
    public J setType(C3GraphTypeOptions type) {
        this.type = type;
        return (J) this;
    }

    /**
     * Set chart type for each data.
     * <p>
     * This setting overwrites data.type setting.
     *
     * @return
     */
    public Map<C3DataColumnHeader, C3GraphTypeOptions> getTypes() {
        if (types == null) {
            types = new HashMap<>();
        }
        return types;
    }

    /**
     * Set chart type for each data.
     * <p>
     * This setting overwrites data.type setting.
     *
     * @param types
     */
    @SuppressWarnings("unchecked")
    public J setTypes(Map<C3DataColumnHeader, C3GraphTypeOptions> types) {
        this.types = types;
        return (J) this;
    }

    /**
     * Show labels on each data points.
     *
     * @return
     */
    public Boolean getLabels() {
        return labels;
    }

    /**
     * Show labels on each data points.
     *
     * @param labels
     */
    @SuppressWarnings("unchecked")
    public J setLabels(Boolean labels) {
        this.labels = labels;
        return (J) this;
    }

    /**
     * Define the order of the data.
     * <p>
     * This option changes the order of stacking the data and pieces of pie/donut. If null specified, it will be the order the data loaded. If function specified, it will be used
     * to sort the data and
     * it will recieve the data as argument.
     *
     * @return
     */
    public C3DataOrderOptions getOrder() {
        return order;
    }

    /**
     * Define the order of the data.
     * <p>
     * This option changes the order of stacking the data and pieces of pie/donut. If null specified, it will be the order the data loaded. If function specified, it will be used
     * to sort the data and
     * it will recieve the data as argument.
     *
     * @param order
     */
    @SuppressWarnings("unchecked")
    public J setOrder(C3DataOrderOptions order) {
        this.order = order;
        return (J) this;
    }

    /**
     * Define regions for each data.
     * <p>
     * The values must be an array for each data and it should include an object that has start, end, style.
     * If start is not set, the start will be the first data point. If end is not set, the end
     * will be the last data point.
     * <p>
     * Currently this option supports only line chart and dashed style. If this option specified, the line will be dashed only in the regions.
     *
     * @return
     */
    public Map<C3DataColumnHeader, C3RegionOptions> getRegions() {
        return regions;
    }

    /**
     * Define regions for each data.
     * <p>
     * The values must be an array for each data and it should include an object that has start, end, style.
     * If start is not set, the start will be the first data point. If end is not set, the end
     * will be the last data point.
     * <p>
     * Currently this option supports only line chart and dashed style. If this option specified, the line will be dashed only in the regions.
     *
     * @param regions
     */
    @SuppressWarnings("unchecked")
    public J setRegions(Map<C3DataColumnHeader, C3RegionOptions> regions) {
        this.regions = regions;
        return (J) this;
    }

    /**
     * Set color converter function.
     * <p>
     * This option should a function and the specified function receives color (e.g. '#ff0000') and d that has data parameters like id, value, index, etc. And it must return a
     * string that represents
     * color (e.g. '#00ff00').
     *
     * @return
     */
    public JavascriptFunction getColor() {
        return color;
    }

    /**
     * Set color converter function.
     * <p>
     * This option should a function and the specified function receives color (e.g. '#ff0000') and d that has data parameters like id, value, index, etc. And it must return a
     * string that represents
     * color (e.g. '#00ff00').
     *
     * @param color
     */
    @SuppressWarnings("unchecked")
    public J setColor(JavascriptFunction color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Set color for each data.
     *
     * @return
     */
    public Map<C3DataColumnHeader, ColourHex> getColors() {
        if (colors == null) {
            colors = new HashMap<>();
        }
        return colors;
    }

    /**
     * Set color for each data.
     *
     * @param colors
     */
    @SuppressWarnings("unchecked")
    public J setColors(Map<C3DataColumnHeader, ColourHex> colors) {
        this.colors = colors;
        return (J) this;
    }

    /**
     * Hide each data when the chart appears.
     *
     * @return
     */
    public List<C3DataColumnHeader> getHide() {
        if (hide == null) {
            hide = new ArrayList<>();
        }
        return hide;
    }

    /**
     * Hide each data when the chart appears.
     *
     * @param hide
     */
    @SuppressWarnings("unchecked")
    public J setHide(List<C3DataColumnHeader> hide) {
        this.hide = hide;
        return (J) this;
    }

    /**
     * @return
     */
    public C3DataEmptyOptions getEmpty() {
        return empty;
    }

    @SuppressWarnings("unchecked")
    public J setEmpty(C3DataEmptyOptions empty) {
        this.empty = empty;
        return (J) this;
    }

    public C3DataSelectionOptions getSelection() {
        return selection;
    }

    @SuppressWarnings("unchecked")
    public J setSelection(C3DataSelectionOptions selection) {
        this.selection = selection;
        return (J) this;
    }
}
