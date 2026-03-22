package UI;

import BUS.LuongThangCuaHangBUS;
import BUS.BangLuongCuaHangBUS;
import DAO.LuongThangCuaHangDAO;
import java.text.SimpleDateFormat;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ENTITY.LuongThangCuaHang;

public class frmLuongThang extends javax.swing.JPanel {
    DefaultTableModel model;
    
    public frmLuongThang() {
        initComponents();
        model = (DefaultTableModel) jTable2.getModel();
        // Mã nhân viên nhập tay, không dùng dropdown
        LuongThangCuaHangBUS.getCBMaLuong(cbxMaLuong);
        // Enable combobox Mã nhân viên để có thể chọn ngay
        cbxMaNV.setEnabled(true);
        cbxMaLuong.setEnabled(true);
        
        showLuongThang();
        
        // Mặc định hiển thị NV001
        cbxMaNV.setText("NV001");
        
        if (cbxMaLuong.getItemCount() > 0) {
            cbxMaLuong.setSelectedIndex(0);
        }
    }
    
    public void showLuongThang() {
        ArrayList<LuongThangCuaHang> ltList = LuongThangCuaHangDAO.luongThangList();
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        Object[] row = new Object[14];
        for (int i = 0; i < ltList.size(); i++) {
            row[0] = ltList.get(i).getMaNV();
            row[1] = ltList.get(i).getThang();
            row[2] = ltList.get(i).getNam();
            row[3] = ltList.get(i).getMaLuong();
            row[4] = ltList.get(i).getLuongCoBan();
            row[5] = ltList.get(i).getSoNgayCong();
            row[6] = ltList.get(i).getSoNgayNghi();
            row[7] = ltList.get(i).getSoGioTangCa();
            row[8] = ltList.get(i).getTienTangCa();
            row[9] = ltList.get(i).getPhuCap();
            row[10] = ltList.get(i).getHoaHong();
            row[11] = ltList.get(i).getKhauTru();
            row[12] = ltList.get(i).getTongLuong();
            row[13] = ltList.get(i).getGhiChu();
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
        lblMaNV = new javax.swing.JLabel();
        cbxMaNV = new javax.swing.JTextField();
        lblThang = new javax.swing.JLabel();
        txtThang = new javax.swing.JTextField();
        lblNam = new javax.swing.JLabel();
        txtNam = new javax.swing.JTextField();
        lblMaLuong = new javax.swing.JLabel();
        cbxMaLuong = new javax.swing.JComboBox<>();
        lblLuongCoBan = new javax.swing.JLabel();
        txtLuongCoBan = new javax.swing.JTextField();
        lblSoNgayCong = new javax.swing.JLabel();
        txtSoNgayCong = new javax.swing.JTextField();
        lblSoNgayNghi = new javax.swing.JLabel();
        txtSoNgayNghi = new javax.swing.JTextField();
        lblSoGioTangCa = new javax.swing.JLabel();
        txtSoGioTangCa = new javax.swing.JTextField();
        lblTienTangCa = new javax.swing.JLabel();
        txtTienTangCa = new javax.swing.JTextField();
        lblPhuCap = new javax.swing.JLabel();
        txtPhuCap = new javax.swing.JTextField();
        lblHoaHong = new javax.swing.JLabel();
        txtHoaHong = new javax.swing.JTextField();
        lblKhauTru = new javax.swing.JLabel();
        txtKhauTru = new javax.swing.JTextField();
        lblTongLuong = new javax.swing.JLabel();
        txtTongLuong = new javax.swing.JTextField();
        lblGhiChu = new javax.swing.JLabel();
        txtGhiChu = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        lblHeader1 = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        btnTinhToan = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        jPanel2.setBackground(new java.awt.Color(107, 195, 196));
        jPanel4.setBackground(new java.awt.Color(107, 195, 196));
        jPanel5.setBackground(new java.awt.Color(254, 255, 250));
        jPanel5.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 0, new java.awt.Color(107, 195, 196)));

        jPanel6.setBackground(new java.awt.Color(3, 100, 117));
        lblHeader.setFont(new java.awt.Font("Verdana", 0, 12));
        lblHeader.setForeground(new java.awt.Color(254, 255, 250));
        lblHeader.setText("Tính lương tháng cho nhân viên");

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

