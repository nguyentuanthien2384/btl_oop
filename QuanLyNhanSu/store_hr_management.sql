USE [master]
GO

/****** Object:  Database [QLNS_CuaHang]    Script Date: 2024 ******/
-- Kiểm tra và xóa database cũ nếu tồn tại
IF EXISTS (SELECT name FROM sys.databases WHERE name = 'QLNS_CuaHang')
BEGIN
    ALTER DATABASE [QLNS_CuaHang] SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE [QLNS_CuaHang];
END
GO

CREATE DATABASE [QLNS_CuaHang]
GO

USE [QLNS_CuaHang]
GO

-- Bảng Cửa hàng (Store)
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblCuaHang](
	[MaCuaHang] [char](10) NOT NULL,
	[TenCuaHang] [nvarchar](100) NULL,
	[DiaChi] [nvarchar](200) NULL,
	[SDT] [char](15) NULL,
	[GhiChu] [nvarchar](200) NULL,
 CONSTRAINT [PK_TblCuaHang] PRIMARY KEY CLUSTERED 
(
	[MaCuaHang] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Bộ phận (Phù hợp với cửa hàng)
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblBoPhan](
	[MaBoPhan] [char](10) NOT NULL,
	[TenBoPhan] [nvarchar](50) NULL,
	[GhiChu] [nvarchar](100) NULL,
 CONSTRAINT [PK_TblBoPhan] PRIMARY KEY CLUSTERED 
(
	[MaBoPhan] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Ca làm việc (Shift)
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblCaLamViec](
	[MaCa] [char](10) NOT NULL,
	[TenCa] [nvarchar](50) NULL,
	[GioBatDau] [time](7) NULL,
	[GioKetThuc] [time](7) NULL,
	[GhiChu] [nvarchar](100) NULL,
 CONSTRAINT [PK_TblCaLamViec] PRIMARY KEY CLUSTERED 
(
	[MaCa] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Thông tin nhân viên cơ bản
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblNhanVien](
	[MaNV] [char](10) NOT NULL,
	[MaCuaHang] [char](10) NULL,
	[MaBoPhan] [char](10) NULL,
	[HoTen] [nvarchar](50) NULL,
	[NgaySinh] [datetime] NULL,
	[GioiTinh] [nvarchar](10) NULL,
	[CMND] [char](12) NULL,
	[NgayCap] [datetime] NULL,
	[NoiCap] [nvarchar](50) NULL,
	[DiaChi] [nvarchar](200) NULL,
	[SDT] [char](15) NULL,
	[Email] [nvarchar](100) NULL,
	[ChucVu] [nvarchar](50) NULL,
	[LoaiHD] [nvarchar](50) NULL,
	[NgayKy] [datetime] NULL,
	[NgayHetHan] [datetime] NULL,
	[NgayVaoLam] [datetime] NULL,
	[TrangThai] [nvarchar](20) NULL,
	[GhiChu] [nvarchar](200) NULL,
 CONSTRAINT [PK_TblNhanVien] PRIMARY KEY CLUSTERED 
(
	[MaNV] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Bảng lương
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblBangLuong](
	[MaLuong] [char](10) NOT NULL,
	[ChucVu] [nvarchar](50) NULL,
	[LuongCoBan] [decimal](18, 0) NULL,
	[PhuCap] [decimal](18, 0) NULL,
	[HeSoLuong] [decimal](4, 2) NULL,
	[NgayNhap] [datetime] NULL,
	[GhiChu] [nvarchar](100) NULL,
 CONSTRAINT [PK_TblBangLuong] PRIMARY KEY CLUSTERED 
(
	[MaLuong] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Chấm công (Attendance)
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblChamCong](
	[MaNV] [char](10) NOT NULL,
	[Ngay] [datetime] NOT NULL,
	[MaCa] [char](10) NULL,
	[GioVao] [time](7) NULL,
	[GioRa] [time](7) NULL,
	[SoGioLam] [decimal](4, 2) NULL,
	[TrangThai] [nvarchar](20) NULL,
	[GhiChu] [nvarchar](100) NULL,
 CONSTRAINT [PK_TblChamCong] PRIMARY KEY CLUSTERED 
(
	[MaNV] ASC,
	[Ngay] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Bảng lương tháng
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblLuongThang](
	[MaNV] [char](10) NOT NULL,
	[Thang] [int] NOT NULL,
	[Nam] [int] NOT NULL,
	[MaLuong] [char](10) NULL,
	[LuongCoBan] [decimal](18, 0) NULL,
	[SoNgayCong] [int] NULL,
	[SoNgayNghi] [int] NULL,
	[SoGioTangCa] [decimal](4, 2) NULL,
	[TienTangCa] [decimal](18, 0) NULL,
	[PhuCap] [decimal](18, 0) NULL,
	[HoaHong] [decimal](18, 0) NULL,
	[KhauTru] [decimal](18, 0) NULL,
	[TongLuong] [decimal](18, 0) NULL,
	[GhiChu] [nvarchar](200) NULL,
 CONSTRAINT [PK_TblLuongThang] PRIMARY KEY CLUSTERED 
(
	[MaNV] ASC,
	[Thang] ASC,
	[Nam] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Hoa hồng bán hàng
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblHoaHong](
	[MaHoaHong] [char](10) NOT NULL,
	[MaNV] [char](10) NULL,
	[Ngay] [datetime] NULL,
	[DoanhThu] [decimal](18, 0) NULL,
	[TyLeHoaHong] [decimal](5, 2) NULL,
	[TienHoaHong] [decimal](18, 0) NULL,
	[GhiChu] [nvarchar](200) NULL,
 CONSTRAINT [PK_TblHoaHong] PRIMARY KEY CLUSTERED 
(
	[MaHoaHong] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Bảo hiểm
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
SET ANSI_PADDING ON
GO
CREATE TABLE [dbo].[TblBaoHiem](
	[MaNV] [char](10) NOT NULL,
	[MaLuong] [char](10) NULL,
	[MaSoBH] [char](20) NULL,
	[NgayCapSo] [datetime] NULL,
	[NoiCapSo] [nvarchar](100) NULL,
	[GhiChu] [nvarchar](200) NULL,
 CONSTRAINT [PK_TblBaoHiem] PRIMARY KEY CLUSTERED 
(
	[MaNV] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
SET ANSI_PADDING OFF
GO

-- Bảng Người dùng
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[TblUser](
	[Username] [nvarchar](50) NOT NULL,
	[Password] [nvarchar](50) NULL,
	[MaNV] [char](10) NULL,
	[ChucVu] [nvarchar](50) NULL,
	[QuyenHan] [nvarchar](50) NULL,
 CONSTRAINT [PK_TblUser] PRIMARY KEY CLUSTERED 
(
	[Username] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

-- Foreign Keys
ALTER TABLE [dbo].[TblNhanVien]  WITH CHECK ADD  CONSTRAINT [FK_TblNhanVien_TblCuaHang] FOREIGN KEY([MaCuaHang])
REFERENCES [dbo].[TblCuaHang] ([MaCuaHang])
GO
ALTER TABLE [dbo].[TblNhanVien] CHECK CONSTRAINT [FK_TblNhanVien_TblCuaHang]
GO

ALTER TABLE [dbo].[TblNhanVien]  WITH CHECK ADD  CONSTRAINT [FK_TblNhanVien_TblBoPhan] FOREIGN KEY([MaBoPhan])
REFERENCES [dbo].[TblBoPhan] ([MaBoPhan])
GO
ALTER TABLE [dbo].[TblNhanVien] CHECK CONSTRAINT [FK_TblNhanVien_TblBoPhan]
GO

ALTER TABLE [dbo].[TblChamCong]  WITH CHECK ADD  CONSTRAINT [FK_TblChamCong_TblNhanVien] FOREIGN KEY([MaNV])
REFERENCES [dbo].[TblNhanVien] ([MaNV])
GO
ALTER TABLE [dbo].[TblChamCong] CHECK CONSTRAINT [FK_TblChamCong_TblNhanVien]
GO

ALTER TABLE [dbo].[TblChamCong]  WITH CHECK ADD  CONSTRAINT [FK_TblChamCong_TblCaLamViec] FOREIGN KEY([MaCa])
REFERENCES [dbo].[TblCaLamViec] ([MaCa])
GO
ALTER TABLE [dbo].[TblChamCong] CHECK CONSTRAINT [FK_TblChamCong_TblCaLamViec]
GO

ALTER TABLE [dbo].[TblLuongThang]  WITH CHECK ADD  CONSTRAINT [FK_TblLuongThang_TblNhanVien] FOREIGN KEY([MaNV])
REFERENCES [dbo].[TblNhanVien] ([MaNV])
GO
ALTER TABLE [dbo].[TblLuongThang] CHECK CONSTRAINT [FK_TblLuongThang_TblNhanVien]
GO

ALTER TABLE [dbo].[TblHoaHong]  WITH CHECK ADD  CONSTRAINT [FK_TblHoaHong_TblNhanVien] FOREIGN KEY([MaNV])
REFERENCES [dbo].[TblNhanVien] ([MaNV])
GO
ALTER TABLE [dbo].[TblHoaHong] CHECK CONSTRAINT [FK_TblHoaHong_TblNhanVien]
GO

ALTER TABLE [dbo].[TblBaoHiem]  WITH CHECK ADD  CONSTRAINT [FK_TblBaoHiem_TblNhanVien] FOREIGN KEY([MaNV])
REFERENCES [dbo].[TblNhanVien] ([MaNV])
GO
ALTER TABLE [dbo].[TblBaoHiem] CHECK CONSTRAINT [FK_TblBaoHiem_TblNhanVien]
GO

-- Insert sample data
-- Thêm dữ liệu Cửa hàng
INSERT [dbo].[TblCuaHang] ([MaCuaHang], [TenCuaHang], [DiaChi], [SDT], [GhiChu]) VALUES (N'CH001     ', N'Cửa hàng trung tâm', N'123 Đường Nguyễn Huệ, Quận 1, TP.HCM', N'02838234567     ', N'Cửa hàng chính')
INSERT [dbo].[TblCuaHang] ([MaCuaHang], [TenCuaHang], [DiaChi], [SDT], [GhiChu]) VALUES (N'CH002     ', N'Cửa hàng Quận 3', N'456 Đường Lê Văn Sỹ, Quận 3, TP.HCM', N'02838234568     ', N'Chi nhánh Quận 3')
INSERT [dbo].[TblCuaHang] ([MaCuaHang], [TenCuaHang], [DiaChi], [SDT], [GhiChu]) VALUES (N'CH003     ', N'Cửa hàng Quận 7', N'789 Đường Nguyễn Thị Thập, Quận 7, TP.HCM', N'02838234569     ', N'Chi nhánh Quận 7')
INSERT [dbo].[TblCuaHang] ([MaCuaHang], [TenCuaHang], [DiaChi], [SDT], [GhiChu]) VALUES (N'CH004     ', N'Cửa hàng Quận 10', N'321 Đường 3/2, Quận 10, TP.HCM', N'02838234570     ', N'Chi nhánh Quận 10')
INSERT [dbo].[TblCuaHang] ([MaCuaHang], [TenCuaHang], [DiaChi], [SDT], [GhiChu]) VALUES (N'CH005     ', N'Cửa hàng Bình Thạnh', N'654 Đường Xô Viết Nghệ Tĩnh, Bình Thạnh, TP.HCM', N'02838234571     ', N'Chi nhánh Bình Thạnh')

-- Thêm dữ liệu Bộ phận
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP01      ', N'Bán hàng', N'Bộ phận bán hàng')
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP02      ', N'Kho', N'Bộ phận quản lý kho')
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP03      ', N'Chăm sóc khách hàng', N'Bộ phận CSKH')
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP04      ', N'Kế toán', N'Bộ phận kế toán')
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP05      ', N'Bảo vệ', N'Bộ phận bảo vệ')
INSERT [dbo].[TblBoPhan] ([MaBoPhan], [TenBoPhan], [GhiChu]) VALUES (N'BP06      ', N'Vệ sinh', N'Bộ phận vệ sinh')

-- Thêm dữ liệu Ca làm việc
INSERT [dbo].[TblCaLamViec] ([MaCa], [TenCa], [GioBatDau], [GioKetThuc], [GhiChu]) VALUES (N'CA01      ', N'Ca sáng', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), N'Ca sáng')
INSERT [dbo].[TblCaLamViec] ([MaCa], [TenCa], [GioBatDau], [GioKetThuc], [GhiChu]) VALUES (N'CA02      ', N'Ca chiều', CAST(N'13:00:00' AS Time), CAST(N'17:00:00' AS Time), N'Ca chiều')
INSERT [dbo].[TblCaLamViec] ([MaCa], [TenCa], [GioBatDau], [GioKetThuc], [GhiChu]) VALUES (N'CA03      ', N'Ca tối', CAST(N'18:00:00' AS Time), CAST(N'22:00:00' AS Time), N'Ca tối')
INSERT [dbo].[TblCaLamViec] ([MaCa], [TenCa], [GioBatDau], [GioKetThuc], [GhiChu]) VALUES (N'CA04      ', N'Ca full', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), N'Ca cả ngày')
INSERT [dbo].[TblCaLamViec] ([MaCa], [TenCa], [GioBatDau], [GioKetThuc], [GhiChu]) VALUES (N'CA05      ', N'Ca đêm', CAST(N'22:00:00' AS Time), CAST(N'06:00:00' AS Time), N'Ca đêm')

-- Thêm dữ liệu Bảng lương
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML01      ', N'Nhân viên bán hàng', 5000000, 500000, CAST(1.0 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương cơ bản NV bán hàng')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML02      ', N'Quản lý cửa hàng', 10000000, 1000000, CAST(2.0 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương quản lý')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML03      ', N'Nhân viên kho', 4500000, 400000, CAST(0.9 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương NV kho')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML04      ', N'Nhân viên CSKH', 4800000, 450000, CAST(0.95 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương NV CSKH')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML05      ', N'Phó quản lý', 8000000, 800000, CAST(1.6 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương phó quản lý')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML06      ', N'Bảo vệ', 4000000, 300000, CAST(0.8 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương bảo vệ')
INSERT [dbo].[TblBangLuong] ([MaLuong], [ChucVu], [LuongCoBan], [PhuCap], [HeSoLuong], [NgayNhap], [GhiChu]) VALUES (N'ML07      ', N'Vệ sinh', 3800000, 250000, CAST(0.75 AS Decimal(18, 0)), CAST(N'2025-01-01' AS DateTime), N'Lương vệ sinh')

-- Thêm dữ liệu Nhân viên
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV001     ', N'CH001     ', N'BP01      ', N'Nguyễn Văn An', CAST(N'1990-05-15' AS DateTime), N'Nam', N'001234567890', CAST(N'2010-05-20' AS DateTime), N'Công an TP.HCM', N'123 Đường Lê Lợi, Quận 1, TP.HCM', N'0901234567     ', N'nguyenvanan@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-01-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-01-01' AS DateTime), N'Đang làm việc', N'Nhân viên chăm chỉ')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV002     ', N'CH001     ', N'BP01      ', N'Trần Thị Bình', CAST(N'1992-08-20' AS DateTime), N'Nữ', N'001234567891', CAST(N'2012-08-25' AS DateTime), N'Công an TP.HCM', N'456 Đường Nguyễn Trãi, Quận 1, TP.HCM', N'0901234568     ', N'tranthibinh@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-02-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-02-01' AS DateTime), N'Đang làm việc', N'Nhân viên nhiệt tình')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV003     ', N'CH001     ', N'BP02      ', N'Lê Văn Cường', CAST(N'1988-03-10' AS DateTime), N'Nam', N'001234567892', CAST(N'2008-03-15' AS DateTime), N'Công an TP.HCM', N'789 Đường Pasteur, Quận 3, TP.HCM', N'0901234569     ', N'levancuong@email.com', N'Nhân viên kho', N'Hợp đồng lao động', CAST(N'2023-06-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2023-06-01' AS DateTime), N'Đang làm việc', N'Nhân viên có kinh nghiệm')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV004     ', N'CH001     ', N'BP01      ', N'Phạm Thị Dung', CAST(N'1995-11-25' AS DateTime), N'Nữ', N'001234567893', CAST(N'2015-11-30' AS DateTime), N'Công an TP.HCM', N'321 Đường Điện Biên Phủ, Quận Bình Thạnh, TP.HCM', N'0901234570     ', N'phamthidung@email.com', N'Quản lý cửa hàng', N'Hợp đồng lao động', CAST(N'2023-01-01' AS DateTime), CAST(N'2026-12-31' AS DateTime), CAST(N'2023-01-01' AS DateTime), N'Đang làm việc', N'Quản lý giỏi')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV005     ', N'CH002     ', N'BP01      ', N'Hoàng Văn Em', CAST(N'1993-07-12' AS DateTime), N'Nam', N'001234567894', CAST(N'2013-07-17' AS DateTime), N'Công an TP.HCM', N'654 Đường Lê Văn Sỹ, Quận 3, TP.HCM', N'0901234571     ', N'hoangvanem@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-03-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-03-01' AS DateTime), N'Đang làm việc', N'Nhân viên mới')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV006     ', N'CH002     ', N'BP03      ', N'Võ Thị Phương', CAST(N'1994-09-18' AS DateTime), N'Nữ', N'001234567895', CAST(N'2014-09-23' AS DateTime), N'Công an TP.HCM', N'987 Đường Cách Mạng Tháng 8, Quận 10, TP.HCM', N'0901234572     ', N'vothiphuong@email.com', N'Nhân viên CSKH', N'Hợp đồng lao động', CAST(N'2024-04-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-04-01' AS DateTime), N'Đang làm việc', N'CSKH tốt')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV007     ', N'CH002     ', N'BP01      ', N'Đặng Văn Giang', CAST(N'1991-04-05' AS DateTime), N'Nam', N'001234567896', CAST(N'2011-04-10' AS DateTime), N'Công an TP.HCM', N'147 Đường Nguyễn Thị Minh Khai, Quận 3, TP.HCM', N'0901234573     ', N'dangvangiang@email.com', N'Phó quản lý', N'Hợp đồng lao động', CAST(N'2023-08-01' AS DateTime), CAST(N'2026-12-31' AS DateTime), CAST(N'2023-08-01' AS DateTime), N'Đang làm việc', N'Phó quản lý có năng lực')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV008     ', N'CH003     ', N'BP01      ', N'Bùi Thị Hoa', CAST(N'1996-12-30' AS DateTime), N'Nữ', N'001234567897', CAST(N'2016-12-30' AS DateTime), N'Công an TP.HCM', N'258 Đường Nguyễn Thị Thập, Quận 7, TP.HCM', N'0901234574     ', N'buithihoa@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-05-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-05-01' AS DateTime), N'Đang làm việc', N'Nhân viên trẻ')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV009     ', N'CH003     ', N'BP02      ', N'Ngô Văn Ích', CAST(N'1989-06-22' AS DateTime), N'Nam', N'001234567898', CAST(N'2009-06-27' AS DateTime), N'Công an TP.HCM', N'369 Đường Huỳnh Tấn Phát, Quận 7, TP.HCM', N'0901234575     ', N'ngovanich@email.com', N'Nhân viên kho', N'Hợp đồng lao động', CAST(N'2023-09-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2023-09-01' AS DateTime), N'Đang làm việc', N'NV kho có kinh nghiệm')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV010     ', N'CH003     ', N'BP01      ', N'Lý Thị Kim', CAST(N'1997-02-14' AS DateTime), N'Nữ', N'001234567899', CAST(N'2017-02-19' AS DateTime), N'Công an TP.HCM', N'741 Đường Nguyễn Văn Linh, Quận 7, TP.HCM', N'0901234576     ', N'lythikim@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-06-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-06-01' AS DateTime), N'Đang làm việc', N'Nhân viên năng động')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV011     ', N'CH004     ', N'BP01      ', N'Phan Văn Long', CAST(N'1990-10-08' AS DateTime), N'Nam', N'001234567900', CAST(N'2010-10-13' AS DateTime), N'Công an TP.HCM', N'852 Đường 3/2, Quận 10, TP.HCM', N'0901234577     ', N'phanvanlong@email.com', N'Quản lý cửa hàng', N'Hợp đồng lao động', CAST(N'2023-03-01' AS DateTime), CAST(N'2026-12-31' AS DateTime), CAST(N'2023-03-01' AS DateTime), N'Đang làm việc', N'Quản lý xuất sắc')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV012     ', N'CH004     ', N'BP03      ', N'Trương Thị Mai', CAST(N'1993-01-28' AS DateTime), N'Nữ', N'001234567901', CAST(N'2013-02-02' AS DateTime), N'Công an TP.HCM', N'963 Đường Lý Thường Kiệt, Quận 10, TP.HCM', N'0901234578     ', N'truongthimai@email.com', N'Nhân viên CSKH', N'Hợp đồng lao động', CAST(N'2024-07-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-07-01' AS DateTime), N'Đang làm việc', N'CSKH chuyên nghiệp')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV013     ', N'CH004     ', N'BP01      ', N'Vũ Văn Nam', CAST(N'1992-05-16' AS DateTime), N'Nam', N'001234567902', CAST(N'2012-05-21' AS DateTime), N'Công an TP.HCM', N'159 Đường Sư Vạn Hạnh, Quận 10, TP.HCM', N'0901234579     ', N'vuvannam@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-08-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-08-01' AS DateTime), N'Đang làm việc', N'Nhân viên tận tâm')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV014     ', N'CH005     ', N'BP01      ', N'Đinh Thị Oanh', CAST(N'1995-08-03' AS DateTime), N'Nữ', N'001234567903', CAST(N'2015-08-08' AS DateTime), N'Công an TP.HCM', N'357 Đường Xô Viết Nghệ Tĩnh, Bình Thạnh, TP.HCM', N'0901234580     ', N'dinhthioanh@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-09-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-09-01' AS DateTime), N'Đang làm việc', N'Nhân viên tích cực')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV015     ', N'CH005     ', N'BP05      ', N'Lưu Văn Phúc', CAST(N'1987-11-19' AS DateTime), N'Nam', N'001234567904', CAST(N'2007-11-24' AS DateTime), N'Công an TP.HCM', N'468 Đường Bạch Đằng, Bình Thạnh, TP.HCM', N'0901234581     ', N'luuvanphuc@email.com', N'Bảo vệ', N'Hợp đồng lao động', CAST(N'2023-11-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2023-11-01' AS DateTime), N'Đang làm việc', N'Bảo vệ có trách nhiệm')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV016     ', N'CH001     ', N'BP06      ', N'Nguyễn Thị Quỳnh', CAST(N'1994-04-27' AS DateTime), N'Nữ', N'001234567905', CAST(N'2014-05-02' AS DateTime), N'Công an TP.HCM', N'579 Đường Đinh Tiên Hoàng, Quận 1, TP.HCM', N'0901234582     ', N'nguyenthiquynh@email.com', N'Vệ sinh', N'Hợp đồng lao động', CAST(N'2024-10-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-10-01' AS DateTime), N'Đang làm việc', N'Vệ sinh cẩn thận')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV017     ', N'CH002     ', N'BP01      ', N'Trần Văn Rạng', CAST(N'1991-09-11' AS DateTime), N'Nam', N'001234567906', CAST(N'2011-09-16' AS DateTime), N'Công an TP.HCM', N'680 Đường Võ Văn Tần, Quận 3, TP.HCM', N'0901234583     ', N'tranvanrang@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2024-11-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-11-01' AS DateTime), N'Đang làm việc', N'Nhân viên nhiệt huyết')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV018     ', N'CH003     ', N'BP03      ', N'Lê Thị Sương', CAST(N'1996-07-04' AS DateTime), N'Nữ', N'001234567907', CAST(N'2016-07-09' AS DateTime), N'Công an TP.HCM', N'791 Đường Nguyễn Thị Thập, Quận 7, TP.HCM', N'0901234584     ', N'lethisuong@email.com', N'Nhân viên CSKH', N'Hợp đồng lao động', CAST(N'2024-12-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2024-12-01' AS DateTime), N'Đang làm việc', N'CSKH tốt')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV019     ', N'CH004     ', N'BP02      ', N'Phạm Văn Tài', CAST(N'1988-12-21' AS DateTime), N'Nam', N'001234567908', CAST(N'2008-12-26' AS DateTime), N'Công an TP.HCM', N'802 Đường Lạc Long Quân, Quận 10, TP.HCM', N'0901234585     ', N'phamvantai@email.com', N'Nhân viên kho', N'Hợp đồng lao động', CAST(N'2023-12-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2023-12-01' AS DateTime), N'Đang làm việc', N'NV kho giỏi')
INSERT [dbo].[TblNhanVien] ([MaNV], [MaCuaHang], [MaBoPhan], [HoTen], [NgaySinh], [GioiTinh], [CMND], [NgayCap], [NoiCap], [DiaChi], [SDT], [Email], [ChucVu], [LoaiHD], [NgayKy], [NgayHetHan], [NgayVaoLam], [TrangThai], [GhiChu]) VALUES (N'NV020     ', N'CH005     ', N'BP01      ', N'Hoàng Thị Uyên', CAST(N'1997-03-09' AS DateTime), N'Nữ', N'001234567909', CAST(N'2017-03-14' AS DateTime), N'Công an TP.HCM', N'913 Đường Phạm Văn Đồng, Bình Thạnh, TP.HCM', N'0901234586     ', N'hoangthiyen@email.com', N'Nhân viên bán hàng', N'Hợp đồng lao động', CAST(N'2025-01-01' AS DateTime), CAST(N'2025-12-31' AS DateTime), CAST(N'2025-01-01' AS DateTime), N'Đang làm việc', N'Nhân viên mới nhất')

