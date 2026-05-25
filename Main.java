import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.DecimalFormat;

public class Main extends JFrame {
        Connection con;
        JTable table;
        DefaultTableModel model;
        JPanel mainPanel;
        JPanel topCards;
        JPanel actionPanel;
        String currentPage = "";

        // ================== MAIN ==================
        public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> new Main());
        }

        // ================== CONSTRUCTOR ==================
        public Main() {
                connectDatabase();
                showLoginScreen();
        }

        // ================== KẾT NỐI SQL ==================
        public void connectDatabase() {
                try {
                        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                        String url = "jdbc:sqlserver://localhost:1433;"
                                        + "databaseName=Game;"
                                        + "encrypt=true;"
                                        + "trustServerCertificate=true";

                        String user = "sa";
                        String password = "123456";
                        con = DriverManager.getConnection(url, user, password);
                        System.out.println("Kết nối SQL thành công!");

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, e.toString());
                }
        }

        // ================== ĐĂNG NHẬP ==================
        public void showLoginScreen() {
                setTitle("ĐĂNG NHẬP");
                setSize(400, 250);
                setLocationRelativeTo(null);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                JPanel panel = new JPanel();

                panel.setLayout(null);

                JLabel lbTitle = new JLabel("ĐĂNG NHẬP ADMIN");

                lbTitle.setFont(new Font("Arial", Font.BOLD, 20));

                lbTitle.setBounds(90, 20, 250, 30);

                JLabel lbUser = new JLabel("Username:");

                lbUser.setBounds(50, 70, 100, 30);

                JTextField txtUser = new JTextField();

                txtUser.setBounds(150, 70, 180, 30);

                JLabel lbPass = new JLabel("Password:");

                lbPass.setBounds(50, 120, 100, 30);

                JPasswordField txtPass = new JPasswordField();

                txtPass.setBounds(150, 120, 180, 30);

                JButton btnLogin = new JButton("Đăng nhập");

                btnLogin.setBounds(130, 170, 120, 30);

                panel.add(lbTitle);
                panel.add(lbUser);
                panel.add(txtUser);
                panel.add(lbPass);
                panel.add(txtPass);
                panel.add(btnLogin);
                add(panel);

                // ===== LOGIN EVENT =====
                btnLogin.addActionListener(e -> {
                        String user = txtUser.getText();
                        String pass = String.valueOf(txtPass.getPassword());

                        if ((user.equals("admin") && pass.equals("123456"))
                                        || (user.equals("staff01") && pass.equals("123456"))) {

                                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
                                remove(panel);
                                showDashboard();
                                revalidate();
                                repaint();

                        } else {
                                JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!");
                        }
                });

                setVisible(true);
        }

        // ================== DASHBOARD ==================
        public void showDashboard() {
                setTitle("QUẢN LÝ GAME STORE");
                setSize(1300, 700);
                setLayout(new BorderLayout());

                // ===== SIDEBAR =====
                JPanel sidebar = new JPanel();

                sidebar.setPreferredSize(new Dimension(220, 700));
                sidebar.setBackground(new Color(15, 15, 20));
                sidebar.setLayout(new GridLayout(12, 1, 10, 10));

                JLabel title = new JLabel("GAME STORE");

                title.setForeground(Color.WHITE);
                title.setHorizontalAlignment(SwingConstants.CENTER);
                title.setFont(new Font("Arial", Font.BOLD, 26));

                JButton btnHome = new JButton("Trang chủ");
                JButton btnGame = new JButton("Quản lý game");
                JButton btnCustomer = new JButton("Quản lý khách hàng");
                JButton btnInvoice = new JButton("Quản lý hóa đơn");
                JButton btnRent = new JButton("Quản lý phiếu thuê");
                JButton btnStatistic = new JButton("Thống kê");
                JButton btnLogout = new JButton("Đăng xuất");

                styleButton(btnHome);
                styleButton(btnGame);
                styleButton(btnCustomer);
                styleButton(btnInvoice);
                styleButton(btnRent);
                styleButton(btnStatistic);
                styleButton(btnLogout);

                sidebar.add(title);
                sidebar.add(btnHome);
                sidebar.add(btnGame);
                sidebar.add(btnCustomer);
                sidebar.add(btnInvoice);
                sidebar.add(btnRent);
                sidebar.add(btnStatistic);
                sidebar.add(btnLogout);

                // ===== MAIN PANEL =====
                mainPanel = new JPanel();
                mainPanel.setBackground(new Color(24, 26, 32));
                mainPanel.setLayout(new BorderLayout());

                // ===== TOP CARDS =====
                topCards = new JPanel();
                topCards.setBackground(new Color(24, 26, 32));
                topCards.setLayout(new GridLayout(1, 4, 15, 15));

                JPanel cardGame;
                JPanel cardRevenue;
                JPanel cardRent;
                JPanel cardCustomer;

                cardGame = createCard("Tổng Game", "0", new Color(98, 102, 244));
                cardCustomer = createCard("Khách Hàng", "0", new Color(225, 112, 85));
                cardRent = createCard("Đang Thuê", "0", new Color(253, 203, 110));
                cardRevenue = createCard("Doanh Thu", "0", new Color(0, 184, 148));

                topCards.add(cardGame);
                topCards.add(cardCustomer);
                topCards.add(cardRent);
                topCards.add(cardRevenue);

                // ===== TABLE =====
                model = new DefaultTableModel();

                table = new JTable(model);
                table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
                table.setBackground(new Color(30, 30, 40));
                table.setForeground(Color.WHITE);
                table.setRowHeight(28);
                table.setFont(new Font("Arial", Font.PLAIN, 14));
                table.getTableHeader().setBackground(new Color(45, 52, 70));
                table.getTableHeader().setForeground(Color.WHITE);
                table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

                JScrollPane scrollPane = new JScrollPane(table);

                actionPanel = new JPanel();
                actionPanel.setBackground(new Color(24, 26, 32));

                JButton btnAdd = new JButton("Thêm");
                JButton btnEdit = new JButton("Sửa");
                JButton btnDelete = new JButton("Xóa");

                styleButton(btnAdd);
                styleButton(btnEdit);
                styleButton(btnDelete);

                actionPanel.add(btnAdd);
                actionPanel.add(btnEdit);
                actionPanel.add(btnDelete);

                mainPanel.add(topCards, BorderLayout.NORTH);
                mainPanel.add(actionPanel, BorderLayout.SOUTH);
                mainPanel.add(scrollPane, BorderLayout.CENTER);

                add(sidebar, BorderLayout.WEST);
                add(mainPanel, BorderLayout.CENTER);

                // ===== EVENTS =====
                btnHome.addActionListener(e -> showHome());
                btnGame.addActionListener(e -> loadGameData());
                btnCustomer.addActionListener(e -> loadCustomerData());
                btnInvoice.addActionListener(e -> loadInvoiceData());
                btnRent.addActionListener(e -> loadRentData());
                btnStatistic.addActionListener(e -> loadStatistic());
                btnLogout.addActionListener(e -> {
                        dispose();
                        new Main();
                });

                // ===== THÊM KHÁCH HÀNG VÀ SẢN PHẨM =====
                btnAdd.addActionListener(e -> {
                        if (currentPage.equals("CUSTOMER")) {
                                addCustomer();
                        }

                        if (currentPage.equals("GAME")) {
                                addGame();
                        }

                        if (currentPage.equals("INVOICE")) {
                                addInvoice();
                        }

                        if (currentPage.equals("RENT")) {
                                addRent();
                        }
                });

                btnDelete.addActionListener(e -> {
                        if (currentPage.equals("CUSTOMER")) {
                                deleteCustomer();
                        }

                        if (currentPage.equals("GAME")) {
                                deleteGame();
                        }

                        if (currentPage.equals("INVOICE")) {
                                deleteInvoice();
                        }

                        if (currentPage.equals("RENT")) {
                                deleteRent();
                        }
                });

                btnEdit.addActionListener(e -> {
                        if (currentPage.equals("CUSTOMER")) {
                                editCustomer();
                        }

                        if (currentPage.equals("GAME")) {
                                editGame();
                        }

                        if (currentPage.equals("INVOICE")) {
                                editInvoice();
                        }

                        if (currentPage.equals("RENT")) {
                                editRent();
                        }
                });

                showHome();
                updateDashboardCards();
                setVisible(true);
        }

        // ================== TRANG CHỦ ==================

        public void showHome() {
                currentPage = "HOME";

                model.setRowCount(0);

                String[] columns = { "GAME STORE" };

                model.setColumnIdentifiers(columns);
                model.addRow(new Object[] { "CHÀO MỪNG ĐẾN HỆ THỐNG QUẢN LÝ GAME STORE" });

                table.setRowHeight(40);
                table.setFont(new Font("Arial", Font.PLAIN, 18));
                table.setForeground(Color.WHITE);
                table.setBackground(new Color(24, 26, 32));
                table.setSelectionBackground(new Color(24, 26, 32));
                table.setSelectionForeground(Color.WHITE);

                // HEADER
                table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

                // CĂN GIỮA DỮ LIỆU
                DefaultTableCellRenderer center = new DefaultTableCellRenderer();

                center.setHorizontalAlignment(SwingConstants.CENTER);

                table.getColumnModel()
                                .getColumn(0)
                                .setCellRenderer(center);
        }

        // ================== KHÁCH HÀNG ==================
        public void loadCustomerData() {
                currentPage = "CUSTOMER";

                try {
                        model.setRowCount(0);
                        String[] columns = {
                                        "Mã KH",
                                        "Họ Tên",
                                        "SĐT",
                                        "Email",
                                        "Địa Chỉ"
                        };

                        model.setColumnIdentifiers(columns);

                        String sql = "SELECT * FROM KHACHHANG";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(sql);

                        while (rs.next()) {
                                model.addRow(new Object[] {
                                                rs.getInt("MaKH"),
                                                rs.getString("HoTen"),
                                                rs.getString("SDT"),
                                                rs.getString("Email"),
                                                rs.getString("DiaChi")
                                });
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void addCustomer() {
                try {
                        JTextField txtMaKH = new JTextField();
                        JTextField txtHoTen = new JTextField();
                        JTextField txtSDT = new JTextField();
                        JTextField txtEmail = new JTextField();
                        JTextField txtDiaChi = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

                        panel.add(new JLabel("Mã KH:"));
                        panel.add(txtMaKH);

                        panel.add(new JLabel("Họ tên:"));
                        panel.add(txtHoTen);

                        panel.add(new JLabel("SĐT:"));
                        panel.add(txtSDT);

                        panel.add(new JLabel("Email:"));
                        panel.add(txtEmail);

                        panel.add(new JLabel("Địa chỉ:"));
                        panel.add(txtDiaChi);

                        int result = JOptionPane.showConfirmDialog(this, panel,"THÊM KHÁCH HÀNG", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {

                                String sql = "INSERT INTO KHACHHANG VALUES (?, ?, ?, ?, ?)";

                                PreparedStatement ps = con.prepareStatement(sql);

                                ps.setInt(1, Integer.parseInt(txtMaKH.getText()));
                                ps.setString(2, txtHoTen.getText());
                                ps.setString(3, txtSDT.getText());
                                ps.setString(4, txtEmail.getText());
                                ps.setString(5, txtDiaChi.getText());
                                ps.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Thêm khách hàng thành công!");

                                loadCustomerData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void deleteCustomer() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this, "Chọn khách hàng cần xóa");
                                return;
                        }

                        int maKH = (int) model.getValueAt(row, 0);

                        String sql = "DELETE FROM KHACHHANG WHERE MaKH=?";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setInt(1, maKH);
                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Xóa thành công!");

                        loadCustomerData();
                        updateDashboardCards();

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void editCustomer() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this,"Chọn khách hàng cần sửa");
                                return;
                        }

                        int maKH = (int) model.getValueAt(row, 0);

                        JTextField txtHoTen = new JTextField(model.getValueAt(row, 1).toString());
                        JTextField txtSDT = new JTextField(model.getValueAt(row, 2).toString());
                        JTextField txtEmail = new JTextField(model.getValueAt(row, 3).toString());
                        JTextField txtDiaChi = new JTextField(model.getValueAt(row, 4).toString());

                        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

                        panel.add(new JLabel("Họ tên:"));
                        panel.add(txtHoTen);

                        panel.add(new JLabel("SĐT:"));
                        panel.add(txtSDT);

                        panel.add(new JLabel("Email:"));
                        panel.add(txtEmail);

                        panel.add(new JLabel("Địa chỉ:"));
                        panel.add(txtDiaChi);

                        int result = JOptionPane.showConfirmDialog(this, panel,"SỬA KHÁCH HÀNG", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                String sql = "UPDATE KHACHHANG " +
                                                "SET HoTen=?, SDT=?, Email=?, DiaChi=? " +
                                                "WHERE MaKH=?";

                                PreparedStatement ps = con.prepareStatement(sql);

                                ps.setString(1, txtHoTen.getText());
                                ps.setString(2, txtSDT.getText());
                                ps.setString(3, txtEmail.getText());
                                ps.setString(4, txtDiaChi.getText());
                                ps.setInt(5, maKH);
                                ps.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Sửa khách hàng thành công!");

                                loadCustomerData();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== GAME ==================
        public void loadGameData() {
                currentPage = "GAME";

                try {
                        model.setRowCount(0);
                        String[] columns = {
                                        "Mã SP",
                                        "Tên Game",
                                        "Thể Loại",
                                        "Nền Tảng",
                                        "Giá Bán",
                                        "Giá Thuê",
                                        "Số Lượng Nhập",
                                        "Số Lượng Còn",
                                        "Trạng Thái"
                        };

                        model.setColumnIdentifiers(columns);

                        String sql = "SELECT SANPHAM.MaSP, " +
                                        "TenGame, " +
                                        "TheLoai, " +
                                        "NenTang, " +
                                        "GiaBan, " +
                                        "GiaThueNgay, " +
                                        "SoLuongNhap, " +
                                        "SoLuongCon, " +
                                        "CASE " +
                                        "WHEN SoLuongCon = 0 THEN N'Het hang' " +
                                        "ELSE N'Con hang' " +
                                        "END AS TrangThai " +
                                        "FROM GAME " +
                                        "JOIN SANPHAM " +
                                        "ON GAME.MaGame = SANPHAM.MaGame";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(sql);

                        DecimalFormat df = new DecimalFormat("#,###");

                        while (rs.next()) {
                                String giaBan = df.format(rs.getDouble("GiaBan")) + " VNĐ";

                                String giaThue = df.format(rs.getDouble("GiaThueNgay")) + " VNĐ";

                                model.addRow(new Object[] {
                                                rs.getInt("MaSP"),
                                                rs.getString("TenGame"),
                                                rs.getString("TheLoai"),
                                                rs.getString("NenTang"),
                                                giaBan,
                                                giaThue,
                                                rs.getInt("SoLuongNhap"),
                                                rs.getInt("SoLuongCon"),
                                                rs.getString("TrangThai")
                                });
                        }

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, e.toString());
                }
        }

        // ================== THÊM GAME ==================
        public void addGame() {
                try {
                        JTextField txtMaGame = new JTextField();
                        JTextField txtTenGame = new JTextField();
                        JTextField txtTheLoai = new JTextField();
                        JTextField txtNenTang = new JTextField();
                        JTextField txtMaSP = new JTextField();
                        JTextField txtGiaBan = new JTextField();
                        JTextField txtGiaThue = new JTextField();
                        JTextField txtSoLuong = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

                        panel.add(new JLabel("Mã Game:"));
                        panel.add(txtMaGame);

                        panel.add(new JLabel("Tên Game:"));
                        panel.add(txtTenGame);

                        panel.add(new JLabel("Thể Loại:"));
                        panel.add(txtTheLoai);

                        panel.add(new JLabel("Nền Tảng:"));
                        panel.add(txtNenTang);

                        panel.add(new JLabel("Mã Sản Phẩm:"));
                        panel.add(txtMaSP);

                        panel.add(new JLabel("Giá Bán:"));
                        panel.add(txtGiaBan);

                        panel.add(new JLabel("Giá Thuê:"));
                        panel.add(txtGiaThue);

                        panel.add(new JLabel("Số Lượng Nhập:"));
                        panel.add(txtSoLuong);

                        int result = JOptionPane.showConfirmDialog(this, panel,"THÊM GAME", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                String checkGame = "SELECT COUNT(*) AS SL FROM GAME WHERE MaGame=?";

                                PreparedStatement psCheck = con.prepareStatement(checkGame);

                                psCheck.setInt(1, Integer.parseInt(txtMaGame.getText()));

                                ResultSet rs = psCheck.executeQuery();

                                rs.next();

                                int sl = rs.getInt("SL");

                                if (sl == 0) {
                                        String sqlGame = "INSERT INTO GAME VALUES (?, ?, ?, ?)";

                                        PreparedStatement psGame = con.prepareStatement(sqlGame);

                                        psGame.setInt(1, Integer.parseInt(txtMaGame.getText()));
                                        psGame.setString(2, txtTenGame.getText());
                                        psGame.setString(3, txtTheLoai.getText());
                                        psGame.setString(4, txtNenTang.getText());
                                        psGame.executeUpdate();
                                }

                                String sqlSP = "INSERT INTO SANPHAM VALUES (?, ?, ?, ?, ?, ?)";

                                PreparedStatement psSP = con.prepareStatement(sqlSP);

                                psSP.setInt(1, Integer.parseInt(txtMaSP.getText()));
                                psSP.setInt(2, Integer.parseInt(txtMaGame.getText()));
                                psSP.setDouble(3, Double.parseDouble(txtGiaBan.getText()));
                                psSP.setDouble(4, Double.parseDouble(txtGiaThue.getText()));
                                psSP.setInt(5, Integer.parseInt(txtSoLuong.getText()));
                                psSP.setInt(6, Integer.parseInt(txtSoLuong.getText()));
                                psSP.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Thêm game thành công!");

                                loadGameData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== XÓA GAME ==================
        public void deleteGame() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this, "Chọn game cần xóa");
                                return;
                        }

                        int maSP = (int) model.getValueAt(row, 0);

                        // ===== LẤY MAGAME =====
                        String sqlGet = "SELECT MaGame FROM SANPHAM WHERE MaSP=?";

                        PreparedStatement psGet = con.prepareStatement(sqlGet);

                        psGet.setInt(1, maSP);

                        ResultSet rs = psGet.executeQuery();

                        int maGame = 0;

                        if (rs.next()) {
                                maGame = rs.getInt("MaGame");
                        }

                        // ===== XÓA SANPHAM =====
                        String sqlSP = "DELETE FROM SANPHAM WHERE MaSP=?";

                        PreparedStatement psSP = con.prepareStatement(sqlSP);

                        psSP.setInt(1, maSP);

                        psSP.executeUpdate();

                        // ===== XÓA GAME =====

                        // ===== KIỂM TRA CÒN SẢN PHẨM KHÔNG =====
                        String checkSql = "SELECT COUNT(*) AS SL FROM SANPHAM WHERE MaGame=?";

                        PreparedStatement psCheck = con.prepareStatement(checkSql);

                        psCheck.setInt(1, maGame);

                        ResultSet rsCheck = psCheck.executeQuery();

                        if (rsCheck.next()) {
                                int sl = rsCheck.getInt("SL");

                                if (sl == 0) {
                                        String sqlGame = "DELETE FROM GAME WHERE MaGame=?";

                                        PreparedStatement psGame = con.prepareStatement(sqlGame);

                                        psGame.setInt(1, maGame);
                                        psGame.executeUpdate();
                                }
                        }

                        JOptionPane.showMessageDialog(this, "Xóa game thành công!");

                        loadGameData();
                        updateDashboardCards();

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== SỬA GAME ==================
        public void editGame() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this,"Chọn game cần sửa");
                                return;
                        }

                        int maSP = (int) model.getValueAt(row, 0);

                        JTextField txtTenGame = new JTextField(model.getValueAt(row, 1).toString());
                        JTextField txtTheLoai = new JTextField(model.getValueAt(row, 2).toString());
                        JTextField txtNenTang = new JTextField(model.getValueAt(row, 3).toString());
                        JTextField txtGiaBan = new JTextField(model.getValueAt(row, 4).toString()
                                                        .replace(" VNĐ", "")
                                                        .replace(",", ""));

                        JTextField txtGiaThue = new JTextField(model.getValueAt(row, 5).toString()
                                                        .replace(" VNĐ", "")
                                                        .replace(",", ""));

                        JTextField txtSoLuong = new JTextField(model.getValueAt(row, 6).toString());

                        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

                        panel.add(new JLabel("Tên Game:"));
                        panel.add(txtTenGame);

                        panel.add(new JLabel("Thể Loại:"));
                        panel.add(txtTheLoai);

                        panel.add(new JLabel("Nền Tảng:"));
                        panel.add(txtNenTang);

                        panel.add(new JLabel("Giá Bán:"));
                        panel.add(txtGiaBan);

                        panel.add(new JLabel("Giá Thuê:"));
                        panel.add(txtGiaThue);

                        panel.add(new JLabel("Số Lượng Nhập:"));
                        panel.add(txtSoLuong);

                        int result = JOptionPane.showConfirmDialog(this, panel,"SỬA GAME", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                String sqlGet = "SELECT MaGame FROM SANPHAM WHERE MaSP=?";

                                PreparedStatement psGet = con.prepareStatement(sqlGet);

                                psGet.setInt(1, maSP);

                                ResultSet rs = psGet.executeQuery();

                                int maGame = 0;

                                if (rs.next()) {
                                        maGame = rs.getInt("MaGame");
                                }

                                String sqlGame = "UPDATE GAME " +
                                                "SET TenGame=?, TheLoai=?, NenTang=? " +
                                                "WHERE MaGame=?";

                                PreparedStatement psGame = con.prepareStatement(sqlGame);

                                psGame.setString(1, txtTenGame.getText());
                                psGame.setString(2, txtTheLoai.getText());
                                psGame.setString(3, txtNenTang.getText());
                                psGame.setInt(4, maGame);
                                psGame.executeUpdate();

                                String sqlSP = "UPDATE SANPHAM " +
                                                "SET GiaBan=?, GiaThueNgay=?, SoLuongNhap=? " +
                                                "WHERE MaSP=?";

                                PreparedStatement psSP = con.prepareStatement(sqlSP);

                                psSP.setDouble(1, Double.parseDouble(txtGiaBan.getText()));
                                psSP.setDouble(2, Double.parseDouble(txtGiaThue.getText()));
                                psSP.setInt(3, Integer.parseInt(txtSoLuong.getText()));
                                psSP.setInt(4, maSP);
                                psSP.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Sửa game thành công!");

                                loadGameData();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== HÓA ĐƠN ==================
        public void loadInvoiceData() {
                currentPage = "INVOICE";

                try {
                        model.setRowCount(0);
                        String[] columns = {
                                        "Mã HD",
                                        "Khách hàng",
                                        "Game",
                                        "Ngày Lập",
                                        "Tổng Tiền"
                        };

                        model.setColumnIdentifiers(columns);

                        String sql = "SELECT HOADON.MaHD, " +
                                        "KHACHHANG.HoTen, " +
                                        "GAME.TenGame, " +
                                        "HOADON.NgayLap, " +
                                        "HOADON.TongTien " +
                                        "FROM HOADON " +
                                        "LEFT JOIN KHACHHANG " +
                                        "ON HOADON.MaKH = KHACHHANG.MaKH " +
                                        "LEFT JOIN CTHOADON " +
                                        "ON HOADON.MaHD = CTHOADON.MaHD " +
                                        "LEFT JOIN SANPHAM " +
                                        "ON CTHOADON.MaSP = SANPHAM.MaSP " +
                                        "LEFT JOIN GAME " +
                                        "ON SANPHAM.MaGame = GAME.MaGame";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(sql);

                        DecimalFormat df = new DecimalFormat("#,###");

                        while (rs.next()) {
                                String tongTien = df.format(rs.getDouble("TongTien")) + " VNĐ";

                                model.addRow(new Object[] {
                                                rs.getInt("MaHD"),
                                                rs.getString("HoTen"),
                                                rs.getString("TenGame"),
                                                rs.getString("NgayLap"),
                                                tongTien
                                });
                        }

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, e.toString());
                }
        }

        public void addInvoice() {
                try {
                        JTextField txtMaHD = new JTextField();
                        JTextField txtMaKH = new JTextField();
                        JTextField txtNgayLap = new JTextField();
                        JTextField txtTongTien = new JTextField();
                        JTextField txtMaSP = new JTextField();
                        JTextField txtMaUser = new JTextField();
                        JTextField txtTrangThai = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));

                        panel.add(new JLabel("Mã Hóa Đơn:"));
                        panel.add(txtMaHD);

                        panel.add(new JLabel("Mã Khách Hàng:"));
                        panel.add(txtMaKH);

                        panel.add(new JLabel("Ngày Lập:"));
                        panel.add(txtNgayLap);

                        panel.add(new JLabel("Tổng Tiền:"));
                        panel.add(txtTongTien);

                        panel.add(new JLabel("Mã Sản Phẩm:"));
                        panel.add(txtMaSP);

                        panel.add(new JLabel("Mã User:"));
                        panel.add(txtMaUser);

                        panel.add(new JLabel("Trạng Thái:"));
                        panel.add(txtTrangThai);

                        int result = JOptionPane.showConfirmDialog(this, panel,"THÊM HÓA ĐƠN", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                String checkSL = "SELECT SoLuongCon FROM SANPHAM WHERE MaSP=?";

                                PreparedStatement psCheck = con.prepareStatement(checkSL);

                                psCheck.setInt(1, Integer.parseInt(txtMaSP.getText()));

                                ResultSet rs = psCheck.executeQuery();

                                if (rs.next()) {
                                        int slCon = rs.getInt("SoLuongCon");

                                        if (slCon <= 0) {
                                                JOptionPane.showMessageDialog(this,"Game đã hết hàng!");
                                                return;
                                        }
                                }

                                String sql = "INSERT INTO HOADON " +
                                                "(MaHD, MaKH, NgayLap, TongTien, MaUser, TrangThai) " +
                                                "VALUES (?, ?, ?, ?, ?, ?)";

                                PreparedStatement ps = con.prepareStatement(sql);

                                ps.setInt(1, Integer.parseInt(txtMaHD.getText()));
                                ps.setInt(2, Integer.parseInt(txtMaKH.getText()));
                                ps.setString(3, txtNgayLap.getText());
                                ps.setDouble(4, Double.parseDouble(txtTongTien.getText()));
                                ps.setInt(5, Integer.parseInt(txtMaUser.getText()));
                                ps.setString(6, txtTrangThai.getText());
                                ps.executeUpdate();

                                String sqlCT = "INSERT INTO CTHOADON " +
                                                "(MaHD, MaSP, SoLuong, DonGia) " +
                                                "VALUES (?, ?, ?, ?)";

                                PreparedStatement psCT = con.prepareStatement(sqlCT);

                                psCT.setInt(1, Integer.parseInt(txtMaHD.getText()));
                                psCT.setInt(2, Integer.parseInt(txtMaSP.getText()));
                                psCT.setInt(3, 1);
                                psCT.setDouble(4, Double.parseDouble(txtTongTien.getText()));
                                psCT.executeUpdate();

                                String updateSL = "UPDATE SANPHAM " +
                                                "SET SoLuongCon = SoLuongCon - 1 " +
                                                "WHERE MaSP=?";

                                PreparedStatement psUpdate = con.prepareStatement(updateSL);

                                psUpdate.setInt(1, Integer.parseInt(txtMaSP.getText()));
                                psUpdate.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Thêm hóa đơn thành công!");

                                loadInvoiceData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void deleteInvoice() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this, "Chọn hóa đơn cần xóa");
                                return;
                        }

                        int maHD = (int) model.getValueAt(row, 0);

                        // ===== LẤY MASP =====

                        String sqlGet = "SELECT MaSP FROM CTHOADON WHERE MaHD=?";

                        PreparedStatement psGet = con.prepareStatement(sqlGet);

                        psGet.setInt(1, maHD);

                        ResultSet rs = psGet.executeQuery();

                        int maSP = 0;

                        if (rs.next()) {
                                maSP = rs.getInt("MaSP");
                        }

                        // ===== CỘNG LẠI SỐ LƯỢNG =====
                        String updateSL = "UPDATE SANPHAM " +
                                        "SET SoLuongCon = SoLuongCon + 1 " +
                                        "WHERE MaSP=?";

                        PreparedStatement psUpdate = con.prepareStatement(updateSL);

                        psUpdate.setInt(1, maSP);
                        psUpdate.executeUpdate();

                        // ===== XÓA CHI TIẾT HÓA ĐƠN =====

                        String sqlCT = "DELETE FROM CTHOADON WHERE MaHD=?";

                        PreparedStatement psCT = con.prepareStatement(sqlCT);

                        psCT.setInt(1, maHD);
                        psCT.executeUpdate();

                        // ===== XÓA HÓA ĐƠN =====
                        String sql = "DELETE FROM HOADON WHERE MaHD=?";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setInt(1, maHD);
                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Xóa hóa đơn thành công!");

                        loadInvoiceData();
                        updateDashboardCards();

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void editInvoice() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this,"Chọn hóa đơn cần sửa");
                                return;
                        }

                        int maHD = (int) model.getValueAt(row, 0);

                        // ===== LẤY DỮ LIỆU CŨ =====
                        String sqlGet = "SELECT HOADON.MaKH, " +
                                        "HOADON.NgayLap, " +
                                        "HOADON.TongTien, " +
                                        "CTHOADON.MaSP, " +
                                        "HOADON.MaUser, " +
                                        "HOADON.TrangThai " +
                                        "FROM HOADON " +
                                        "JOIN CTHOADON " +
                                        "ON HOADON.MaHD = CTHOADON.MaHD " +
                                        "WHERE HOADON.MaHD=?";

                        PreparedStatement psGet = con.prepareStatement(sqlGet);

                        psGet.setInt(1, maHD);

                        ResultSet rs = psGet.executeQuery();

                        if (!rs.next()) {
                                return;
                        }

                        JTextField txtMaKH = new JTextField(String.valueOf(rs.getInt("MaKH")));
                        JTextField txtNgayLap = new JTextField(rs.getString("NgayLap"));
                        JTextField txtTongTien = new JTextField(String.valueOf(rs.getDouble("TongTien")));
                        JTextField txtMaSP = new JTextField(String.valueOf(rs.getInt("MaSP")));
                        JTextField txtMaUser = new JTextField(String.valueOf(rs.getInt("MaUser")));
                        JTextField txtTrangThai = new JTextField(rs.getString("TrangThai"));

                        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

                        panel.add(new JLabel("Mã Khách Hàng:"));
                        panel.add(txtMaKH);

                        panel.add(new JLabel("Ngày Lập:"));
                        panel.add(txtNgayLap);

                        panel.add(new JLabel("Tổng Tiền:"));
                        panel.add(txtTongTien);

                        panel.add(new JLabel("Mã Sản Phẩm:"));
                        panel.add(txtMaSP);

                        panel.add(new JLabel("Mã User:"));
                        panel.add(txtMaUser);

                        panel.add(new JLabel("Trạng Thái:"));
                        panel.add(txtTrangThai);

                        int result = JOptionPane.showConfirmDialog(this, panel,"SỬA HÓA ĐƠN", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                // ===== UPDATE HOADON =====
                                String sqlHD = "UPDATE HOADON " +
                                                "SET MaKH=?, NgayLap=?, TongTien=?, " +
                                                "MaUser=?, TrangThai=? " +
                                                "WHERE MaHD=?";

                                PreparedStatement psHD = con.prepareStatement(sqlHD);

                                psHD.setInt(1, Integer.parseInt(txtMaKH.getText()));
                                psHD.setString(2, txtNgayLap.getText());
                                psHD.setDouble(3, Double.parseDouble(txtTongTien.getText()));
                                psHD.setInt(4, Integer.parseInt(txtMaUser.getText()));
                                psHD.setString(5, txtTrangThai.getText());
                                psHD.setInt(6, maHD);
                                psHD.executeUpdate();

                                // ===== UPDATE CTHOADON =====
                                String sqlCT = "UPDATE CTHOADON " +
                                                "SET MaSP=?, DonGia=? " +
                                                "WHERE MaHD=?";

                                PreparedStatement psCT = con.prepareStatement(sqlCT);

                                psCT.setInt(1, Integer.parseInt(txtMaSP.getText()));
                                psCT.setDouble(2, Double.parseDouble(txtTongTien.getText()));
                                psCT.setInt(3, maHD);
                                psCT.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Sửa hóa đơn thành công!");

                                loadInvoiceData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== PHIẾU THUÊ ==================
        public void loadRentData() {
                currentPage = "RENT";

                try {
                        model.setRowCount(0);
                        String[] columns = {
                                        "Mã PT",
                                        "Khách Hàng",
                                        "Game",
                                        "Ngày Thuê",
                                        "Ngày Trả DK",
                                        "Ngày Trả TT",
                                        "Tiền Cọc",
                                        "Tiền Phạt"
                        };

                        model.setColumnIdentifiers(columns);

                        String sql = "SELECT PHIEUTHUE.MaPT, " +
                                        "KHACHHANG.HoTen, " +
                                        "GAME.TenGame, " +
                                        "PHIEUTHUE.NgayThue, " +
                                        "PHIEUTHUE.NgayTraDuKien, " +
                                        "PHIEUTHUE.NgayTraThucTe, " +
                                        "PHIEUTHUE.TienCoc, " +
                                        "PHIEUTHUE.TienPhat " +
                                        "FROM PHIEUTHUE " +
                                        "LEFT JOIN KHACHHANG " +
                                        "ON PHIEUTHUE.MaKH = KHACHHANG.MaKH " +
                                        "LEFT JOIN CTPHIEUTHUE " +
                                        "ON PHIEUTHUE.MaPT = CTPHIEUTHUE.MaPT " +
                                        "LEFT JOIN SANPHAM " +
                                        "ON CTPHIEUTHUE.MaSP = SANPHAM.MaSP " +
                                        "LEFT JOIN GAME " +
                                        "ON SANPHAM.MaGame = GAME.MaGame";

                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(sql);

                        DecimalFormat df = new DecimalFormat("#,###");

                        while (rs.next()) {
                                String tienCoc = df.format(rs.getDouble("TienCoc")) + " VNĐ";
                                String tienPhat = df.format(rs.getDouble("TienPhat")) + " VNĐ";

                                model.addRow(new Object[] {
                                                rs.getInt("MaPT"),
                                                rs.getString("HoTen"),
                                                rs.getString("TenGame"),
                                                rs.getString("NgayThue"),
                                                rs.getString("NgayTraDuKien"),
                                                rs.getString("NgayTraThucTe"),
                                                tienCoc,
                                                tienPhat
                                });
                        }

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, e.toString());
                }
        }

        public void addRent() {
                try {
                        JTextField txtMaPT = new JTextField();
                        JTextField txtMaKH = new JTextField();
                        JTextField txtNgayThue = new JTextField();
                        JTextField txtNgayTraDK = new JTextField();
                        JTextField txtNgayTraTT = new JTextField();
                        JTextField txtTienCoc = new JTextField();
                        JTextField txtTienPhat = new JTextField();
                        JTextField txtMaSP = new JTextField();
                        JTextField txtMaUser = new JTextField();

                        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));

                        panel.add(new JLabel("Mã Phiếu Thuê:"));
                        panel.add(txtMaPT);

                        panel.add(new JLabel("Mã Khách Hàng:"));
                        panel.add(txtMaKH);

                        panel.add(new JLabel("Ngày Thuê:"));
                        panel.add(txtNgayThue);

                        panel.add(new JLabel("Ngày Trả Dự Kiến:"));
                        panel.add(txtNgayTraDK);

                        panel.add(new JLabel("Ngày Trả Thực Tế:"));
                        panel.add(txtNgayTraTT);

                        panel.add(new JLabel("Tiền Cọc:"));
                        panel.add(txtTienCoc);

                        panel.add(new JLabel("Tiền Phạt:"));
                        panel.add(txtTienPhat);

                        panel.add(new JLabel("Mã Sản Phẩm:"));
                        panel.add(txtMaSP);

                        panel.add(new JLabel("Mã User:"));
                        panel.add(txtMaUser);

                        int result = JOptionPane.showConfirmDialog(this, panel,"THÊM PHIẾU THUÊ", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                String checkSL = "SELECT SoLuongCon FROM SANPHAM WHERE MaSP=?";

                                PreparedStatement psCheck = con.prepareStatement(checkSL);

                                psCheck.setInt(1, Integer.parseInt(txtMaSP.getText()));

                                ResultSet rs = psCheck.executeQuery();

                                if (rs.next()) {
                                        int slCon = rs.getInt("SoLuongCon");

                                        if (slCon <= 0) {
                                                JOptionPane.showMessageDialog(this,"Game đã hết hàng!");
                                                return;
                                        }
                                }

                                String sql = "INSERT INTO PHIEUTHUE " +
                                                "(MaPT, MaKH, NgayThue, NgayTraDuKien, " +
                                                "NgayTraThucTe, TienCoc, TienPhat, MaUser) " +
                                                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                                PreparedStatement ps = con.prepareStatement(sql);

                                ps.setInt(1, Integer.parseInt(txtMaPT.getText()));
                                ps.setInt(2, Integer.parseInt(txtMaKH.getText()));
                                ps.setString(3, txtNgayThue.getText());
                                ps.setString(4, txtNgayTraDK.getText());

                                if (txtNgayTraTT.getText().isEmpty()) {
                                        ps.setNull(5, java.sql.Types.TIMESTAMP);
                                } else {
                                        ps.setString(5,
                                                        txtNgayTraTT.getText());
                                }

                                ps.setDouble(6, Double.parseDouble(txtTienCoc.getText()));
                                ps.setDouble(7, Double.parseDouble(txtTienPhat.getText()));
                                ps.setInt(8, Integer.parseInt(txtMaUser.getText()));
                                ps.executeUpdate();

                                String sqlCT = "INSERT INTO CTPHIEUTHUE (MaPT, MaSP) VALUES (?, ?)";

                                PreparedStatement psCT = con.prepareStatement(sqlCT);

                                psCT.setInt(1, Integer.parseInt(txtMaPT.getText()));
                                psCT.setInt(2, Integer.parseInt(txtMaSP.getText()));
                                psCT.executeUpdate();

                                String updateSL = "UPDATE SANPHAM " +
                                                "SET SoLuongCon = SoLuongCon - 1 " +
                                                "WHERE MaSP=?";

                                PreparedStatement psUpdate = con.prepareStatement(updateSL);

                                psUpdate.setInt(1, Integer.parseInt(txtMaSP.getText()));
                                psUpdate.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Thêm phiếu thuê thành công!");

                                loadRentData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void deleteRent() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this, "Chọn phiếu thuê cần xóa");
                                return;
                        }

                        int maPT = (int) model.getValueAt(row, 0);

                        // ===== LẤY MASP =====
                        String sqlGet = "SELECT MaSP FROM CTPHIEUTHUE WHERE MaPT=?";

                        PreparedStatement psGet = con.prepareStatement(sqlGet);

                        psGet.setInt(1, maPT);

                        ResultSet rs = psGet.executeQuery();

                        int maSP = 0;

                        if (rs.next()) {
                                maSP = rs.getInt("MaSP");
                        }

                        // ===== CỘNG LẠI SỐ LƯỢNG =====
                        String updateSL = "UPDATE SANPHAM " +
                                        "SET SoLuongCon = SoLuongCon + 1 " +
                                        "WHERE MaSP=?";

                        PreparedStatement psUpdate = con.prepareStatement(updateSL);

                        psUpdate.setInt(1, maSP);
                        psUpdate.executeUpdate();

                        // ===== XÓA CHI TIẾT =====
                        String sqlCT = "DELETE FROM CTPHIEUTHUE WHERE MaPT=?";

                        PreparedStatement psCT = con.prepareStatement(sqlCT);

                        psCT.setInt(1, maPT);
                        psCT.executeUpdate();

                        // ===== XÓA PHIẾU THUÊ =====
                        String sql = "DELETE FROM PHIEUTHUE WHERE MaPT=?";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setInt(1, maPT);
                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Xóa phiếu thuê thành công!");

                        loadRentData();
                        updateDashboardCards();

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void editRent() {
                try {
                        int row = table.getSelectedRow();

                        if (row == -1) {
                                JOptionPane.showMessageDialog(this,"Chọn phiếu thuê cần sửa");
                                return;
                        }

                        int maPT = (int) model.getValueAt(row, 0);

                        // ===== LẤY DỮ LIỆU CŨ =====
                        String sqlGet = "SELECT PHIEUTHUE.MaKH, " +
                                        "NgayThue, " +
                                        "NgayTraDuKien, " +
                                        "NgayTraThucTe, " +
                                        "TienCoc, " +
                                        "TienPhat, " +
                                        "CTPHIEUTHUE.MaSP, " +
                                        "MaUser " +
                                        "FROM PHIEUTHUE " +
                                        "JOIN CTPHIEUTHUE " +
                                        "ON PHIEUTHUE.MaPT = CTPHIEUTHUE.MaPT " +
                                        "WHERE PHIEUTHUE.MaPT=?";

                        PreparedStatement psGet = con.prepareStatement(sqlGet);

                        psGet.setInt(1, maPT);

                        ResultSet rs = psGet.executeQuery();

                        if (!rs.next()) {
                                return;
                        }

                        JTextField txtMaKH = new JTextField(String.valueOf(rs.getInt("MaKH")));
                        JTextField txtNgayThue = new JTextField(rs.getString("NgayThue"));
                        JTextField txtNgayTraDK = new JTextField(rs.getString("NgayTraDuKien"));
                        JTextField txtNgayTraTT = new JTextField(rs.getString("NgayTraThucTe"));
                        JTextField txtTienCoc = new JTextField(String.valueOf(rs.getDouble("TienCoc")));
                        JTextField txtTienPhat = new JTextField(String.valueOf(rs.getDouble("TienPhat")));
                        JTextField txtMaSP = new JTextField(String.valueOf(rs.getInt("MaSP")));
                        JTextField txtMaUser = new JTextField(String.valueOf(rs.getInt("MaUser")));

                        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

                        panel.add(new JLabel("Mã Khách Hàng:"));
                        panel.add(txtMaKH);

                        panel.add(new JLabel("Ngày Thuê:"));
                        panel.add(txtNgayThue);

                        panel.add(new JLabel("Ngày Trả Dự Kiến:"));
                        panel.add(txtNgayTraDK);

                        panel.add(new JLabel("Ngày Trả Thực Tế:"));
                        panel.add(txtNgayTraTT);

                        panel.add(new JLabel("Tiền Cọc:"));
                        panel.add(txtTienCoc);

                        panel.add(new JLabel("Tiền Phạt:"));
                        panel.add(txtTienPhat);

                        panel.add(new JLabel("Mã Sản Phẩm:"));
                        panel.add(txtMaSP);

                        panel.add(new JLabel("Mã User:"));
                        panel.add(txtMaUser);

                        int result = JOptionPane.showConfirmDialog(this, panel,"SỬA PHIẾU THUÊ", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                        if (result == JOptionPane.OK_OPTION) {
                                // ===== UPDATE PHIEUTHUE =====
                                String sqlPT = "UPDATE PHIEUTHUE " +
                                                "SET MaKH=?, " +
                                                "NgayThue=?, " +
                                                "NgayTraDuKien=?, " +
                                                "NgayTraThucTe=?, " +
                                                "TienCoc=?, " +
                                                "TienPhat=?, " +
                                                "MaUser=? " +
                                                "WHERE MaPT=?";

                                PreparedStatement psPT = con.prepareStatement(sqlPT);

                                psPT.setInt(1, Integer.parseInt(txtMaKH.getText()));
                                psPT.setString(2, txtNgayThue.getText());
                                psPT.setString(3, txtNgayTraDK.getText());
                                psPT.setString(4, txtNgayTraTT.getText());
                                psPT.setDouble(5, Double.parseDouble(txtTienCoc.getText()));
                                psPT.setDouble(6, Double.parseDouble(txtTienPhat.getText()));
                                psPT.setInt(7, Integer.parseInt(txtMaUser.getText()));
                                psPT.setInt(8, maPT);
                                psPT.executeUpdate();

                                // ===== UPDATE CTPHIEUTHUE =====
                                String sqlCT = "UPDATE CTPHIEUTHUE " +
                                                "SET MaSP=? " +
                                                "WHERE MaPT=?";

                                PreparedStatement psCT = con.prepareStatement(sqlCT);

                                psCT.setInt(1, Integer.parseInt(txtMaSP.getText()));
                                psCT.setInt(2, maPT);
                                psCT.executeUpdate();

                                JOptionPane.showMessageDialog(this,"Sửa phiếu thuê thành công!");

                                loadRentData();
                                updateDashboardCards();
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== THỐNG KÊ ==================
        public void loadStatistic() {
                model.setRowCount(0);

                String[] columns = {
                                "Thông Tin",
                                "Giá Trị"
                };

                model.setColumnIdentifiers(columns);

                try {
                        Statement st = con.createStatement();

                        // ===== TỔNG GAME =====
                        ResultSet rsGame = st.executeQuery("SELECT COUNT(*) AS TongGame FROM GAME");

                        rsGame.next();

                        int tongGame = rsGame.getInt("TongGame");

                        model.addRow(new Object[] { "Tổng số game", tongGame });

                        // ===== TỔNG KHÁCH HÀNG =====
                        ResultSet rsKH = st.executeQuery("SELECT COUNT(*) AS TongKH FROM KHACHHANG");

                        rsKH.next();

                        int tongKH = rsKH.getInt("TongKH");

                        model.addRow(new Object[] { "Tổng khách hàng", tongKH });

                        // ===== TỔNG HÓA ĐƠN =====
                        ResultSet rsHD = st.executeQuery("SELECT COUNT(*) AS TongHD FROM HOADON");

                        rsHD.next();

                        int tongHD = rsHD.getInt("TongHD");

                        model.addRow(new Object[] { "Tổng hóa đơn", tongHD });

                        // ===== DOANH THU =====
                        ResultSet rsDT = st.executeQuery("SELECT SUM(TongTien) AS DT FROM HOADON");

                        rsDT.next();

                        double doanhThu = rsDT.getDouble("DT");

                        DecimalFormat df = new DecimalFormat("#,###");

                        model.addRow(new Object[] { "Doanh thu", df.format(doanhThu) + " VNĐ" });

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void updateDashboardCards() {
                try {
                        Statement st = con.createStatement();

                        // ===== TỔNG GAME =====
                        ResultSet rsGame = st.executeQuery("SELECT COUNT(DISTINCT MaGame) AS TongGame FROM SANPHAM");
                        rsGame.next();
                        int tongGame = rsGame.getInt("TongGame");

                        // ===== KHÁCH HÀNG =====
                        ResultSet rsKH = st.executeQuery("SELECT COUNT(*) AS TongKH FROM KHACHHANG");
                        rsKH.next();
                        int tongKH = rsKH.getInt("TongKH");

                        // ===== PHIẾU THUÊ =====
                        ResultSet rsPT = st.executeQuery("SELECT COUNT(*) AS TongPT FROM PHIEUTHUE");
                        rsPT.next();
                        int tongPT = rsPT.getInt("TongPT");

                        // ===== DOANH THU =====
                        ResultSet rsDT = st.executeQuery("SELECT SUM(TongTien) AS DT FROM HOADON");
                        rsDT.next();
                        double doanhThu = rsDT.getDouble("DT");
                        // ===== UPDATE CARD =====
                        topCards.removeAll();

                        topCards.add(createCard("Tổng Game", String.valueOf(tongGame), new Color(98, 102, 244)));
                        topCards.add(createCard("Doanh Thu", new DecimalFormat("#,###").format(doanhThu) + " VNĐ",
                                        new Color(0, 184, 148)));
                        topCards.add(createCard("Đang Thuê", String.valueOf(tongPT), new Color(253, 203, 110)));
                        topCards.add(createCard("Khách Hàng", String.valueOf(tongKH), new Color(225, 112, 85)));
                        topCards.revalidate();
                        topCards.repaint();

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        // ================== CARD ==================

        private JPanel createCard(String title, String value, Color color) {
                JPanel panel = new JPanel();

                panel.setBackground(color);
                panel.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 40), 1));
                panel.setLayout(new GridLayout(2, 1));

                JLabel lbTitle = new JLabel(title);

                lbTitle.setForeground(Color.WHITE);
                lbTitle.setHorizontalAlignment(SwingConstants.CENTER);

                JLabel lbValue = new JLabel(value);

                lbValue.setForeground(Color.WHITE);
                lbValue.setHorizontalAlignment(SwingConstants.CENTER);
                lbValue.setFont(new Font("Arial", Font.BOLD, 28));

                panel.add(lbTitle);
                panel.add(lbValue);

                return panel;
        }

        private void styleButton(JButton button) {
                button.setBackground(new Color(45, 52, 70));
                button.setForeground(Color.WHITE);
                button.setFocusPainted(false);
                button.setFont(new Font("Arial", Font.BOLD, 15));
                button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }
}
