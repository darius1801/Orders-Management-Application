package presentation;

import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;

public class AbstractClass<T> {
    public DefaultTableModel generateTable(List<T> objects) {
        if (objects == null || objects.isEmpty())
            return new DefaultTableModel();

        Class<?> clazz = objects.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();

        String[] columnNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            columnNames[i] = fields[i].getName();
        }

        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        for (T obj : objects) {
            Object[] rowData = new Object[fields.length];
            for (int i = 0; i < fields.length; i++) {
                try {
                    fields[i].setAccessible(true);
                    rowData[i] = fields[i].get(obj);
                } catch (IllegalAccessException e) {
                    rowData[i] = "N/A";
                }
            }
            model.addRow(rowData);
        }

        return model;
    }
}