-- Thêm dữ liệu Chấm công (tháng 1/2025)
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV001     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Làm đủ giờ')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV001     ', CAST(N'2025-01-03' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Làm đủ giờ')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV001     ', CAST(N'2025-01-04' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'18:00:00' AS Time), CAST(9.0 AS Decimal(4, 2)), N'Có mặt', N'Tăng ca 1 giờ')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV002     ', CAST(N'2025-01-02' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca sáng')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV002     ', CAST(N'2025-01-03' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca sáng')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV003     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Làm đủ giờ')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV004     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Quản lý')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV005     ', CAST(N'2025-01-02' AS DateTime), N'CA02      ', CAST(N'13:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca chiều')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV006     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'CSKH')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV007     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Phó quản lý')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV008     ', CAST(N'2025-01-02' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca sáng')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV009     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'NV kho')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV010     ', CAST(N'2025-01-02' AS DateTime), N'CA02      ', CAST(N'13:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca chiều')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV011     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Quản lý')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV012     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'CSKH')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV013     ', CAST(N'2025-01-02' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca sáng')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV014     ', CAST(N'2025-01-02' AS DateTime), N'CA02      ', CAST(N'13:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca chiều')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV015     ', CAST(N'2025-01-02' AS DateTime), N'CA05      ', CAST(N'22:00:00' AS Time), CAST(N'06:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Ca đêm')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV016     ', CAST(N'2025-01-02' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Vệ sinh')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV017     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'Làm đủ giờ')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV018     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'CSKH')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV019     ', CAST(N'2025-01-02' AS DateTime), N'CA04      ', CAST(N'08:00:00' AS Time), CAST(N'17:00:00' AS Time), CAST(8.0 AS Decimal(4, 2)), N'Có mặt', N'NV kho')
INSERT [dbo].[TblChamCong] ([MaNV], [Ngay], [MaCa], [GioVao], [GioRa], [SoGioLam], [TrangThai], [GhiChu]) VALUES (N'NV020     ', CAST(N'2025-01-02' AS DateTime), N'CA01      ', CAST(N'08:00:00' AS Time), CAST(N'12:00:00' AS Time), CAST(4.0 AS Decimal(4, 2)), N'Có mặt', N'Ca sáng')

