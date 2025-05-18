package dataAcessLayer;

import java.beans.Introspector;
import java.lang.reflect.*;
import java.sql.*;
import java.util.*;

public class AbstractDAO<T> {
    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/warehouse", "root", "root");
    }

    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + type.getSimpleName().toLowerCase();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                T instance = type.getDeclaredConstructor().newInstance();
                for (Field field : type.getDeclaredFields()) {
                    Object value = rs.getObject(field.getName());
                    String methodName = "set" + field.getName().substring(0,1).toUpperCase() + field.getName().substring(1);
                    Method setter = type.getMethod(methodName, field.getType());
                    setter.invoke(instance, value);
                }
                list.add(instance);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(T t) {
        try (Connection conn = getConnection()) {
            StringBuilder fields = new StringBuilder();
            StringBuilder values = new StringBuilder();
            for (Field f : type.getDeclaredFields()) {
                if (!f.getName().equals("id")) {
                    fields.append(f.getName()).append(",");
                    values.append("?,");
                }
            }
            String query = "INSERT INTO " + type.getSimpleName().toLowerCase() +
                    " (" + fields.substring(0, fields.length()-1) + ") VALUES (" +
                    values.substring(0, values.length()-1) + ")";
            PreparedStatement stmt = conn.prepareStatement(query);
            int index = 1;
            for (Field f : type.getDeclaredFields()) {
                if (!f.getName().equals("id")) {
                    f.setAccessible(true);
                    stmt.setObject(index++, f.get(t));
                }
            }
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String query = "DELETE FROM " + type.getSimpleName().toLowerCase() + " WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(T t, int id) {
        try (Connection conn = getConnection()) {
            StringBuilder updates = new StringBuilder();
            for (Field f : type.getDeclaredFields()) {
                if (!f.getName().equals("id")) {
                    updates.append(f.getName()).append("=?,");
                }
            }

            String query = "UPDATE " + type.getSimpleName().toLowerCase() +
                    " SET " + updates.substring(0, updates.length() - 1) + " WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(query);

            int index = 1;
            for (Field f : type.getDeclaredFields()) {
                if (!f.getName().equals("id")) {
                    f.setAccessible(true);
                    stmt.setObject(index++, f.get(t));
                }
            }
            stmt.setInt(index, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
