package UI;

import BUS.HoaHongBUS;
import DAO.HoaHongDAO;
import java.text.SimpleDateFormat;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ENTITY.HoaHong;

public class frmHoaHong extends javax.swing.JPanel {
    DefaultTableModel model;
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    public frmHoaHong() {
        initComponents();
        model = (DefaultTableModel) jTable2.getModel();
        // Mã nhân viên nhập tay, không dùng dropdown
        // Enable các trường để có thể nhập ngay
        cbxMaNV.setEnabled(true);
        txtNgay.setEnabled(true);
        txtDoanhThu.setEnabled(true);
        txtTyLeHoaHong.setEnabled(true);
        txtTienHoaHong.setEnabled(true);
        txtGhiChu.setEnabled(true);
        btnThem.setEnabled(true);
        
        // Mặc định hiển thị NV001
        cbxMaNV.setText("NV001");
        
        showHoaHong();
    }
    
    public void showHoaHong() {
        ArrayList<HoaHong> hhList = HoaHongDAO.hoaHongList();
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        Object[] row = new Object[7];
        for (int i = 0; i < hhList.size(); i++) {
            row[0] = hhList.get(i).getMaHoaHong();
            row[1] = hhList.get(i).getMaNV();
            row[2] = hhList.get(i).getNgay();
            row[3] = hhList.get(i).getDoanhThu();
            row[4] = hhList.get(i).getTyLeHoaHong();
            row[5] = hhList.get(i).getTienHoaHong();
            row[6] = hhList.get(i).getGhiChu();
            model.addRow(row);
        }
    }
    
    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblMaHoaHong = new javax.swing.JLabel();
        txtMaHoaHong = new javax.swing.JTextField();
        lblMaNV = new javax.swing.JLabel();
        cbxMaNV = new javax.swing.JTextField();
        lblNgay = new javax.swing.JLabel();
        txtNgay = new com.toedter.calendar.JDateChooser();
        lblDoanhThu = new javax.swing.JLabel();
        txtDoanhThu = new javax.swing.JTextField();
        lblTyLeHoaHong = new javax.swing.JLabel();
        txtTyLeHoaHong = new javax.swing.JTextField();
        lblTienHoaHong = new javax.swing.JLabel();
        txtTienHoaHong = new javax.swing.JTextField();
        lblGhiChu = new javax.swing.JLabel();
        txtGhiChu = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        lblHeader1 = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        jPanel2.setBackground(new java.awt.Color(107, 195, 196));
        jPanel4.setBackground(new java.awt.Color(107, 195, 196));
        jPanel5.setBackground(new java.awt.Color(254, 255, 250));
        jPanel5.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 0, new java.awt.Color(107, 195, 196)));

        jPanel6.setBackground(new java.awt.Color(3, 100, 117));
        lblHeader.setFont(new java.awt.Font("Verdana", 0, 12));
        lblHeader.setForeground(new java.awt.Color(254, 255, 250));
        lblHeader.setText("Thông tin hoa hồng bán hàng");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(lblHeader)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHeader, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
        );

        lblMaHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        lblMaHoaHong.setText("Mã hoa hồng");
        txtMaHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtMaHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        txtMaHoaHong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtMaHoaHong.setEnabled(false);

        lblMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaNV.setForeground(new java.awt.Color(3, 100, 117));
        lblMaNV.setText("Mã nhân viên*");
        cbxMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxMaNV.setForeground(new java.awt.Color(3, 100, 117));
        cbxMaNV.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));

        lblNgay.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgay.setForeground(new java.awt.Color(3, 100, 117));
        lblNgay.setText("Ngày*");
        // Sử dụng ngày hiện tại làm mặc định
        Date currentDate = new Date();
        txtNgay.setDate(currentDate);
        txtNgay.setDateFormatString("yyyy-MM-dd");
        txtNgay.setEnabled(false);

        lblDoanhThu.setFont(new java.awt.Font("Verdana", 0, 14));
        lblDoanhThu.setForeground(new java.awt.Color(3, 100, 117));
        lblDoanhThu.setText("Doanh thu*");
        txtDoanhThu.setFont(new java.awt.Font("Verdana", 0, 14));
        txtDoanhThu.setForeground(new java.awt.Color(3, 100, 117));
        txtDoanhThu.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtDoanhThu.setEnabled(false);
        txtDoanhThu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDoanhThuKeyReleased(evt);
            }
        });

        lblTyLeHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblTyLeHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        lblTyLeHoaHong.setText("Tỷ lệ hoa hồng (%)*");
        txtTyLeHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtTyLeHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        txtTyLeHoaHong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtTyLeHoaHong.setEnabled(false);
        txtTyLeHoaHong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTyLeHoaHongKeyReleased(evt);
            }
        });

        lblTienHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblTienHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        lblTienHoaHong.setText("Tiền hoa hồng");
        txtTienHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtTienHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        txtTienHoaHong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtTienHoaHong.setEnabled(false);

        lblGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        lblGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        lblGhiChu.setText("Ghi chú");
        txtGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        txtGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        txtGhiChu.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtGhiChu.setEnabled(false);

        // Layout simplified
        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaHoaHong)
                        .addGap(18, 18, 18)
                        .addComponent(txtMaHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblMaNV)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblNgay)
                        .addGap(18, 18, 18)
                        .addComponent(txtNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblDoanhThu)
                        .addGap(18, 18, 18)
                        .addComponent(txtDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTyLeHoaHong)
                        .addGap(18, 18, 18)
                        .addComponent(txtTyLeHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTienHoaHong)
                        .addGap(18, 18, 18)
                        .addComponent(txtTienHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblGhiChu)
                        .addGap(18, 18, 18)
                        .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaHoaHong)
                    .addComponent(txtMaHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMaNV)
                    .addComponent(cbxMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgay)
                    .addComponent(txtNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDoanhThu)
                    .addComponent(txtDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTyLeHoaHong)
                    .addComponent(txtTyLeHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTienHoaHong)
                    .addComponent(txtTienHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblGhiChu)
                    .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(254, 255, 250));
        jPanel7.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 1, 1, new java.awt.Color(107, 195, 196)));

        jPanel8.setBackground(new java.awt.Color(3, 100, 117));
        lblHeader1.setFont(new java.awt.Font("Verdana", 0, 12));
        lblHeader1.setForeground(new java.awt.Color(254, 255, 250));
        lblHeader1.setText("Chức năng");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblHeader1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHeader1, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
        );

        btnThem.setBackground(new java.awt.Color(3, 100, 117));
        btnThem.setFont(new java.awt.Font("Verdana", 0, 14));
        btnThem.setForeground(new java.awt.Color(107, 195, 196));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qlnstl/src/add-group.png")));
        btnThem.setText("Thêm");
        btnThem.setBorder(null);
        btnThem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThem.setEnabled(false);
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setBackground(new java.awt.Color(3, 100, 117));
        btnSua.setFont(new java.awt.Font("Verdana", 0, 14));
        btnSua.setForeground(new java.awt.Color(107, 195, 196));
        btnSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qlnstl/src/edit.png")));
        btnSua.setText("Sửa");
        btnSua.setBorder(null);
        btnSua.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSua.setEnabled(false);
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(3, 100, 117));
        btnXoa.setFont(new java.awt.Font("Verdana", 0, 14));
        btnXoa.setForeground(new java.awt.Color(107, 195, 196));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qlnstl/src/remove-user.png")));
        btnXoa.setText("Xoá");
        btnXoa.setBorder(null);
        btnXoa.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnXoa.setEnabled(false);
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnMoi.setBackground(new java.awt.Color(3, 100, 117));
        btnMoi.setFont(new java.awt.Font("Verdana", 0, 14));
        btnMoi.setForeground(new java.awt.Color(107, 195, 196));
        btnMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qlnstl/src/add-group.png")));
        btnMoi.setText("Mới");
        btnMoi.setBorder(null);
        btnMoi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMoiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(173, Short.MAX_VALUE)
                .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(169, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jTable2.setBackground(new java.awt.Color(254, 255, 250));
        jTable2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable2.setFont(new java.awt.Font("Verdana", 0, 14));
        jTable2.setForeground(new java.awt.Color(3, 100, 117));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Mã hoa hồng", "Mã NV", "Ngày", "Doanh thu", "Tỷ lệ (%)", "Tiền hoa hồng", "Ghi chú"}
        ) {
            boolean[] canEdit = new boolean [] {false, false, false, false, false, false, false};
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setGridColor(new java.awt.Color(3, 100, 117));
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane2)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }

    private void txtDoanhThuKeyReleased(java.awt.event.KeyEvent evt) {
        tinhTienHoaHong();
    }

    private void txtTyLeHoaHongKeyReleased(java.awt.event.KeyEvent evt) {
        tinhTienHoaHong();
    }

    private void tinhTienHoaHong() {
        try {
            if (!txtDoanhThu.getText().trim().equals("") && !txtTyLeHoaHong.getText().trim().equals("")) {
                double doanhThu = Double.parseDouble(txtDoanhThu.getText().trim());
                double tyLe = Double.parseDouble(txtTyLeHoaHong.getText().trim());
                double tienHoaHong = doanhThu * tyLe / 100;
                txtTienHoaHong.setText(String.format("%.0f", tienHoaHong));
            }
        } catch (Exception e) {
            // Ignore
        }
    }

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn nhân viên");
        } else if (txtNgay.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn ngày");
        } else if (txtDoanhThu.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Doanh thu không được để trống");
        } else if (txtTyLeHoaHong.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Tỷ lệ hoa hồng không được để trống");
        } else {
            String maNV = cbxMaNV.getText().trim();
            String ngay = dateFormat.format(txtNgay.getDate());
            if (!isMaNVExists(maNV)) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
                return;
            }
            String doanhThu = txtDoanhThu.getText().trim();
            String tyLeHoaHong = txtTyLeHoaHong.getText().trim();
            String tienHoaHong = txtTienHoaHong.getText().trim();
            String ghiChu = txtGhiChu.getText().trim();
            
            HoaHongBUS.Them(txtMaHoaHong.getText(), maNV, ngay, doanhThu, tyLeHoaHong, tienHoaHong, ghiChu);
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showHoaHong();
        }
    }

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty() || txtNgay.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn nhân viên và ngày");
        } else if (txtDoanhThu.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Doanh thu không được để trống");
        } else if (txtTyLeHoaHong.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Tỷ lệ hoa hồng không được để trống");
        } else {
            String maNV = cbxMaNV.getText().trim();
            String ngay = dateFormat.format(txtNgay.getDate());
            if (!isMaNVExists(maNV)) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
                return;
            }
            String doanhThu = txtDoanhThu.getText().trim();
            String tyLeHoaHong = txtTyLeHoaHong.getText().trim();
            String tienHoaHong = txtTienHoaHong.getText().trim();
            String ghiChu = txtGhiChu.getText().trim();
            
            HoaHongBUS.Sua(maNV, ngay, doanhThu, tyLeHoaHong, tienHoaHong, ghiChu, txtMaHoaHong.getText());
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showHoaHong();
        }
    }

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn xóa hoa hồng này?", 
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            HoaHongBUS.Xoa(txtMaHoaHong.getText());
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showHoaHong();
            btnMoiActionPerformed(null);
        }
    }

    private void btnMoiActionPerformed(java.awt.event.ActionEvent evt) {
        cbxMaNV.setEnabled(true);
        txtNgay.setEnabled(true);
        txtDoanhThu.setEnabled(true);
        txtTyLeHoaHong.setEnabled(true);
        txtGhiChu.setEnabled(true);
        btnThem.setEnabled(true);
        btnXoa.setEnabled(false);
        btnSua.setEnabled(false);
        
        try {
            java.sql.Connection conn = java.sql.DriverManager.getConnection(
                "jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456");
            java.sql.PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*)+1 AS SL FROM TblHoaHong");
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String rnno = rs.getString("SL");
                txtMaHoaHong.setText("HH" + String.format("%03d", Integer.parseInt(rnno)));
            } else {
                txtMaHoaHong.setText("HH001");
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
        
        // Sử dụng ngày hiện tại làm mặc định
        Date currentDate = new Date();
        txtNgay.setDate(currentDate);
        txtNgay.setDateFormatString("yyyy-MM-dd");
        
        // Tự động tăng mã nhân viên kế tiếp (giống mã hoa hồng)
        String nextMaNV = getNextMaNV("");
        cbxMaNV.setText(nextMaNV != null ? nextMaNV : "NV001");
        
        txtDoanhThu.setText("");
        txtTyLeHoaHong.setText("");
        txtTienHoaHong.setText("");
        txtGhiChu.setText("");
    }

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {
        cbxMaNV.setEnabled(true);
        txtNgay.setEnabled(true);
        txtDoanhThu.setEnabled(true);
        txtTyLeHoaHong.setEnabled(true);
        txtGhiChu.setEnabled(true);
        btnThem.setEnabled(true);
        btnXoa.setEnabled(true);
        btnSua.setEnabled(true);

        int i = jTable2.getSelectedRow();
        try {
            txtMaHoaHong.setText(model.getValueAt(i, 0).toString());
            cbxMaNV.setText(model.getValueAt(i, 1).toString());
            
            String ngayStr = model.getValueAt(i, 2).toString();
            Date ngay = dateFormat.parse(ngayStr);
            txtNgay.setDate(ngay);
            
            txtDoanhThu.setText(model.getValueAt(i, 3).toString());
            txtTyLeHoaHong.setText(model.getValueAt(i, 4).toString());
            txtTienHoaHong.setText(model.getValueAt(i, 5).toString());
            txtGhiChu.setText(model.getValueAt(i, 6).toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
    }

    private String getNextMaNV(String currentMaNV) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456");
                 PreparedStatement ps = conn.prepareStatement(
                         "SELECT TOP 1 MaNV FROM TblNhanVien WHERE MaNV LIKE 'NV%' " +
                         "ORDER BY CAST(SUBSTRING(MaNV, 3, LEN(MaNV)) AS INT) DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String lastMaNV = rs.getString("MaNV").trim();  // Loại bỏ khoảng trắng
                        // Tách phần số từ mã (ví dụ: NV005 -> 005)
                        String numPart = lastMaNV.substring(2).trim();
                        int nextNum = Integer.parseInt(numPart) + 1;
                        // Format lại thành NV001, NV002...
                        return "NV" + String.format("%03d", nextNum);
                    } else {
                        // Nếu chưa có mã nào, bắt đầu từ NV001
                        return "NV001";
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tạo mã nhân viên: " + e.getMessage());
        }
        return "NV001";
    }

    private boolean isMaNVExists(String maNV) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;databaseName=QLNS_CuaHang;username=sa;password=123456");
                 PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) AS SL FROM TblNhanVien WHERE MaNV=?")) {
                ps.setString(1, maNV);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("SL") > 0;
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
        }
        return false;
    }

    private javax.swing.JButton btnMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JTextField cbxMaNV;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblDoanhThu;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblHeader1;
    private javax.swing.JLabel lblMaHoaHong;
    private javax.swing.JLabel lblMaNV;
    private javax.swing.JLabel lblNgay;
    private javax.swing.JLabel lblTienHoaHong;
    private javax.swing.JLabel lblTyLeHoaHong;
    private javax.swing.JTextField txtDoanhThu;
    private javax.swing.JTextField txtGhiChu;
    private javax.swing.JTextField txtMaHoaHong;
    private com.toedter.calendar.JDateChooser txtNgay;
    private javax.swing.JTextField txtTienHoaHong;
    private javax.swing.JTextField txtTyLeHoaHong;
}