        // Tạo các label và text field (simplified layout)
        lblMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaNV.setForeground(new java.awt.Color(3, 100, 117));
        lblMaNV.setText("Mã nhân viên*");
        cbxMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxMaNV.setForeground(new java.awt.Color(3, 100, 117));
        cbxMaNV.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));

        lblThang.setFont(new java.awt.Font("Verdana", 0, 14));
        lblThang.setForeground(new java.awt.Color(3, 100, 117));
        lblThang.setText("Tháng* (1-12)");
        txtThang.setFont(new java.awt.Font("Verdana", 0, 14));
        txtThang.setForeground(new java.awt.Color(3, 100, 117));
        txtThang.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));

        lblNam.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNam.setForeground(new java.awt.Color(3, 100, 117));
        lblNam.setText("Năm*");
        txtNam.setFont(new java.awt.Font("Verdana", 0, 14));
        txtNam.setForeground(new java.awt.Color(3, 100, 117));
        txtNam.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtNam.setMinimumSize(new java.awt.Dimension(3, 26));
        txtNam.setPreferredSize(new java.awt.Dimension(3, 26));

        lblMaLuong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaLuong.setForeground(new java.awt.Color(3, 100, 117));
        lblMaLuong.setText("Mã lương*");
        cbxMaLuong.setBackground(new java.awt.Color(107, 195, 196));
        cbxMaLuong.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxMaLuong.setForeground(new java.awt.Color(3, 100, 117));
        cbxMaLuong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxMaLuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxMaLuongActionPerformed(evt);
            }
        });

        lblLuongCoBan.setFont(new java.awt.Font("Verdana", 0, 14));
        lblLuongCoBan.setForeground(new java.awt.Color(3, 100, 117));
        lblLuongCoBan.setText("Lương cơ bản");
        txtLuongCoBan.setFont(new java.awt.Font("Verdana", 0, 14));
        txtLuongCoBan.setForeground(new java.awt.Color(3, 100, 117));
        txtLuongCoBan.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtLuongCoBan.setEnabled(true);
        txtLuongCoBan.setMinimumSize(new java.awt.Dimension(3, 26));
        txtLuongCoBan.setPreferredSize(new java.awt.Dimension(3, 26));
        txtLuongCoBan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tinhTongLuong();
            }
        });

        lblSoNgayCong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblSoNgayCong.setForeground(new java.awt.Color(3, 100, 117));
        lblSoNgayCong.setText("Số ngày công");
        txtSoNgayCong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtSoNgayCong.setForeground(new java.awt.Color(3, 100, 117));
        txtSoNgayCong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtSoNgayCong.setEnabled(false);
        txtSoNgayCong.setMinimumSize(new java.awt.Dimension(3, 26));
        txtSoNgayCong.setPreferredSize(new java.awt.Dimension(3, 26));

        lblSoNgayNghi.setFont(new java.awt.Font("Verdana", 0, 14));
        lblSoNgayNghi.setForeground(new java.awt.Color(3, 100, 117));
        lblSoNgayNghi.setText("Số ngày nghỉ");
        txtSoNgayNghi.setFont(new java.awt.Font("Verdana", 0, 14));
        txtSoNgayNghi.setForeground(new java.awt.Color(3, 100, 117));
        txtSoNgayNghi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtSoNgayNghi.setEnabled(false);
        txtSoNgayNghi.setMinimumSize(new java.awt.Dimension(3, 26));
        txtSoNgayNghi.setPreferredSize(new java.awt.Dimension(3, 26));

        lblSoGioTangCa.setFont(new java.awt.Font("Verdana", 0, 14));
        lblSoGioTangCa.setForeground(new java.awt.Color(3, 100, 117));
        lblSoGioTangCa.setText("Số giờ tăng ca");
        txtSoGioTangCa.setFont(new java.awt.Font("Verdana", 0, 14));
        txtSoGioTangCa.setForeground(new java.awt.Color(3, 100, 117));
        txtSoGioTangCa.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtSoGioTangCa.setEnabled(false);
        txtSoGioTangCa.setMinimumSize(new java.awt.Dimension(3, 26));
        txtSoGioTangCa.setPreferredSize(new java.awt.Dimension(3, 26));

        lblTienTangCa.setFont(new java.awt.Font("Verdana", 0, 14));
        lblTienTangCa.setForeground(new java.awt.Color(3, 100, 117));
        lblTienTangCa.setText("Tiền tăng ca");
        txtTienTangCa.setFont(new java.awt.Font("Verdana", 0, 14));
        txtTienTangCa.setForeground(new java.awt.Color(3, 100, 117));
        txtTienTangCa.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtTienTangCa.setEnabled(false);
        txtTienTangCa.setMinimumSize(new java.awt.Dimension(3, 26));
        txtTienTangCa.setPreferredSize(new java.awt.Dimension(3, 26));
        txtTienTangCa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tinhTongLuong();
            }
        });

        lblPhuCap.setFont(new java.awt.Font("Verdana", 0, 14));
        lblPhuCap.setForeground(new java.awt.Color(3, 100, 117));
        lblPhuCap.setText("Phụ cấp");
        txtPhuCap.setFont(new java.awt.Font("Verdana", 0, 14));
        txtPhuCap.setForeground(new java.awt.Color(3, 100, 117));
        txtPhuCap.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtPhuCap.setEnabled(true);
        txtPhuCap.setMinimumSize(new java.awt.Dimension(3, 26));
        txtPhuCap.setPreferredSize(new java.awt.Dimension(3, 26));
        txtPhuCap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tinhTongLuong();
            }
        });

        lblHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        lblHoaHong.setText("Hoa hồng");
        txtHoaHong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtHoaHong.setForeground(new java.awt.Color(3, 100, 117));
        txtHoaHong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtHoaHong.setEnabled(true);
        txtHoaHong.setMinimumSize(new java.awt.Dimension(3, 26));
        txtHoaHong.setPreferredSize(new java.awt.Dimension(3, 26));
        txtHoaHong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tinhTongLuong();
            }
        });

        lblKhauTru.setFont(new java.awt.Font("Verdana", 0, 14));
        lblKhauTru.setForeground(new java.awt.Color(3, 100, 117));
        lblKhauTru.setText("Khấu trừ");
        txtKhauTru.setFont(new java.awt.Font("Verdana", 0, 14));
        txtKhauTru.setForeground(new java.awt.Color(3, 100, 117));
        txtKhauTru.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtKhauTru.setEnabled(false);
        txtKhauTru.setMinimumSize(new java.awt.Dimension(3, 26));
        txtKhauTru.setPreferredSize(new java.awt.Dimension(3, 26));
        txtKhauTru.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tinhTongLuong();
            }
        });

        lblTongLuong.setFont(new java.awt.Font("Verdana", 0, 14));
        lblTongLuong.setForeground(new java.awt.Color(3, 100, 117));
        lblTongLuong.setText("Tổng lương");
        txtTongLuong.setFont(new java.awt.Font("Verdana", 0, 14));
        txtTongLuong.setForeground(new java.awt.Color(3, 100, 117));
        txtTongLuong.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtTongLuong.setEnabled(true);
        txtTongLuong.setMinimumSize(new java.awt.Dimension(3, 26));
        txtTongLuong.setPreferredSize(new java.awt.Dimension(3, 26));

        lblGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        lblGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        lblGhiChu.setText("Ghi chú");
        txtGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        txtGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        txtGhiChu.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtGhiChu.setEnabled(false);
        txtGhiChu.setMinimumSize(new java.awt.Dimension(3, 26));
        txtGhiChu.setPreferredSize(new java.awt.Dimension(3, 26));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaNV)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblThang)
                        .addGap(18, 18, 18)
                        .addComponent(txtThang, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaLuong)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMaLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblSoNgayCong)
                        .addGap(18, 18, 18)
                        .addComponent(txtSoNgayCong, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblSoGioTangCa)
                        .addGap(18, 18, 18)
                        .addComponent(txtSoGioTangCa, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblPhuCap)
                        .addGap(18, 18, 18)
                        .addComponent(txtPhuCap, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblKhauTru)
                        .addGap(18, 18, 18)
                        .addComponent(txtKhauTru, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblNam)
                        .addGap(18, 18, 18)
                        .addComponent(txtNam, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblLuongCoBan)
                        .addGap(18, 18, 18)
                        .addComponent(txtLuongCoBan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblSoNgayNghi)
                        .addGap(18, 18, 18)
                        .addComponent(txtSoNgayNghi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblTienTangCa)
                        .addGap(18, 18, 18)
                        .addComponent(txtTienTangCa, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblHoaHong)
                        .addGap(18, 18, 18)
                        .addComponent(txtHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblTongLuong)
                        .addGap(18, 18, 18)
                        .addComponent(txtTongLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblGhiChu)
                        .addGap(18, 18, 18)
                        .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaNV)
                    .addComponent(cbxMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNam)
                    .addComponent(txtNam, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblThang)
                    .addComponent(txtThang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLuongCoBan)
                    .addComponent(txtLuongCoBan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaLuong)
                    .addComponent(cbxMaLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoNgayNghi)
                    .addComponent(txtSoNgayNghi, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSoNgayCong)
                    .addComponent(txtSoNgayCong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTienTangCa)
                    .addComponent(txtTienTangCa, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSoGioTangCa)
                    .addComponent(txtSoGioTangCa, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHoaHong)
                    .addComponent(txtHoaHong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPhuCap)
                    .addComponent(txtPhuCap, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTongLuong)
                    .addComponent(txtTongLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKhauTru)
                    .addComponent(txtKhauTru, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGhiChu)
                    .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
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

        btnTinhToan.setBackground(new java.awt.Color(3, 100, 117));
        btnTinhToan.setFont(new java.awt.Font("Verdana", 0, 14));
        btnTinhToan.setForeground(new java.awt.Color(107, 195, 196));
        btnTinhToan.setText("Tính toán");
        btnTinhToan.setBorder(null);
        btnTinhToan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTinhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTinhToanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(100, Short.MAX_VALUE)
                .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(btnTinhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(100, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTinhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable2.setBackground(new java.awt.Color(254, 255, 250));
        jTable2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable2.setFont(new java.awt.Font("Verdana", 0, 14));
        jTable2.setForeground(new java.awt.Color(3, 100, 117));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Mã NV", "Tháng", "Năm", "Mã lương", "Lương CB", "Số ngày công", "Số ngày nghỉ", 
                "Số giờ tăng ca", "Tiền tăng ca", "Phụ cấp", "Hoa hồng", "Khấu trừ", "Tổng lương", "Ghi chú"}
        ) {
            boolean[] canEdit = new boolean [] {false, false, false, false, false, false, false, false, false, false, false, false, false, false};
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

        // Layout groups (simplified)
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

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn nhân viên");
        } else if (txtThang.getText().trim().equals("") || txtNam.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Tháng và năm không được để trống");
        } else if (cbxMaLuong.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn mã lương");
        } else {
            try {
                int thang = Integer.parseInt(txtThang.getText().trim());
                if (thang < 1 || thang > 12) {
                    JOptionPane.showMessageDialog(null, "Tháng phải từ 1 đến 12");
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Tháng phải là số từ 1 đến 12");
                return;
            }
            
            String maNV = cbxMaNV.getText().trim();
            String thang = txtThang.getText().trim();
            String nam = txtNam.getText().trim();
            if (!isMaNVExists(maNV)) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
                return;
            }
            
            if (LuongThangCuaHangBUS.kiemTraLuongThang(maNV, thang, nam)) {
                JOptionPane.showMessageDialog(null, "Lương tháng này đã được tính!");
                return;
            }
            
            String maLuong = cbxMaLuong.getSelectedItem().toString();
            String luongCoBan = txtLuongCoBan.getText().trim();
            String soNgayCong = txtSoNgayCong.getText().trim();
            String soNgayNghi = txtSoNgayNghi.getText().trim();
            String soGioTangCa = txtSoGioTangCa.getText().trim();
            String tienTangCa = txtTienTangCa.getText().trim();
            String phuCap = txtPhuCap.getText().trim();
            String hoaHong = txtHoaHong.getText().trim();
            String khauTru = txtKhauTru.getText().trim();
            String tongLuong = txtTongLuong.getText().trim();
            String ghiChu = txtGhiChu.getText().trim();
            
            if (luongCoBan.equals("")) luongCoBan = "0";
            if (soNgayCong.equals("")) soNgayCong = "0";
            if (soNgayNghi.equals("")) soNgayNghi = "0";
            if (soGioTangCa.equals("")) soGioTangCa = "0";
            if (tienTangCa.equals("")) tienTangCa = "0";
            if (phuCap.equals("")) phuCap = "0";
            if (hoaHong.equals("")) hoaHong = "0";
            if (khauTru.equals("")) khauTru = "0";
            if (tongLuong.equals("")) tongLuong = "0";
            
            LuongThangCuaHangBUS.Them(maNV, thang, nam, maLuong, luongCoBan, soNgayCong, soNgayNghi,
                    soGioTangCa, tienTangCa, phuCap, hoaHong, khauTru, tongLuong, ghiChu);
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showLuongThang();
        }
    }

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty() || txtThang.getText().trim().equals("") || txtNam.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn bản ghi cần sửa từ bảng");
            return;
        }
        
        String maNV = cbxMaNV.getText().trim();
        String thang = txtThang.getText().trim();
        String nam = txtNam.getText().trim();
        if (!isMaNVExists(maNV)) {
            JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
            return;
        }
        String maLuong = cbxMaLuong.getSelectedItem() != null ? cbxMaLuong.getSelectedItem().toString() : "";
        String luongCoBan = txtLuongCoBan.getText().trim();
        String soNgayCong = txtSoNgayCong.getText().trim();
        String soNgayNghi = txtSoNgayNghi.getText().trim();
        String soGioTangCa = txtSoGioTangCa.getText().trim();
        String tienTangCa = txtTienTangCa.getText().trim();
        String phuCap = txtPhuCap.getText().trim();
        String hoaHong = txtHoaHong.getText().trim();
        String khauTru = txtKhauTru.getText().trim();
        String tongLuong = txtTongLuong.getText().trim();
        String ghiChu = txtGhiChu.getText().trim();
        
        if (luongCoBan.equals("")) luongCoBan = "0";
        if (soNgayCong.equals("")) soNgayCong = "0";
        if (soNgayNghi.equals("")) soNgayNghi = "0";
        if (soGioTangCa.equals("")) soGioTangCa = "0";
        if (tienTangCa.equals("")) tienTangCa = "0";
        if (phuCap.equals("")) phuCap = "0";
        if (hoaHong.equals("")) hoaHong = "0";
        if (khauTru.equals("")) khauTru = "0";
        if (tongLuong.equals("")) tongLuong = "0";
        
        LuongThangCuaHangBUS.Sua(maLuong, luongCoBan, soNgayCong, soNgayNghi, soGioTangCa,
                tienTangCa, phuCap, hoaHong, khauTru, tongLuong, ghiChu, maNV, thang, nam);
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        showLuongThang();
    }

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty() || txtThang.getText().trim().equals("") || txtNam.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn bản ghi cần xóa từ bảng");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String maNV = cbxMaNV.getText().trim();
            String thang = txtThang.getText().trim();
            String nam = txtNam.getText().trim();
            if (!isMaNVExists(maNV)) {
                JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
                return;
            }
            LuongThangCuaHangBUS.Xoa(maNV, thang, nam);
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showLuongThang();
        }
    }

    private void btnMoiActionPerformed(java.awt.event.ActionEvent evt) {
        cbxMaNV.setEnabled(true);
        cbxMaLuong.setEnabled(true);
        txtThang.setEnabled(true);
        txtNam.setEnabled(true);
        txtSoNgayCong.setEnabled(true);
        txtSoNgayNghi.setEnabled(true);
        txtSoGioTangCa.setEnabled(true);
        txtTienTangCa.setEnabled(true);
        txtKhauTru.setEnabled(true);
        txtGhiChu.setEnabled(true);
        // Cho phép nhập trực tiếp các trường lương
        txtLuongCoBan.setEnabled(true);
        txtPhuCap.setEnabled(true);
        txtHoaHong.setEnabled(true);
        txtTongLuong.setEnabled(true);
        btnThem.setEnabled(true);
        btnXoa.setEnabled(false);
        btnSua.setEnabled(false);
        
        // Tự động tăng mã nhân viên kế tiếp
        String nextMaNV = getNextMaNV("");
        cbxMaNV.setText(nextMaNV != null ? nextMaNV : "NV001");
        
        int totalML = cbxMaLuong.getItemCount();
        if (totalML > 0) {
            int currentML = cbxMaLuong.getSelectedIndex();
            int nextML = currentML + 1;
            if (nextML >= totalML || currentML == -1) {
                nextML = 0;
            }
            cbxMaLuong.setSelectedIndex(nextML);
        } else {
            cbxMaLuong.setSelectedItem(null);
        }
        
        txtThang.setText("");
        txtNam.setText("");
        txtLuongCoBan.setText("");
        txtSoNgayCong.setText("");
        txtSoNgayNghi.setText("");
        txtSoGioTangCa.setText("");
        txtTienTangCa.setText("");
        txtPhuCap.setText("");
        txtHoaHong.setText("");
        txtKhauTru.setText("");
        txtTongLuong.setText("");
        txtGhiChu.setText("");
    }

    private void btnTinhToanActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaNV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn nhân viên");
            return;
        }
        if (txtThang.getText().trim().equals("") || txtNam.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập tháng và năm");
            return;
        }
        
        String maNV = cbxMaNV.getText().trim();
        String thang = txtThang.getText().trim();
        String nam = txtNam.getText().trim();
        if (!isMaNVExists(maNV)) {
            JOptionPane.showMessageDialog(null, "Mã nhân viên không tồn tại");
            return;
        }
        
        // Lấy thông tin lương từ chức vụ (chỉ set mã lương, không set giá trị mặc định)
        String[] thongTinLuong = LuongThangCuaHangBUS.getThongTinLuong(maNV);
        if (thongTinLuong[0] != null) {
            cbxMaLuong.setSelectedItem(thongTinLuong[0]);
            // Không tự động điền lương cơ bản và phụ cấp
            // Người dùng sẽ tự nhập hoặc tính toán
        }
        
        // Tính chấm công
        int[] chamCong = LuongThangCuaHangBUS.tinhChamCong(maNV, thang, nam);
        txtSoNgayCong.setText(String.valueOf(chamCong[0]));
        txtSoNgayNghi.setText(String.valueOf(chamCong[1]));
        txtSoGioTangCa.setText(String.valueOf(chamCong[2]));
        
        // Tính tiền tăng ca (giả sử 1 giờ tăng ca = lương cơ bản / 30 / 8 * 1.5)
        try {
            double luongCB = Double.parseDouble(txtLuongCoBan.getText());
            int soGioTC = chamCong[2];
            double tienTC = (luongCB / 30.0 / 8.0) * 1.5 * soGioTC;
            txtTienTangCa.setText(String.valueOf((int) Math.round(tienTC)));
        } catch (Exception e) {
            txtTienTangCa.setText("0");
        }
        
        // Tính hoa hồng
        double hoaHong = LuongThangCuaHangBUS.tinhHoaHong(maNV, thang, nam);
        txtHoaHong.setText(String.valueOf((int) Math.round(hoaHong)));
        
        // Tính tổng lương
        tinhTongLuong();
    }
    
    private void tinhTongLuong() {
        try {
            double luongCB = Double.parseDouble(txtLuongCoBan.getText().equals("") ? "0" : txtLuongCoBan.getText());
            double phuCap = Double.parseDouble(txtPhuCap.getText().equals("") ? "0" : txtPhuCap.getText());
            double tienTC = Double.parseDouble(txtTienTangCa.getText().equals("") ? "0" : txtTienTangCa.getText());
            double hoaHong = Double.parseDouble(txtHoaHong.getText().equals("") ? "0" : txtHoaHong.getText());
            double khauTru = Double.parseDouble(txtKhauTru.getText().equals("") ? "0" : txtKhauTru.getText());
            
            double tongLuong = luongCB + phuCap + tienTC + hoaHong - khauTru;
            txtTongLuong.setText(String.valueOf((int) Math.round(tongLuong)));
        } catch (Exception e) {
            txtTongLuong.setText("0");
        }
    }

    private void cbxMaLuongActionPerformed(java.awt.event.ActionEvent evt) {
        // Bỏ tự động điền lương cơ bản và phụ cấp khi chọn mã lương
        // Người dùng sẽ tự nhập hoặc dùng nút "Tính toán"
    }

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {
        int i = jTable2.getSelectedRow();
        if (i >= 0) {
            cbxMaNV.setEnabled(true);
            cbxMaLuong.setEnabled(true);
            txtThang.setEnabled(true);
            txtNam.setEnabled(true);
            txtLuongCoBan.setEnabled(true);
            txtSoNgayCong.setEnabled(true);
            txtSoNgayNghi.setEnabled(true);
            txtSoGioTangCa.setEnabled(true);
            txtTienTangCa.setEnabled(true);
            txtPhuCap.setEnabled(true);
            txtHoaHong.setEnabled(true);
            txtKhauTru.setEnabled(true);
            txtGhiChu.setEnabled(true);
            btnThem.setEnabled(false);
            btnXoa.setEnabled(true);
            btnSua.setEnabled(true);
            
            String maNV = model.getValueAt(i, 0).toString();
            cbxMaNV.setText(maNV);
            
            txtThang.setText(model.getValueAt(i, 1) != null ? model.getValueAt(i, 1).toString() : "");
            txtNam.setText(model.getValueAt(i, 2) != null ? model.getValueAt(i, 2).toString() : "");
            
            String maLuong = model.getValueAt(i, 3) != null ? model.getValueAt(i, 3).toString() : "";
            cbxMaLuong.setSelectedItem(maLuong);
            
            txtLuongCoBan.setText(model.getValueAt(i, 4) != null ? model.getValueAt(i, 4).toString() : "");
            txtSoNgayCong.setText(model.getValueAt(i, 5) != null ? model.getValueAt(i, 5).toString() : "");
            txtSoNgayNghi.setText(model.getValueAt(i, 6) != null ? model.getValueAt(i, 6).toString() : "");
            txtSoGioTangCa.setText(model.getValueAt(i, 7) != null ? model.getValueAt(i, 7).toString() : "");
            txtTienTangCa.setText(model.getValueAt(i, 8) != null ? model.getValueAt(i, 8).toString() : "");
            txtPhuCap.setText(model.getValueAt(i, 9) != null ? model.getValueAt(i, 9).toString() : "");
            txtHoaHong.setText(model.getValueAt(i, 10) != null ? model.getValueAt(i, 10).toString() : "");
            txtKhauTru.setText(model.getValueAt(i, 11) != null ? model.getValueAt(i, 11).toString() : "");
            txtTongLuong.setText(model.getValueAt(i, 12) != null ? model.getValueAt(i, 12).toString() : "");
            txtGhiChu.setText(model.getValueAt(i, 13) != null ? model.getValueAt(i, 13).toString() : "");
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

    // Variables declaration
    private javax.swing.JButton btnMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTinhToan;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cbxMaLuong;
    private javax.swing.JTextField cbxMaNV;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblHeader1;
    private javax.swing.JLabel lblHoaHong;
    private javax.swing.JLabel lblKhauTru;
    private javax.swing.JLabel lblLuongCoBan;
    private javax.swing.JLabel lblMaLuong;
    private javax.swing.JLabel lblMaNV;
    private javax.swing.JLabel lblNam;
    private javax.swing.JLabel lblPhuCap;
    private javax.swing.JLabel lblSoGioTangCa;
    private javax.swing.JLabel lblSoNgayCong;
    private javax.swing.JLabel lblSoNgayNghi;
    private javax.swing.JLabel lblThang;
    private javax.swing.JLabel lblTienTangCa;
    private javax.swing.JLabel lblTongLuong;
    private javax.swing.JTextField txtGhiChu;
    private javax.swing.JTextField txtHoaHong;
    private javax.swing.JTextField txtKhauTru;
    private javax.swing.JTextField txtLuongCoBan;
    private javax.swing.JTextField txtNam;
    private javax.swing.JTextField txtPhuCap;
    private javax.swing.JTextField txtSoGioTangCa;
    private javax.swing.JTextField txtSoNgayCong;
    private javax.swing.JTextField txtSoNgayNghi;
    private javax.swing.JTextField txtThang;
    private javax.swing.JTextField txtTienTangCa;
    private javax.swing.JTextField txtTongLuong;
}


