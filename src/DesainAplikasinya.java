
import javax.swing.*;
import java.awt.Toolkit;
import java.io.*;
import java.awt.*;
import java.awt.event.*;

public class DesainAplikasinya extends javax.swing.JFrame {

    DefaultListModel<String> listModel = new DefaultListModel<>();

    public DesainAplikasinya() {
        initComponents();
        loadDataFromFile();
        // 🔢 Batasi tfPhone agar hanya bisa angka
        tfPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != '\b') {
                    evt.consume(); // blok input non-angka
                    Toolkit.getDefaultToolkit().beep(); // bunyi peringatan kecil
                }
            }
        });
        // === 🌄 Tambahkan Background Aman (Untuk NetBeans Free Design) ===
        try {
            // === Muat gambar latar ===
            ImageIcon bgIcon = new ImageIcon(getClass().getResource("/images/pbo2.png"));
            Image bgImage = bgIcon.getImage();

            // === JLabel background dinamis ===
            JLabel backgroundLabel = new JLabel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    // Gambar ulang background agar menyesuaikan ukuran frame
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            };
            // Jadikan backgroundLabel sebagai content pane
            setContentPane(backgroundLabel);
            backgroundLabel.setLayout(new BorderLayout());

            // Tambahkan panel dan label kamu di atas background
            backgroundLabel.add(jPanel1, BorderLayout.WEST);
            backgroundLabel.add(jPanel2, BorderLayout.SOUTH);
            backgroundLabel.add(jLabel1, BorderLayout.NORTH);

            System.out.println("✅ Background berhasil ditampilkan dan auto-resize aktif");
        } catch (Exception e) {
            System.out.println("⚠️ Gagal memuat background: " + e.getMessage());
        }

        // === 🌫️ Buat panel transparan supaya background terlihat ===
        jPanel1.setOpaque(false);
        jPanel2.setOpaque(false);
        jPanel1.setBackground(new java.awt.Color(255, 255, 255, 180));
        jPanel2.setBackground(new java.awt.Color(255, 255, 255, 180));

        // === 🪟 Set jendela utama ===
        setTitle("📘 Aplikasi Buku Alamat (UTS PBO 2)");
        setSize(1366, 768);
        setLocationRelativeTo(null);

        // === 🧭 Menu Bar ===
        JMenuBar menuBar = new JMenuBar();
        JMenu menuHelp = new JMenu("📘 Bantuan");
        JMenuItem aboutItem = new JMenuItem("ℹ️ Tentang Aplikasi");

        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "📘 Aplikasi Buku Alamat\n\n"
                    + "Dibuat oleh: Achmad Vernanda Zachary Fadillah\n"
                    + "NPM: 2310010473\n"
                    + "Mata Kuliah: Pemrograman Berorientasi Objek 2\n\n"
                    + "Versi: 1.0",
                    "Tentang Aplikasi",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // Menambahkan item ke dalam menu Bantuan
        menuHelp.add(aboutItem);

        // Menambahkan menu ke MenuBar
        menuBar.add(menuHelp);

        // Menetapkan MenuBar ke JFrame utama
        setJMenuBar(menuBar);

        setTitle("📘 Aplikasi Buku Alamat (UTS PBO 2)");

        // 🔧 TIMPA MODEL DEFAULT DARI NETBEANS
        listmodel.setModel(listModel);
        // ======== 🧾 Label Header untuk kolom di atas JList ========
        javax.swing.JLabel listHeader = new javax.swing.JLabel("Nama | Telepon | Alamat | Email");
        listHeader.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        listHeader.setForeground(new java.awt.Color(0, 70, 130)); // biru elegan
        listHeader.setOpaque(true);
        listHeader.setBackground(new java.awt.Color(190, 220, 250)); // biru lembut
        listHeader.setHorizontalAlignment(SwingConstants.CENTER);
        listHeader.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(120, 160, 200), 2),
                javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        listHeader.setPreferredSize(new java.awt.Dimension(280, 30));

        // Tambahkan ke panel daftar kontak (jPanel1)
        jPanel1.add(listHeader);
        listHeader.setBounds(60, 70, 300, 30); // ukuran disesuaikan agar pas di atas JList

        // ======== ✨ Rapiin tampilan daftar (JList) agar sejajar seperti tabel ========
        listmodel.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 13)); // font monospace
        listmodel.setFixedCellHeight(22);
        listmodel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        listmodel.setSelectionBackground(new java.awt.Color(173, 216, 230));
        listmodel.setSelectionForeground(Color.BLACK);

        // ======== 💾 Format data agar kolom sejajar otomatis ========
        /* Saat menambah data (btnAddActionPerformed), ubah baris tambah menjadi ini:
       String contact = String.format("%-15s | %-12s | %-20s | %-20s", name, phone, address, email);
       listModel.addElement(contact);
         */
        // ======== Event klik pada JList (versi fix untuk format " | ") ========
        listmodel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int index = listmodel.getSelectedIndex();

                if (index != -1) {
                    String data = listModel.getElementAt(index);
                    String[] parts = data.split("\\|");

                    tfName.setText(parts.length > 0 ? parts[0].trim() : "");
                    tfPhone.setText(parts.length > 1 ? parts[1].trim() : "");
                    tfAddress.setText(parts.length > 2 ? parts[2].trim() : "");
                    tfEmail.setText(parts.length > 3 ? parts[3].trim() : "");
                }
            }
        });
        // ======== Warna & Font ========
        java.awt.Color backgroundMain = new java.awt.Color(240, 248, 255); // biru muda
        java.awt.Color panelColor = new java.awt.Color(230, 240, 250);     // panel biru pastel
        java.awt.Color buttonColor = new java.awt.Color(70, 130, 180);     // biru tua elegan
        java.awt.Color buttonHover = new java.awt.Color(100, 149, 237);    // biru terang saat hover
        java.awt.Color textColor = new java.awt.Color(30, 30, 30);

        java.awt.Font titleFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20);
        java.awt.Font labelFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14);

        // ======== JFrame ========
        getContentPane().setBackground(backgroundMain);
        jLabel1.setFont(titleFont);
        jLabel1.setForeground(new java.awt.Color(0, 102, 204)); // judul warna biru

        // ======== Panel Daftar ========
        jPanel1.setBackground(panelColor);
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(180, 200, 230), 2),
                "📋 Daftar Kontak",
                javax.swing.border.TitledBorder.LEADING,
                javax.swing.border.TitledBorder.TOP,
                labelFont,
                new java.awt.Color(50, 80, 150)
        ));

        // ======== Panel Detail ========
        jPanel2.setBackground(panelColor);
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(180, 200, 230), 2),
                "📝 Detail Kontak",
                javax.swing.border.TitledBorder.LEADING,
                javax.swing.border.TitledBorder.TOP,
                labelFont,
                new java.awt.Color(50, 80, 150)
        ));

        // ======== Label ========
        jLabel3.setFont(labelFont);
        jLabel4.setFont(labelFont);
        jLabel5.setFont(labelFont);
        jLabel6.setFont(labelFont);
        jLabel7.setFont(labelFont);
        jLabel2.setFont(labelFont);
        jLabel3.setForeground(textColor);
        jLabel4.setForeground(textColor);
        jLabel5.setForeground(textColor);
        jLabel6.setForeground(textColor);
        jLabel7.setForeground(textColor);
        jLabel2.setForeground(textColor);

        // ======== TextField ========
        tfName.setBackground(java.awt.Color.WHITE);
        tfPhone.setBackground(java.awt.Color.WHITE);
        tfAddress.setBackground(java.awt.Color.WHITE);
        tfEmail.setBackground(java.awt.Color.WHITE);

        tfName.setFont(labelFont);
        tfPhone.setFont(labelFont);
        tfAddress.setFont(labelFont);
        tfEmail.setFont(labelFont);

        // ======== Tombol ========
        javax.swing.JButton[] buttons = {btnAdd, btnEdit, btnDelete};
        for (javax.swing.JButton b : buttons) {
            b.setBackground(buttonColor);
            b.setForeground(java.awt.Color.WHITE);
            b.setFocusPainted(false);
            b.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
            b.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));

            // efek hover
            b.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    b.setBackground(buttonHover);
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    b.setBackground(buttonColor);
                }
            });
        }
        // ======== JList ========
        listmodel.setBackground(java.awt.Color.WHITE);
        listmodel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        listmodel.setSelectionBackground(new java.awt.Color(173, 216, 230));
        listmodel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listmodel = new javax.swing.JList<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tfName = new javax.swing.JTextField();
        tfPhone = new javax.swing.JTextField();
        tfAddress = new javax.swing.JTextField();
        tfEmail = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnPrint = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("DATA KONTAK");

        listmodel.setModel(listModel
        );
        jScrollPane1.setViewportView(listmodel);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(133, 133, 133)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jLabel3.setText("Masukkan Data Yang Ingin Disimpan");

        jLabel4.setText("Nama");

        jLabel5.setText("Telepon");

        jLabel6.setText("Alamat");

        jLabel7.setText("Email");

        btnAdd.setText("Tambah");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnEdit.setText("Edit");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnDelete.setText("Hapus");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnPrint.setText("Cetak");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(49, 49, 49)
                                .addComponent(tfAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addGap(42, 42, 42)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tfName, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(60, 60, 60)
                                .addComponent(tfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(btnClear))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAdd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEdit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSimpan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPrint)))
                .addContainerGap(56, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel3)
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(tfName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(tfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(tfAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(tfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEdit)
                            .addComponent(btnAdd)
                            .addComponent(btnDelete)
                            .addComponent(btnSimpan)
                            .addComponent(btnPrint)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClear)
                        .addGap(70, 70, 70))))
        );

        jLabel1.setText("BUKU ALAMAT");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(131, 131, 131)
                        .addComponent(jLabel1)))
                .addContainerGap(954, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(455, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // Ambil index item yang dipilih
        int selectedIndex = listmodel.getSelectedIndex();

        // Cek apakah ada item yang dipilih
        if (selectedIndex == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Pilih kontak yang ingin dihapus terlebih dahulu!",
                    "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Konfirmasi penghapusan
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus kontak ini?",
                "Konfirmasi Hapus",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            // Hapus item dari list
            listModel.remove(selectedIndex);

            // Bersihkan text field
            tfName.setText("");
            tfPhone.setText("");
            tfAddress.setText("");
            tfEmail.setText("");

            javax.swing.JOptionPane.showMessageDialog(this, "Kontak berhasil dihapus!");
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name = tfName.getText().trim();
        String phone = tfPhone.getText().trim();
        String address = tfAddress.getText().trim();
        String email = tfEmail.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nama dan Telepon wajib diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Gabungkan data menjadi satu string dengan pemisah " | "
        String contact = name + " | " + phone + " | " + address + " | " + email;
        listModel.addElement(contact);

        // Kosongkan field
        tfName.setText("");
        tfPhone.setText("");
        tfAddress.setText("");
        tfEmail.setText("");
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int selectedIndex = listmodel.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih kontak yang ingin diubah terlebih dahulu!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String name = tfName.getText().trim();
        String phone = tfPhone.getText().trim();
        String address = tfAddress.getText().trim();
        String email = tfEmail.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nama dan Telepon wajib diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String oldData = listModel.getElementAt(selectedIndex);
        String newData = name + " | " + phone + " | " + address + " | " + email;

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin mengubah:\n\n"
                + "Dari : " + oldData + "\nMenjadi : " + newData,
                "Konfirmasi Edit",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            listModel.set(selectedIndex, newData);
            JOptionPane.showMessageDialog(this,
                    "Kontak berhasil diperbarui!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);

            // Kosongkan field
            tfName.setText("");
            tfPhone.setText("");
            tfAddress.setText("");
            tfEmail.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Perubahan dibatalkan.",
                    "Dibatalkan",
                    JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnEditActionPerformed
    }
    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Pilih lokasi untuk menyimpan data kontak");

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            try (PrintWriter writer = new PrintWriter(new FileWriter(fileToSave))) {
                for (int i = 0; i < listModel.getSize(); i++) {
                    writer.println(listModel.getElementAt(i));
                }

                JOptionPane.showMessageDialog(this,
                        "Data kontak berhasil disimpan ke file:\n" + fileToSave.getAbsolutePath(),
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Terjadi kesalahan saat menyimpan data: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Penyimpanan dibatalkan.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnSimpanActionPerformed
    }
    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
        if (listModel.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Tidak ada data untuk dicetak.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        // 🔹 Pilih lokasi untuk menyimpan hasil cetak
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Pilih lokasi untuk mencetak daftar kontak");

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            // Tambahkan ekstensi .txt otomatis kalau belum ada
            if (!fileToSave.getName().endsWith(".txt")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".txt");
            }

            try (PrintWriter writer = new PrintWriter(new FileWriter(fileToSave))) {
                writer.println("=== DAFTAR KONTAK ===");
                writer.println("----------------------");
                for (int i = 0; i < listModel.getSize(); i++) {
                    writer.println((i + 1) + ". " + listModel.getElementAt(i));
                }

                JOptionPane.showMessageDialog(this,
                        "Data berhasil dicetak ke file:\n" + fileToSave.getAbsolutePath(),
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Gagal mencetak data: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Pencetakan dibatalkan.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnPrintActionPerformed
    }
    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        tfName.setText("");
        tfPhone.setText("");
        tfAddress.setText("");
        tfEmail.setText("");
    }//GEN-LAST:event_btnClearActionPerformed

    private void loadDataFromFile() {
        File file = new File("data_kontak.txt");
        if (!file.exists()) {
            return; // kalau file belum ada, skip
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                listModel.addElement(line);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listmodelMouseClicked(java.awt.event.MouseEvent evt) {
        int index = listmodel.getSelectedIndex();

        if (index != -1) {
            // Ambil data dari list model
            String data = listModel.getElementAt(index);

            // Pisahkan data berdasarkan tanda '|'
            String[] parts = data.split("\\|");

            // Pastikan tiap bagian masuk ke field yang benar
            tfName.setText(parts.length > 0 ? parts[0].trim() : "");
            tfPhone.setText(parts.length > 1 ? parts[1].trim() : "");
            tfAddress.setText(parts.length > 2 ? parts[2].trim() : "");
            tfEmail.setText(parts.length > 3 ? parts[3].trim() : "");
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DesainAplikasinya().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnPrint;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<String> listmodel;
    private javax.swing.JTextField tfAddress;
    private javax.swing.JTextField tfEmail;
    private javax.swing.JTextField tfName;
    private javax.swing.JTextField tfPhone;
    // End of variables declaration//GEN-END:variables
}