-- Thêm dữ liệu Hoa hồng
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH001     ', N'NV001     ', CAST(N'2025-01-05' AS DateTime), 5000000, CAST(2.5 AS Decimal(5, 2)), 125000, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH002     ', N'NV002     ', CAST(N'2025-01-05' AS DateTime), 4500000, CAST(2.5 AS Decimal(5, 2)), 112500, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH003     ', N'NV005     ', CAST(N'2025-01-05' AS DateTime), 6000000, CAST(2.5 AS Decimal(5, 2)), 150000, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH004     ', N'NV008     ', CAST(N'2025-01-05' AS DateTime), 5500000, CAST(2.5 AS Decimal(5, 2)), 137500, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH005     ', N'NV010     ', CAST(N'2025-01-05' AS DateTime), 4800000, CAST(2.5 AS Decimal(5, 2)), 120000, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH006     ', N'NV013     ', CAST(N'2025-01-05' AS DateTime), 5200000, CAST(2.5 AS Decimal(5, 2)), 130000, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH007     ', N'NV014     ', CAST(N'2025-01-05' AS DateTime), 4700000, CAST(2.5 AS Decimal(5, 2)), 117500, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH008     ', N'NV017     ', CAST(N'2025-01-05' AS DateTime), 5100000, CAST(2.5 AS Decimal(5, 2)), 127500, N'Hoa hồng tháng 1')
INSERT [dbo].[TblHoaHong] ([MaHoaHong], [MaNV], [Ngay], [DoanhThu], [TyLeHoaHong], [TienHoaHong], [GhiChu]) VALUES (N'HH009     ', N'NV020     ', CAST(N'2025-01-05' AS DateTime), 4900000, CAST(2.5 AS Decimal(5, 2)), 122500, N'Hoa hồng tháng 1')

