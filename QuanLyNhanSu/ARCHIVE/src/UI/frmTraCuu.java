package UI;

import DAO.NhanVienCuaHangDAO;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ENTITY.NhanVienCuaHang;

public class frmTraCuu extends javax.swing.JPanel {

    DefaultTableModel model;
    private Connection conn;

    /**
     * Creates new form frmTraCuu
     */
    public frmTraCuu() {
        initComponents();
        showNS();
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(dim.width / 2 - this.getSize().width / 2, dim.height / 2 - this.getSize().height / 2);
        model = (DefaultTableModel) jTable1.getModel();
        radId.setSelected(true); // Mặc định chọn tìm theo mã nhân viên
    }

    public void showNS() {
        ArrayList<NhanVienCuaHang> nvList = NhanVienCuaHangDAO.nvList();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        Object[] row = new Object[13];
        for (int i = 0; i < nvList.size(); i++) {
            row[0] = nvList.get(i).getMaCuaHang();
            row[1] = nvList.get(i).getMaBoPhan();
            row[2] = nvList.get(i).getMaNV();
            row[3] = nvList.get(i).getHoTen();
            row[4] = nvList.get(i).getNgaySinh();
            row[5] = nvList.get(i).getGioiTinh();
            row[6] = nvList.get(i).getCMND();
            row[7] = nvList.get(i).getNgayCap();
            row[8] = nvList.get(i).getNoiCap();
            row[9] = nvList.get(i).getChucVu();
            row[10] = nvList.get(i).getLoaiHD();
            row[11] = nvList.get(i).getNgayKy();
            row[12] = nvList.get(i).getNgayHetHan();
            model.addRow(row);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel4 = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        radId = new javax.swing.JRadioButton();
        radName = new javax.swing.JRadioButton();
        radChucVu = new javax.swing.JRadioButton();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();

        setPreferredSize(new java.awt.Dimension(954, 551));

        jPanel4.setBackground(new java.awt.Color(254, 255, 250));

        lblSearch.setBackground(new java.awt.Color(3, 100, 117));
        lblSearch.setFont(new java.awt.Font("Verdana", 1, 20)); // NOI18N
        lblSearch.setForeground(new java.awt.Color(3, 100, 117));
        lblSearch.setText("Tìm kiếm");

        txtSearch.setBackground(new java.awt.Color(254, 255, 250));
        txtSearch.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(204, 204, 204));
        txtSearch.setText("Nhập từ khóa...");
        txtSearch.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(107, 195, 196)));
        txtSearch.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtSearchFocusGained(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        radId.setBackground(new java.awt.Color(254, 255, 250));
        buttonGroup1.add(radId);
        radId.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        radId.setForeground(new java.awt.Color(3, 100, 117));
        radId.setText("Mã nhân viên");

        radName.setBackground(new java.awt.Color(254, 255, 250));
        buttonGroup1.add(radName);
        radName.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        radName.setForeground(new java.awt.Color(3, 100, 117));
        radName.setText("Tên nhân viên");

        radChucVu.setBackground(new java.awt.Color(254, 255, 250));
        buttonGroup1.add(radChucVu);
        radChucVu.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        radChucVu.setForeground(new java.awt.Color(3, 100, 117));
        radChucVu.setText("Chức vụ");

        jButton1.setBackground(new java.awt.Color(254, 255, 250));
        jButton1.setFont(new java.awt.Font("Trebuchet MS", 0, 20)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qlnstl/src/magnifier.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jTable1.setBackground(new java.awt.Color(254, 255, 250));
        jTable1.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jTable1.setForeground(new java.awt.Color(3, 100, 117));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã CH", "Mã BP", "Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "CMND", "Ngày cấp", "Nơi cấp", "Chức vụ", "Loại HĐ", "Ngày ký", "Ngày hết hạn"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setGridColor(new java.awt.Color(3, 100, 117));
        jTable1.setSelectionBackground(new java.awt.Color(3, 100, 117));
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);

        jSeparator1.setForeground(new java.awt.Color(3, 100, 117));
        jSeparator1.setBorder(new javax.swing.border.MatteBorder(null));
        jSeparator1.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(231, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(radId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(radName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(radChucVu))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(lblSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jButton1)))
                .addContainerGap(220, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(64, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSearch)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(radId)
                    .addComponent(radName)
                    .addComponent(radChucVu))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }

    private void txtSearchFocusGained(java.awt.event.FocusEvent evt) {
        if (txtSearch.getText().trim().toLowerCase().equals("nhập từ khóa...")) {
            txtSearch.setText("");
            txtSearch.setForeground(new Color(3, 100, 117));
            txtSearch.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        }
    }

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {
        String search = txtSearch.getText().toLowerCase().trim();
        
        if (search.equals("") || search.equals("nhập từ khóa...")) {
            showNS();
            return;
        }

            try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;" + "username=sa;password=123456");
            
            PreparedStatement ps = null;
                if (radId.isSelected()) {
                ps = conn.prepareStatement("SELECT MaCuaHang, MaBoPhan, MaNV, HoTen, NgaySinh, GioiTinh, CMND, "
                        + "NgayCap, NoiCap, ChucVu, LoaiHD, NgayKy, NgayHetHan FROM TblNhanVien WHERE MaNV LIKE ?");
                    ps.setString(1, "%" + search + "%");
                } else if (radName.isSelected()) {
                ps = conn.prepareStatement("SELECT MaCuaHang, MaBoPhan, MaNV, HoTen, NgaySinh, GioiTinh, CMND, "
                        + "NgayCap, NoiCap, ChucVu, LoaiHD, NgayKy, NgayHetHan FROM TblNhanVien WHERE HoTen LIKE ?");
                    ps.setString(1, "%" + search + "%");
            } else if (radChucVu.isSelected()) {
                ps = conn.prepareStatement("SELECT MaCuaHang, MaBoPhan, MaNV, HoTen, NgaySinh, GioiTinh, CMND, "
                        + "NgayCap, NoiCap, ChucVu, LoaiHD, NgayKy, NgayHetHan FROM TblNhanVien WHERE ChucVu LIKE ?");
                    ps.setString(1, "%" + search + "%");
            }
            
            if (ps != null) {
                    ResultSet rs = ps.executeQuery();
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                model.setRowCount(0);
                Object[] row = new Object[13];
                while (rs.next()) {
                    row[0] = rs.getString("MaCuaHang");
                    row[1] = rs.getString("MaBoPhan");
                    row[2] = rs.getString("MaNV");
                    row[3] = rs.getString("HoTen");
                    row[4] = rs.getString("NgaySinh");
                    row[5] = rs.getString("GioiTinh");
                    row[6] = rs.getString("CMND");
                    row[7] = rs.getString("NgayCap");
                    row[8] = rs.getString("NoiCap");
                    row[9] = rs.getString("ChucVu");
                    row[10] = rs.getString("LoaiHD");
                    row[11] = rs.getString("NgayKy");
                    row[12] = rs.getString("NgayHetHan");
                    model.addRow(row);
                }
                    ps.close();
                }
            } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi tìm kiếm: " + e.getMessage());
            }
        }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        txtSearchKeyReleased(null);
    }

    // Variables declaration - do not modify
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JRadioButton radChucVu;
    private javax.swing.JRadioButton radId;
    private javax.swing.JRadioButton radName;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration
}
