package models;

import datastructures.*;
import utils.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Physician {
    private String fullName;
    private String phone;
    private String ssnId;
    private int physicians_id;



    // Constructor
    public Physician(String fullName, String phone, String ssnId)  {
        this.fullName = fullName;
        this.phone = phone;
        this.ssnId = ssnId;
    }

    public Physician(String fullName, String phone, String ssnId, int physicians_id) throws SQLException {
        this.fullName = fullName;
        this.physicians_id = physicians_id;
        this.ssnId = ssnId;
        this.phone = phone;
    }


    public static boolean isSsnIdExist(ArrayList<Physician> physiciansList, Physician physician) {
        for (Physician physician1 : physiciansList) {
            if (physician1.getSsnId().equals(physician.getSsnId())) {
                return true; // ssnId exists in the list
            }
        }
        return false; // ssnId does not exist
    }
    public static String addPhysician(Connection conn, Physician physician, ArrayList<Physician> physiciansList) {
        // التحقق مما إذا كان ssnId موجودًا في القائمة
        boolean flag = isSsnIdExist(physiciansList, physician);

        if (flag) {
            // إذا كان ssnId موجودًا، نعيد رسالة توضح ذلك
            return "The ssn_id is already used.";
        }

        // استعلام لإضافة الطبيب إلى قاعدة البيانات
        String query = "INSERT INTO physicians (full_name, phone, ssn_id) VALUES (?, ?, ?)";
        try (
                PreparedStatement pstmt = conn.prepareStatement(query);
        ) {
            pstmt.setString(1, physician.getFullName());
            pstmt.setString(2, physician.getPhone());
            pstmt.setString(3, physician.getSsnId());
            pstmt.executeUpdate();

            physiciansList.clear();
            physiciansList.addAll(Physician.getPhysiciansFromDB(conn));

            return "Physician " + physician.getFullName() + " added to the database.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while adding physician.";
        }
    }
    public static Physician getPhysician(List<Physician> physicianList, String ssnId) {
        for (Physician physician : physicianList) {
            if (physician.ssnId .equals(ssnId)) {
                return physician;
            }
        }
        return null; // Not found
    }

    public static String deletePhysician(Connection conn, ArrayList<Physician> physicianList, String ssnId) {
        // البحث عن الطبيب في القائمة قبل محاولة الحذف
        Physician physicianToDelete = getPhysician(physicianList, ssnId);

        if (physicianToDelete == null) {
            return "Physician not found in the list.";  // الطبيب غير موجود في القائمة
        }

        // حذف الطبيب من قاعدة البيانات
        String deleteQuery = "DELETE FROM physicians WHERE ssn_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
            pstmt.setString(1, ssnId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // إذا تم الحذف بنجاح من قاعدة البيانات، نحذف من ArrayList
                physicianList.remove(physicianToDelete);  // إزالة الطبيب من القائمة
                return "Physician " + ssnId + " deleted from both database and list.";
            } else {
                return "Physician not found in the database.";  // الطبيب غير موجود في قاعدة البيانات
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while deleting physician.";  // في حال حدوث خطأ
        }
    }


    public static ArrayList<Physician> getPhysiciansFromDB(Connection conn) {
        ArrayList<Physician> physicians = new ArrayList<>();

        // استعلام SQL لجلب البيانات
        String query = "SELECT full_name, phone, ssn_id,physician_id FROM physicians";

        try (
                PreparedStatement pstmt = conn.prepareStatement(query);
                ResultSet rs = pstmt.executeQuery()
        ) {
            // قراءة النتائج وإضافتها إلى القائمة
            while (rs.next()) {
                String fullName = rs.getString("full_name");
                String phone = rs.getString("phone");
                String ssnId = rs.getString("ssn_id");
                int physicians_id = rs.getInt("physician_id");

                // إنشاء كائن Physician
                Physician physician = new Physician(fullName, phone, ssnId, physicians_id); // إضافة physicians_id إلى الكائن

                // إضافة الطبيب إلى القائمة
                physicians.add(physician);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return physicians;
    }

    // Getters for the attributes (for demonstration)
    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public int getPhysicians_id() {
        return physicians_id;
    }

    public void setPhysicians_id(int physicians_id) {
        this.physicians_id = physicians_id;
    }

    public String getSsnId() {
        return ssnId;

    }

    @Override
    public String toString() {
        return "Physician ID: " + physicians_id + ", Name: " + fullName + ", Phone: " + phone + ", SSN: " + ssnId;
    }




}
