package com.jwebmp.plugins.c3.options.data;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.c3.series.C3DataColumnHeader;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * An extended ArrayList which will always have the first value as a column header
 *
 * @param <D>
 * 		Any JavascriptPart
 *
 * @author GedMarc
 * @since 09 Mar 2016
 */
public class C3ColumnData<D extends JavaScriptPart<D>> extends ArrayList<D> {

    @JsonIgnore
    private C3DataColumnHeader columnHeader;

    /**
     * A Column Based DataSet
     *
     * @param columnHeader
     */
    public C3ColumnData(C3DataColumnHeader columnHeader) {
        this.columnHeader = columnHeader;
    }

    /**
     * The value C3 receives for {@code data.columns}: an array of columns, where this column is the header followed by its
     * values. The header is always first, wherever it was added, and this list itself is not modified. A column without any
     * values yields an empty array, so that it is left out of the options.
     *
     * @return {@code [[header, value...]]}, or an empty list when there are no values
     */
    @JsonValue
    public List<List<Object>> getJSON() {
        List<Object> column = new ArrayList<>(size() + 1);
        column.add(getColumnHeader());
        for (D value : this) {
            if (value != getColumnHeader()) {
                column.add(value);
            }
        }
        if (column.size() == 1) {
            return List.of();
        }
        return List.of(column);
    }

    /**
     * Returns this associated Column Header Object/
     *
     * @return
     */
    public C3DataColumnHeader getColumnHeader() {
        if (columnHeader == null) {
            columnHeader = new C3DataColumnHeader("Column 1");
        }
        return columnHeader;
    }

    /**
     * Sets the column header
     *
     * @param columnHeader the header
     * @return this column, for fluent calls
     */
    public C3ColumnData<D> setColumnHeader(C3DataColumnHeader columnHeader) {
        this.columnHeader = columnHeader;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof C3ColumnData)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        C3ColumnData<?> that = (C3ColumnData<?>) o;
        return Objects.equals(getColumnHeader(), that.getColumnHeader());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getColumnHeader());
    }
}
