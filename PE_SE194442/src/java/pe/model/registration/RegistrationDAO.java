/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model.registration;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.utils.DbUtils;

/**
 *
 * @author tandu
 */
public class RegistrationDAO implements Serializable {

    public RegistrationDTO checkLogin(String username, String password)
            throws SQLException, ClassNotFoundException {
//    public boolean checkLogin(String username, String password)
//            throws SQLException, ClassNotFoundException {
//      boolean result = false;    
        RegistrationDTO result = null;
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "Select lastname, isAdmin "
                        + "From Registration "
                        + "Where username=? " //ở vị trí số 1
                        + "And password=?"; // ở vị trí số 2
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                stm.setString(2, password);
                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                if (rs.next()) {
//                    result = true;
                  String fullName = rs.getString("lastname");
                  boolean role = rs.getBoolean("isAdmin");
                    
                    result = new RegistrationDTO(username, null, fullName, role);
                }
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }
        return result;
    }
    private List<RegistrationDTO> accounts;

    public List<RegistrationDTO> getAccounts() {
        return accounts;
    }

    public void searchLastname(String searchValue) throws SQLException, ClassNotFoundException {
        this.accounts = new ArrayList<>();
        Connection con = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        
        //1. Model sẽ tải thực hiện kết nối database

        try {
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Tạo câu lệnh SQL String(là câu lệnh tĩnh)
                String sql = "SELECT username, password, lastname, isAdmin "
                        + "FROM Registration "
                        + "WHERE lastname LIKE ?";
                //3. Tạo ra Statement object
                stm = con.prepareStatement(sql);
                stm.setString(1, "%" + searchValue + "%");

                //4. Execute Query
                rs = stm.executeQuery();
                //5. Xử lí kết quả <=> 16
                while (rs.next()) {
                    // 5.1 : Model get data from Result Set
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String fullname = rs.getString("lastname");
                    boolean role = rs.getBoolean("isAdmin");
                    //5.2 Model sẽ sets data vào DTO Object
                    RegistrationDTO dto = new RegistrationDTO(username, password, fullname, role);
                    if (this.accounts == null) {
                        this.accounts = new ArrayList<>();
                    }
                    this.accounts.add(dto);

                } // end traverse aech rows of table 
            }//connection is avaiable
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
            if (rs != null) {
                rs.close();
            }
        }

    }

    public boolean deleteAccount(String username)
            throws SQLException, ClassNotFoundException {
        //viet 1 phuong thuc la chi co mot input dau vao va 1 output dau ra
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;

        try {
            //1.MD thuc hien ket noi DB(Buoc 14 trong so do)            
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Create SQL string (b15)
                //1. Moi menh de chi duoc viet tren 1 dong
                //2. Truoc khi xuong dong phai chen 1 ki tu khoang trang
                //3. Han che su dung ki tu "*"
                String sql = "Delete From Registration "
                        + "Where username = ?";
                //3. Tao ra Statement object(nap cau lenh sql vao trong bo nho)(b15)
                stm = con.prepareStatement(sql);
                stm.setString(1, username);
                //4. Excute Query(b15)
                int effectedRows = stm.executeUpdate();
                //5. Xu li ket qua(b16,b17)
                if (effectedRows > 0) {
                    result = true;
                }
            } // connection is available(la co san)
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
        }
        return result;
    }

    public boolean createAccount(RegistrationDTO account)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;

        try {
            //1.MD thuc hien ket noi DB(Buoc 14 trong so do)            
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Create SQL string (b15)
                //1. Moi menh de chi duoc viet tren 1 dong
                //2. Truoc khi xuong dong phai chen 1 ki tu khoang trang
                //3. Han che su dung ki tu "*"
                String sql = "Insert Into Registration ("
                        + "username, password, lastname, isAdmin"
                        + ") values("
                        + "?, ?, ?, ?"
                        + ")";
                //3. Tao ra Statement object(nap cau lenh sql vao trong bo nho)(b15)
                stm = con.prepareStatement(sql);
                stm.setString(1, account.getUsername());
                stm.setString(2, account.getPassword());
                stm.setString(3, account.getFullName());
                stm.setBoolean(4, account.isRole());
                //4. Excute Query(b15)
                int effectedRows = stm.executeUpdate();
                //5. Xu li ket qua(b16,b17)
                if (effectedRows > 0) {
                    result = true;
                }
            } // connection is available(la co san)
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
        }
        return result;
    }

    public boolean updateAccount(String username, String password, boolean role)
            throws SQLException, ClassNotFoundException {
        boolean result = false;
        Connection con = null;
        PreparedStatement stm = null;

        try {
            //1.MD thuc hien ket noi DB(Buoc 14 trong so do)            
            con = DbUtils.getConnection();
            if (con != null) {
                //2. Create SQL string (b15)
                //1. Moi menh de chi duoc viet tren 1 dong
                //2. Truoc khi xuong dong phai chen 1 ki tu khoang trang
                //3. Han che su dung ki tu "*"
                String sql = "Update Registration "
                        + "Set password = ?, isAdmin = ? "
                        + "Where username = ?"; // them 1 dong du lieu vao table registration
                //3. Tao ra Statement object(nap cau lenh sql vao trong bo nho)(b15)
                stm = con.prepareStatement(sql);
                stm.setString(1, password);
                stm.setBoolean(2, role);
                stm.setString(3, username);
                //4. Excute Query(b15)
                int effectedRows = stm.executeUpdate();
                //5. Xu li ket qua(b16,b17)
                if (effectedRows > 0) {
                    result = true;
                }
            } // connection is available(la co san)
        } finally {
            if (stm != null) {
                stm.close();
            }
            if (con != null) {
                con.close();
            }
        }
        return result;
    }
}