-- Thêm dữ liệu Lương tháng (tháng 1/2025)
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV001     ', 1, 2025, N'ML01      ', 5000000, 22, 0, CAST(1.0 AS Decimal(4, 2)), 50000, 500000, 125000, 0, 5675000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV002     ', 1, 2025, N'ML01      ', 5000000, 20, 2, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 112500, 0, 5612500, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV003     ', 1, 2025, N'ML03      ', 4500000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 400000, 0, 0, 4900000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV004     ', 1, 2025, N'ML02      ', 10000000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 1000000, 0, 0, 11000000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV005     ', 1, 2025, N'ML01      ', 5000000, 21, 1, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 150000, 0, 5650000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV006     ', 1, 2025, N'ML04      ', 4800000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 450000, 0, 0, 5250000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV007     ', 1, 2025, N'ML05      ', 8000000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 800000, 0, 0, 8800000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV008     ', 1, 2025, N'ML01      ', 5000000, 20, 2, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 137500, 0, 5637500, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV009     ', 1, 2025, N'ML03      ', 4500000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 400000, 0, 0, 4900000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV010     ', 1, 2025, N'ML01      ', 5000000, 21, 1, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 120000, 0, 5620000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV011     ', 1, 2025, N'ML02      ', 10000000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 1000000, 0, 0, 11000000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV012     ', 1, 2025, N'ML04      ', 4800000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 450000, 0, 0, 5250000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV013     ', 1, 2025, N'ML01      ', 5000000, 20, 2, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 130000, 0, 5630000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV014     ', 1, 2025, N'ML01      ', 5000000, 21, 1, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 117500, 0, 5617500, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV015     ', 1, 2025, N'ML06      ', 4000000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 300000, 0, 0, 4300000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV016     ', 1, 2025, N'ML07      ', 3800000, 20, 2, CAST(0.0 AS Decimal(4, 2)), 0, 250000, 0, 0, 4050000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV017     ', 1, 2025, N'ML01      ', 5000000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 127500, 0, 5627500, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV018     ', 1, 2025, N'ML04      ', 4800000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 450000, 0, 0, 5250000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV019     ', 1, 2025, N'ML03      ', 4500000, 22, 0, CAST(0.0 AS Decimal(4, 2)), 0, 400000, 0, 0, 4900000, N'Lương tháng 1/2025')
INSERT [dbo].[TblLuongThang] ([MaNV], [Thang], [Nam], [MaLuong], [LuongCoBan], [SoNgayCong], [SoNgayNghi], [SoGioTangCa], [TienTangCa], [PhuCap], [HoaHong], [KhauTru], [TongLuong], [GhiChu]) VALUES (N'NV020     ', 1, 2025, N'ML01      ', 5000000, 20, 2, CAST(0.0 AS Decimal(4, 2)), 0, 500000, 122500, 0, 5622500, N'Lương tháng 1/2025')

