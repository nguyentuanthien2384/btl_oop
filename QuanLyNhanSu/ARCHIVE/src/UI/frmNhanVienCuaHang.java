package UI;

import BUS.NhanVienCuaHangBUS;
import DAO.NhanVienCuaHangDAO;
import java.awt.Dimension;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import ENTITY.NhanVienCuaHang;
import com.toedter.calendar.JDateChooser;

public class frmNhanVienCuaHang extends javax.swing.JPanel {
    DefaultTableModel model;
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    DateFormat year = new SimpleDateFormat("yyyy");
    Date y = new Date();
    
    public frmNhanVienCuaHang() {
        initComponents();
        model = (DefaultTableModel) jTable2.getModel();
        NhanVienCuaHangBUS.getCBCuaHang(cbxMaCuaHang);
        NhanVienCuaHangBUS.getCBBoPhan(cbxMaBoPhan);
        showNhanVien();
    }
    
    public void showNhanVien() {
        ArrayList<NhanVienCuaHang> nvList = NhanVienCuaHangDAO.nvList();
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        Object[] row = new Object[19];
        for (int i = 0; i < nvList.size(); i++) {
            row[0] = nvList.get(i).getMaNV();
            row[1] = nvList.get(i).getMaCuaHang();
            row[2] = nvList.get(i).getMaBoPhan();
            row[3] = nvList.get(i).getHoTen();
            row[4] = nvList.get(i).getNgaySinh();
            row[5] = nvList.get(i).getGioiTinh();
            row[6] = nvList.get(i).getCMND();
            row[7] = nvList.get(i).getNgayCap();
            row[8] = nvList.get(i).getNoiCap();
            row[9] = nvList.get(i).getDiaChi();
            row[10] = nvList.get(i).getSdt();
            row[11] = nvList.get(i).getEmail();
            row[12] = nvList.get(i).getChucVu();
            row[13] = nvList.get(i).getLoaiHD();
            row[14] = nvList.get(i).getNgayKy();
            row[15] = nvList.get(i).getNgayHetHan();
            row[16] = nvList.get(i).getNgayVaoLam();
            row[17] = nvList.get(i).getTrangThai();
            row[18] = nvList.get(i).getGhiChu();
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
        lblMaCuaHang = new javax.swing.JLabel();
        cbxMaCuaHang = new javax.swing.JComboBox<>();
        lblMaBoPhan = new javax.swing.JLabel();
        cbxMaBoPhan = new javax.swing.JComboBox<>();
        lblMaNV = new javax.swing.JLabel();
        txtMaNV = new javax.swing.JTextField();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblNgaySinh = new javax.swing.JLabel();
        lblGioiTinh = new javax.swing.JLabel();
        cbxGioiTinh = new javax.swing.JComboBox<>();
        lblCMND = new javax.swing.JLabel();
        txtCMND = new javax.swing.JTextField();
        lblNgayCap = new javax.swing.JLabel();
        lblNoiCap = new javax.swing.JLabel();
        txtNoiCap = new javax.swing.JTextField();
        lblDiaChi = new javax.swing.JLabel();
        txtDiaChi = new javax.swing.JTextField();
        lblSDT = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblChucVu = new javax.swing.JLabel();
        cbxChucVu = new javax.swing.JComboBox<>();
        lblLoaiHD = new javax.swing.JLabel();
        cbxLoaiHD = new javax.swing.JComboBox<>();
        lblNgayKy = new javax.swing.JLabel();
        lblNgayHetHan = new javax.swing.JLabel();
        lblNgayVaoLam = new javax.swing.JLabel();
        lblTrangThai = new javax.swing.JLabel();
        cbxTrangThai = new javax.swing.JComboBox<>();
        lblGhiChu = new javax.swing.JLabel();
        txtGhiChu = new javax.swing.JTextField();
        txtNgaySinh = new com.toedter.calendar.JDateChooser();
        txtNgayCap = new com.toedter.calendar.JDateChooser();
        txtNgayKy = new com.toedter.calendar.JDateChooser();
        txtNgayHetHan = new com.toedter.calendar.JDateChooser();
        txtNgayVaoLam = new com.toedter.calendar.JDateChooser();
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
        lblHeader.setText("Thông tin nhân viên cửa hàng");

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

        lblMaCuaHang.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaCuaHang.setForeground(new java.awt.Color(3, 100, 117));
        lblMaCuaHang.setText("Mã cửa hàng*");

        cbxMaCuaHang.setBackground(new java.awt.Color(107, 195, 196));
        cbxMaCuaHang.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxMaCuaHang.setForeground(new java.awt.Color(3, 100, 117));
        cbxMaCuaHang.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxMaCuaHang.setEnabled(false);
        cbxMaCuaHang.setPrototypeDisplayValue("CH000");
        cbxMaCuaHang.setPreferredSize(new Dimension(140, 28));

        lblMaBoPhan.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaBoPhan.setForeground(new java.awt.Color(3, 100, 117));
        lblMaBoPhan.setText("Mã bộ phận*");

        cbxMaBoPhan.setBackground(new java.awt.Color(107, 195, 196));
        cbxMaBoPhan.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxMaBoPhan.setForeground(new java.awt.Color(3, 100, 117));
        cbxMaBoPhan.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxMaBoPhan.setEnabled(false);
        cbxMaBoPhan.setPrototypeDisplayValue("BP000");
        cbxMaBoPhan.setPreferredSize(new Dimension(140, 28));

        lblMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        lblMaNV.setForeground(new java.awt.Color(3, 100, 117));
        lblMaNV.setText("Mã nhân viên");

        txtMaNV.setFont(new java.awt.Font("Verdana", 0, 14));
        txtMaNV.setForeground(new java.awt.Color(3, 100, 117));
        txtMaNV.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtMaNV.setEnabled(true);
        txtMaNV.setEditable(false); // tự động tăng mã khi bấm Mới
        txtMaNV.setMinimumSize(new java.awt.Dimension(3, 26));
        txtMaNV.setPreferredSize(new java.awt.Dimension(3, 26));

        lblHoTen.setFont(new java.awt.Font("Verdana", 0, 14));
        lblHoTen.setForeground(new java.awt.Color(3, 100, 117));
        lblHoTen.setText("Họ tên*");

        txtHoTen.setFont(new java.awt.Font("Verdana", 0, 14));
        txtHoTen.setForeground(new java.awt.Color(3, 100, 117));
        txtHoTen.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtHoTen.setEnabled(false);
        txtHoTen.setMinimumSize(new java.awt.Dimension(3, 26));
        txtHoTen.setPreferredSize(new java.awt.Dimension(3, 26));

        lblNgaySinh.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgaySinh.setForeground(new java.awt.Color(3, 100, 117));
        lblNgaySinh.setText("Ngày sinh");

        lblGioiTinh.setFont(new java.awt.Font("Verdana", 0, 14));
        lblGioiTinh.setForeground(new java.awt.Color(3, 100, 117));
        lblGioiTinh.setText("Giới tính");

        cbxGioiTinh.setBackground(new java.awt.Color(107, 195, 196));
        cbxGioiTinh.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxGioiTinh.setForeground(new java.awt.Color(3, 100, 117));
        cbxGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ" }));
        cbxGioiTinh.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxGioiTinh.setEnabled(false);
        cbxGioiTinh.setPrototypeDisplayValue("Không xác định");
        cbxGioiTinh.setPreferredSize(new Dimension(150, 28));

        lblCMND.setFont(new java.awt.Font("Verdana", 0, 14));
        lblCMND.setForeground(new java.awt.Color(3, 100, 117));
        lblCMND.setText("CMND*");

        txtCMND.setFont(new java.awt.Font("Verdana", 0, 14));
        txtCMND.setForeground(new java.awt.Color(3, 100, 117));
        txtCMND.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtCMND.setEnabled(false);
        txtCMND.setMinimumSize(new java.awt.Dimension(3, 26));
        txtCMND.setPreferredSize(new java.awt.Dimension(3, 26));
        txtCMND.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCMNDKeyPressed(evt);
            }
        });

        lblNgayCap.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgayCap.setForeground(new java.awt.Color(3, 100, 117));
        lblNgayCap.setText("Ngày cấp");

        lblNoiCap.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNoiCap.setForeground(new java.awt.Color(3, 100, 117));
        lblNoiCap.setText("Nơi cấp*");

        txtNoiCap.setFont(new java.awt.Font("Verdana", 0, 14));
        txtNoiCap.setForeground(new java.awt.Color(3, 100, 117));
        txtNoiCap.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtNoiCap.setEnabled(false);
        txtNoiCap.setMinimumSize(new java.awt.Dimension(3, 26));
        txtNoiCap.setPreferredSize(new java.awt.Dimension(3, 26));

        lblDiaChi.setFont(new java.awt.Font("Verdana", 0, 14));
        lblDiaChi.setForeground(new java.awt.Color(3, 100, 117));
        lblDiaChi.setText("Địa chỉ");

        txtDiaChi.setFont(new java.awt.Font("Verdana", 0, 14));
        txtDiaChi.setForeground(new java.awt.Color(3, 100, 117));
        txtDiaChi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtDiaChi.setEnabled(false);
        txtDiaChi.setMinimumSize(new java.awt.Dimension(3, 26));
        txtDiaChi.setPreferredSize(new java.awt.Dimension(3, 26));

        lblSDT.setFont(new java.awt.Font("Verdana", 0, 14));
        lblSDT.setForeground(new java.awt.Color(3, 100, 117));
        lblSDT.setText("SĐT");

        txtSDT.setFont(new java.awt.Font("Verdana", 0, 14));
        txtSDT.setForeground(new java.awt.Color(3, 100, 117));
        txtSDT.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtSDT.setEnabled(false);
        txtSDT.setMinimumSize(new java.awt.Dimension(3, 26));
        txtSDT.setPreferredSize(new java.awt.Dimension(3, 26));

        lblEmail.setFont(new java.awt.Font("Verdana", 0, 14));
        lblEmail.setForeground(new java.awt.Color(3, 100, 117));
        lblEmail.setText("Email");

        txtEmail.setFont(new java.awt.Font("Verdana", 0, 14));
        txtEmail.setForeground(new java.awt.Color(3, 100, 117));
        txtEmail.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtEmail.setEnabled(false);
        txtEmail.setMinimumSize(new java.awt.Dimension(3, 26));
        txtEmail.setPreferredSize(new java.awt.Dimension(3, 26));

        lblChucVu.setFont(new java.awt.Font("Verdana", 0, 14));
        lblChucVu.setForeground(new java.awt.Color(3, 100, 117));
        lblChucVu.setText("Chức vụ");

        cbxChucVu.setBackground(new java.awt.Color(107, 195, 196));
        cbxChucVu.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxChucVu.setForeground(new java.awt.Color(3, 100, 117));
        cbxChucVu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nhân viên", "Quản lý", "Giám đốc" }));
        cbxChucVu.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxChucVu.setEnabled(false);
        cbxChucVu.setPrototypeDisplayValue("Nhân viên bán hàng");
        cbxChucVu.setPreferredSize(new Dimension(170, 28));

        lblLoaiHD.setFont(new java.awt.Font("Verdana", 0, 14));
        lblLoaiHD.setForeground(new java.awt.Color(3, 100, 117));
        lblLoaiHD.setText("Loại HĐ*");

        cbxLoaiHD.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Hợp đồng chính thức", "Hợp đồng thử việc", "Hợp đồng có thời hạn", "Hợp đồng không xác định thời hạn", "Hợp đồng bán thời gian", "Hợp đồng theo mùa"}));
        cbxLoaiHD.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxLoaiHD.setForeground(new java.awt.Color(3, 100, 117));
        cbxLoaiHD.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxLoaiHD.setEnabled(false);
        // Đảm bảo dropdown hiển thị đầy đủ text
        cbxLoaiHD.setPrototypeDisplayValue("Hợp đồng không xác định thời hạn");
        cbxLoaiHD.setPreferredSize(new Dimension(240, 28));

        lblNgayKy.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgayKy.setForeground(new java.awt.Color(3, 100, 117));
        lblNgayKy.setText("Ngày ký");

        lblNgayHetHan.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgayHetHan.setForeground(new java.awt.Color(3, 100, 117));
        lblNgayHetHan.setText("Ngày hết hạn");

        lblNgayVaoLam.setFont(new java.awt.Font("Verdana", 0, 14));
        lblNgayVaoLam.setForeground(new java.awt.Color(3, 100, 117));
        lblNgayVaoLam.setText("Ngày vào làm");

        lblTrangThai.setFont(new java.awt.Font("Verdana", 0, 14));
        lblTrangThai.setForeground(new java.awt.Color(3, 100, 117));
        lblTrangThai.setText("Trạng thái");

        cbxTrangThai.setBackground(new java.awt.Color(107, 195, 196));
        cbxTrangThai.setFont(new java.awt.Font("Verdana", 0, 14));
        cbxTrangThai.setForeground(new java.awt.Color(3, 100, 117));
        cbxTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang làm", "Nghỉ việc", "Tạm nghỉ" }));
        cbxTrangThai.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        cbxTrangThai.setEnabled(false);
        cbxTrangThai.setPrototypeDisplayValue("Đang làm việc"); // đảm bảo hiển thị đủ nội dung
        cbxTrangThai.setPreferredSize(new Dimension(170, 28));

        lblGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        lblGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        lblGhiChu.setText("Ghi chú");

        txtGhiChu.setFont(new java.awt.Font("Verdana", 0, 14));
        txtGhiChu.setForeground(new java.awt.Color(3, 100, 117));
        txtGhiChu.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(3, 100, 117)));
        txtGhiChu.setEnabled(false);
        txtGhiChu.setMinimumSize(new java.awt.Dimension(3, 26));
        txtGhiChu.setPreferredSize(new java.awt.Dimension(3, 26));

        // Sử dụng ngày hiện tại làm mặc định
        Date currentDate = new Date();

        txtNgaySinh.setForeground(new java.awt.Color(3, 100, 117));
        txtNgaySinh.setDate(currentDate);
        txtNgaySinh.setDateFormatString("yyyy-MM-dd");
        txtNgaySinh.setEnabled(false);
        txtNgaySinh.setFont(new java.awt.Font("Verdana", 0, 14));

        txtNgayCap.setForeground(new java.awt.Color(3, 100, 117));
        txtNgayCap.setDate(currentDate);
        txtNgayCap.setDateFormatString("yyyy-MM-dd");
        txtNgayCap.setEnabled(false);
        txtNgayCap.setFont(new java.awt.Font("Verdana", 0, 14));

        txtNgayKy.setForeground(new java.awt.Color(3, 100, 117));
        txtNgayKy.setDate(currentDate);
        txtNgayKy.setDateFormatString("yyyy-MM-dd");
        txtNgayKy.setEnabled(false);
        txtNgayKy.setFont(new java.awt.Font("Verdana", 0, 14));

        txtNgayHetHan.setForeground(new java.awt.Color(3, 100, 117));
        txtNgayHetHan.setDate(currentDate);
        txtNgayHetHan.setDateFormatString("yyyy-MM-dd");
        txtNgayHetHan.setEnabled(false);
        txtNgayHetHan.setFont(new java.awt.Font("Verdana", 0, 14));

        txtNgayVaoLam.setForeground(new java.awt.Color(3, 100, 117));
        txtNgayVaoLam.setDate(currentDate);
        txtNgayVaoLam.setDateFormatString("yyyy-MM-dd");
        txtNgayVaoLam.setEnabled(false);
        txtNgayVaoLam.setFont(new java.awt.Font("Verdana", 0, 14));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                // Cột 1: MaNV, MaCuaHang, MaBoPhan, HoTen, NgaySinh
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaNV)
                        .addGap(18, 18, 18)
                        .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaCuaHang)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMaCuaHang, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblMaBoPhan)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMaBoPhan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblHoTen)
                        .addGap(18, 18, 18)
                        .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblNgaySinh)
                        .addGap(18, 18, 18)
                        .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, Short.MAX_VALUE)
                // Cột 2: GioiTinh, CMND, NgayCap, NoiCap, DiaChi
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGioiTinh)
                    .addComponent(lblCMND)
                    .addComponent(lblNgayCap)
                    .addComponent(lblNoiCap)
                    .addComponent(lblDiaChi))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(cbxGioiTinh, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCMND, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayCap, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNoiCap, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                // Cột 3: SDT, Email, ChucVu, LoaiHD, NgayKy
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSDT)
                    .addComponent(lblEmail)
                    .addComponent(lblChucVu)
                    .addComponent(lblLoaiHD)
                    .addComponent(lblNgayKy))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxChucVu, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxLoaiHD, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayKy, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                // Cột 4: NgayHetHan, NgayVaoLam, TrangThai, GhiChu
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNgayHetHan)
                    .addComponent(lblNgayVaoLam)
                    .addComponent(lblTrangThai)
                    .addComponent(lblGhiChu))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNgayHetHan, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayVaoLam, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                // Hàng 1: MaNV, GioiTinh, SDT, NgayHetHan
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaNV)
                    .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGioiTinh)
                    .addComponent(cbxGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSDT)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayHetHan)
                    .addComponent(txtNgayHetHan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                // Hàng 2: MaCuaHang, CMND, Email, NgayVaoLam
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaCuaHang)
                    .addComponent(cbxMaCuaHang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCMND)
                    .addComponent(txtCMND, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayVaoLam)
                    .addComponent(txtNgayVaoLam, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                // Hàng 3: MaBoPhan, NgayCap, ChucVu, TrangThai
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaBoPhan)
                    .addComponent(cbxMaBoPhan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayCap)
                    .addComponent(txtNgayCap, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblChucVu)
                    .addComponent(cbxChucVu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrangThai)
                    .addComponent(cbxTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                // Hàng 4: HoTen, NoiCap, LoaiHD, GhiChu
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHoTen)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNoiCap)
                    .addComponent(txtNoiCap, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLoaiHD)
                    .addComponent(cbxLoaiHD, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGhiChu)
                    .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                // Hàng 5: NgaySinh, DiaChi, NgayKy
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNgaySinh)
                    .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDiaChi)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayKy)
                    .addComponent(txtNgayKy, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable2.setBackground(new java.awt.Color(254, 255, 250));
        jTable2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable2.setFont(new java.awt.Font("Verdana", 0, 14));
        jTable2.setForeground(new java.awt.Color(3, 100, 117));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Mã NV", "Mã CH", "Mã BP", "Họ tên", "Ngày sinh", "Giới tính", "CMND", "Ngày cấp", "Nơi cấp", 
                "Địa chỉ", "SĐT", "Email", "Chức vụ", "Loại HĐ", "Ngày ký", "Ngày hết hạn", "Ngày vào làm", "Trạng thái", "Ghi chú"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };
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
            .addComponent(jScrollPane2)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {
        txtHoTen.setEnabled(true);
        cbxGioiTinh.setEnabled(true);
        txtCMND.setEnabled(true);
        txtNoiCap.setEnabled(true);
        cbxChucVu.setEnabled(true);
        cbxLoaiHD.setEnabled(true);
        txtGhiChu.setEnabled(true);
        txtDiaChi.setEnabled(true);
        txtSDT.setEnabled(true);
        txtEmail.setEnabled(true);
        cbxTrangThai.setEnabled(true);
        cbxMaCuaHang.setEnabled(true);
        cbxMaBoPhan.setEnabled(true);
        txtNgaySinh.setEnabled(true);
        txtNgayCap.setEnabled(true);
        txtNgayKy.setEnabled(true);
        txtNgayHetHan.setEnabled(true);
        txtNgayVaoLam.setEnabled(true);
        btnThem.setEnabled(true);
        btnXoa.setEnabled(true);
        btnSua.setEnabled(true);

        int i = jTable2.getSelectedRow();
        txtMaNV.setText(model.getValueAt(i, 0).toString());
        cbxMaCuaHang.setSelectedItem(model.getValueAt(i, 1).toString());
        cbxMaBoPhan.setSelectedItem(model.getValueAt(i, 2).toString());
        txtHoTen.setText(model.getValueAt(i, 3).toString());
        cbxGioiTinh.setSelectedItem(model.getValueAt(i, 5).toString());
        txtCMND.setText(model.getValueAt(i, 6).toString());
        txtNoiCap.setText(model.getValueAt(i, 8).toString());
        txtDiaChi.setText(model.getValueAt(i, 9).toString());
        txtSDT.setText(model.getValueAt(i, 10).toString());
        txtEmail.setText(model.getValueAt(i, 11).toString());
        cbxChucVu.setSelectedItem(model.getValueAt(i, 12).toString());
        cbxLoaiHD.setSelectedItem(model.getValueAt(i, 13).toString());
        cbxTrangThai.setSelectedItem(model.getValueAt(i, 17).toString());
        txtGhiChu.setText(model.getValueAt(i, 18).toString());
        try {
            Date NgaySinh = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(i, 4));
            txtNgaySinh.setDate(NgaySinh);
            Date NgayCap = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(i, 7));
            txtNgayCap.setDate(NgayCap);
            Date NgayKy = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(i, 14));
            txtNgayKy.setDate(NgayKy);
            Date NgayHetHan = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(i, 15));
            txtNgayHetHan.setDate(NgayHetHan);
            Date NgayVaoLam = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(i, 16));
            txtNgayVaoLam.setDate(NgayVaoLam);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void btnMoiActionPerformed(java.awt.event.ActionEvent evt) {
        txtHoTen.setEnabled(true);
        cbxGioiTinh.setEnabled(true);
        txtCMND.setEnabled(true);
        txtNoiCap.setEnabled(true);
        cbxChucVu.setEnabled(true);
        cbxLoaiHD.setEnabled(true);
        txtGhiChu.setEnabled(true);
        txtDiaChi.setEnabled(true);
        txtSDT.setEnabled(true);
        txtEmail.setEnabled(true);
        cbxTrangThai.setEnabled(true);
        cbxMaCuaHang.setEnabled(true);
        cbxMaBoPhan.setEnabled(true);
        txtNgaySinh.setEnabled(true);
        txtNgayCap.setEnabled(true);
        txtNgayKy.setEnabled(true);
        txtNgayHetHan.setEnabled(true);
        txtNgayVaoLam.setEnabled(true);
        btnThem.setEnabled(true);
        btnXoa.setEnabled(false);
        btnSua.setEnabled(false);

        NhanVienCuaHangBUS.Moi(cbxMaCuaHang, cbxMaBoPhan, txtMaNV, txtHoTen, txtNgaySinh, cbxGioiTinh, txtCMND, 
                txtNgayCap, txtNoiCap, txtDiaChi, txtSDT, txtEmail, cbxChucVu, cbxLoaiHD, txtNgayKy, txtNgayHetHan, 
                txtNgayVaoLam, cbxTrangThai, txtGhiChu);
    }

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {
        NhanVienCuaHangBUS.Xoa(txtMaNV.getText());
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        showNhanVien();
    }

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {
        String NgaySinh = dateFormat.format(txtNgaySinh.getDate());
        String NgayCap = dateFormat.format(txtNgayCap.getDate());
        String NgayKy = dateFormat.format(txtNgayKy.getDate());
        String NgayHetHan = dateFormat.format(txtNgayHetHan.getDate());
        String NgayVaoLam = dateFormat.format(txtNgayVaoLam.getDate());
        NhanVienCuaHangBUS.Sua(cbxMaCuaHang.getSelectedItem().toString(), cbxMaBoPhan.getSelectedItem().toString(), 
                txtHoTen.getText(), NgaySinh, cbxGioiTinh.getSelectedItem().toString(),
                txtCMND.getText(), NgayCap, txtNoiCap.getText(), txtDiaChi.getText(), txtSDT.getText(), 
                txtEmail.getText(), cbxChucVu.getSelectedItem().toString(), cbxLoaiHD.getSelectedItem().toString(), NgayKy, NgayHetHan, 
                NgayVaoLam, cbxTrangThai.getSelectedItem().toString(), txtGhiChu.getText(), txtMaNV.getText());
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        showNhanVien();
    }

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {
        if (cbxMaCuaHang.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn cửa hàng");
        } else if (cbxMaBoPhan.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn bộ phận");
        } else if (txtHoTen.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Họ tên không được để trống");
        } else if (txtCMND.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "CMND không được để trống");
        } else if (txtNoiCap.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Nơi cấp không được để trống");
        } else if (cbxLoaiHD.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn loại hợp đồng");
        } else if (Integer.valueOf(year.format(y)) - Integer.valueOf(year.format(txtNgaySinh.getDate())) < 18) {
            JOptionPane.showMessageDialog(null, "Chưa đủ 18 tuổi");
        } else {
            String NgaySinh = dateFormat.format(txtNgaySinh.getDate());
            String NgayCap = dateFormat.format(txtNgayCap.getDate());
            String NgayKy = dateFormat.format(txtNgayKy.getDate());
            String NgayHetHan = dateFormat.format(txtNgayHetHan.getDate());
            String NgayVaoLam = dateFormat.format(txtNgayVaoLam.getDate());
            NhanVienCuaHangBUS.Them(cbxMaCuaHang.getSelectedItem().toString(), cbxMaBoPhan.getSelectedItem().toString(),
                    txtMaNV.getText(), txtHoTen.getText(), NgaySinh, cbxGioiTinh.getSelectedItem().toString(),
                    txtCMND.getText(), NgayCap, txtNoiCap.getText(), txtDiaChi.getText(), txtSDT.getText(), 
                    txtEmail.getText(), cbxChucVu.getSelectedItem().toString(), cbxLoaiHD.getSelectedItem().toString(), NgayKy, NgayHetHan, 
                    NgayVaoLam, cbxTrangThai.getSelectedItem().toString(), txtGhiChu.getText());
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);
            showNhanVien();
        }
    }

    private void txtCMNDKeyPressed(java.awt.event.KeyEvent evt) {
        char c = evt.getKeyChar();
        if (Character.isLetter(c)) {
            txtCMND.setEditable(false);
        } else {
            txtCMND.setEditable(true);
        }
    }

    // Variables declaration
    private javax.swing.JButton btnMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cbxChucVu;
    private javax.swing.JComboBox<String> cbxGioiTinh;
    private javax.swing.JComboBox<String> cbxMaBoPhan;
    private javax.swing.JComboBox<String> cbxMaCuaHang;
    private javax.swing.JComboBox<String> cbxTrangThai;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblCMND;
    private javax.swing.JLabel lblChucVu;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblHeader1;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblLoaiHD;
    private javax.swing.JLabel lblMaBoPhan;
    private javax.swing.JLabel lblMaCuaHang;
    private javax.swing.JLabel lblMaNV;
    private javax.swing.JLabel lblNgayCap;
    private javax.swing.JLabel lblNgayHetHan;
    private javax.swing.JLabel lblNgayKy;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblNgayVaoLam;
    private javax.swing.JLabel lblNoiCap;
    private javax.swing.JLabel lblSDT;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JTextField txtCMND;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtGhiChu;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JComboBox<String> cbxLoaiHD;
    private javax.swing.JTextField txtMaNV;
    private com.toedter.calendar.JDateChooser txtNgayCap;
    private com.toedter.calendar.JDateChooser txtNgayHetHan;
    private com.toedter.calendar.JDateChooser txtNgayKy;
    private com.toedter.calendar.JDateChooser txtNgaySinh;
    private com.toedter.calendar.JDateChooser txtNgayVaoLam;
    private javax.swing.JTextField txtNoiCap;
    private javax.swing.JTextField txtSDT;
}