-- Thêm dữ liệu Bảo hiểm
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV001     ', N'ML01      ', N'BH001234567890', CAST(N'2024-01-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV002     ', N'ML01      ', N'BH001234567891', CAST(N'2024-02-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV003     ', N'ML03      ', N'BH001234567892', CAST(N'2023-06-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV004     ', N'ML02      ', N'BH001234567893', CAST(N'2023-01-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV005     ', N'ML01      ', N'BH001234567894', CAST(N'2024-03-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV006     ', N'ML04      ', N'BH001234567895', CAST(N'2024-04-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV007     ', N'ML05      ', N'BH001234567896', CAST(N'2023-08-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV008     ', N'ML01      ', N'BH001234567897', CAST(N'2024-05-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV009     ', N'ML03      ', N'BH001234567898', CAST(N'2023-09-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV010     ', N'ML01      ', N'BH001234567899', CAST(N'2024-06-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV011     ', N'ML02      ', N'BH001234567900', CAST(N'2023-03-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV012     ', N'ML04      ', N'BH001234567901', CAST(N'2024-07-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV013     ', N'ML01      ', N'BH001234567902', CAST(N'2024-08-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV014     ', N'ML01      ', N'BH001234567903', CAST(N'2024-09-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV015     ', N'ML06      ', N'BH001234567904', CAST(N'2023-11-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV016     ', N'ML07      ', N'BH001234567905', CAST(N'2024-10-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV017     ', N'ML01      ', N'BH001234567906', CAST(N'2024-11-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV018     ', N'ML04      ', N'BH001234567907', CAST(N'2024-12-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV019     ', N'ML03      ', N'BH001234567908', CAST(N'2023-12-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')
INSERT [dbo].[TblBaoHiem] ([MaNV], [MaLuong], [MaSoBH], [NgayCapSo], [NoiCapSo], [GhiChu]) VALUES (N'NV020     ', N'ML01      ', N'BH001234567909', CAST(N'2025-01-15' AS DateTime), N'Bảo hiểm xã hội TP.HCM', N'Bảo hiểm đầy đủ')

-- Thêm dữ liệu User
INSERT [dbo].[TblUser] ([Username], [Password], [MaNV], [ChucVu], [QuyenHan]) VALUES (N'admin', N'admin', NULL, N'Administrator', N'Admin')
INSERT [dbo].[TblUser] ([Username], [Password], [MaNV], [ChucVu], [QuyenHan]) VALUES (N'manager', N'manager', NULL, N'Quản lý', N'Manager')
INSERT [dbo].[TblUser] ([Username], [Password], [MaNV], [ChucVu], [QuyenHan]) VALUES (N'staff', N'staff', NULL, N'Nhân viên', N'Staff')
INSERT [dbo].[TblUser] ([Username], [Password], [MaNV], [ChucVu], [QuyenHan]) VALUES (N'direct', N'direct', NULL, N'Direction', N'Admin')

GO





