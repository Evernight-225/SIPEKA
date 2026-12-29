/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package sipeka;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 *
 * 
 */
public class InputEditData extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InputEditData.class.getName());
    private final String userOn; // declare user yg aktif
    private String tgl, Nama, ID, Posisi, Shift, Tipe, MasaBerlaku, createID, nourutINT;
    private int pos, shf, type, nourut;
    private boolean cetakReset = true, clear = false, IsSubmitted = false;
    private int editIndex = -1; // -1 = mode tambah, >= 0 = mode edit
    private String idAsli = null;
    private String[] dataLamaEdit = null;
    private final ButtonGroup radBtn = new ButtonGroup();

    // tanggalan
    private static final DateTimeFormatter tglfrmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final SimpleDateFormat tglSDF = new SimpleDateFormat("dd/MM/yyyy");

    public InputEditData(String tanggalan, String namauser) {
        initComponents();
        synchronized (DataKaryawan.Karyawan) {
            nourut = DataKaryawan.Karyawan.size();
        }

        tgl = tanggalan;
        userOn = namauser;
        IDUserLabel.setText(userOn);

        radBtn.add(IEkar1Opt);
        radBtn.add(IEkar2Opt);
        IEnomorIDoutput.setEditable(false);
    }

    private void stateKaryawan() {
        if (IEkar1Opt.isSelected()) {
            Tipe = "Kontrak";
            type = 1;
        } 
        else if (IEkar2Opt.isSelected()) {
            Tipe = "Tetap";
            type = 2;
        }
    }

    public void muatDataUntukEdit(int indexData) {
        String[] dataKar; //mendapatkan data karyawan
        synchronized (DataKaryawan.Karyawan) {
            if (indexData < 0 || indexData >= DataKaryawan.Karyawan.size()) return;
            dataKar = java.util.Arrays.copyOf(DataKaryawan.Karyawan.get(indexData), 6);
        }

        editIndex = indexData;
        dataLamaEdit = dataKar;
        idAsli = (dataKar[1] == null) ? "" : dataKar[1].replace("\uFEFF", "").replaceAll("\\s+", ""); //menambahkan agar tidak ada spasi di depan "  26XXXXXX"
        createID = this.idAsli;
        IsSubmitted = false;
        cetakReset = true;

        IEnamaInput.setText(dataKar[0] != null ? dataKar[0].trim() : "");
        IEnomorIDoutput.setText(this.idAsli);

        if (dataKar[2] != null && !dataKar[2].isBlank()) {
            IEjabatanInput.setSelectedItem(dataKar[2].trim());
        }
        if (dataKar[3] != null && !dataKar[3].isBlank()) {
            IEshiftInput.setSelectedItem(dataKar[3].trim());
        }

        String tipeLama = dataKar[4] != null ? dataKar[4].trim() : "";
        if ("Tetap".equalsIgnoreCase(tipeLama)) {
            IEkar2Opt.setSelected(true);
            type = 2;
            Tipe = "Tetap";
        } 
        else if ("Kontrak".equalsIgnoreCase(tipeLama)) {
            IEkar1Opt.setSelected(true);
            type = 1;
            Tipe = "Kontrak";
        }

        if (dataKar[5] != null && !dataKar[5].isBlank() && !"N/A".equalsIgnoreCase(dataKar[5].trim())) {
            try {
                IEkalenderInput.setDate(tglSDF.parse(dataKar[5].trim()));
            } 
            catch (Exception ignored) {}
            } 
        else {
            IEkalenderInput.setDate(null);
        }

        IEnomorIDoutput.setEditable(false);
        IEprintIDbtn.setEnabled(false);
        
        String rawTgl = (dataKar[5] == null) ? "" : dataKar[5].replace("\"", "").trim();
        if (rawTgl.isEmpty() || "N/A".equalsIgnoreCase(rawTgl) || "-".equals(rawTgl)) {
            IEkalenderInput.setDate(null);
        } 
        else {
            java.util.Date parsedDate = null;
            String[] polaTanggal = {"dd/MM/yyyy", "d/M/yyyy", "yyyy-MM-dd", "dd-MM-yyyy"};
            for (String pola : polaTanggal) {
                try {
                SimpleDateFormat sdf = new SimpleDateFormat(pola);
                sdf.setLenient(false);
                parsedDate = sdf.parse(rawTgl);
                break;
            } 
            catch (Exception ignored) {}
            }
         if (parsedDate != null) {
            IEkalenderInput.setDate(parsedDate);
            MasaBerlaku = tglSDF.format(parsedDate);
            } 
         else {
            System.out.println("Gagal parse tanggal edit: [" + rawTgl + "]");
            IEkalenderInput.setDate(null);
            }
        }
    }

    public void resetModeTambah() {
        editIndex = -1;
        idAsli = null;
        dataLamaEdit = null;
        createID = null;
        ID = null;
        Nama = null;
        Posisi = null;
        Shift = null;
        Tipe = null;
        MasaBerlaku = null;

        type = 0;
        pos = 0;
        shf = 0;
        IsSubmitted = false;
        cetakReset = true;
        clear = false;

        synchronized (DataKaryawan.Karyawan) {
            nourut = DataKaryawan.Karyawan.size();
        }

        IEnamaInput.setText("");
        IEnomorIDoutput.setText("");
        IEnomorIDoutput.setEditable(false);

        if (IEjabatanInput.getItemCount() > 0) IEjabatanInput.setSelectedIndex(0);
        if (IEshiftInput.getItemCount() > 0) IEshiftInput.setSelectedIndex(0);

        IEkalenderInput.setDate(null);
        radBtn.clearSelection();

        IEprintIDbtn.setEnabled(true);
        IEsaveBtn.setEnabled(true);
    }
    
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        IDUserLabel = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        IEbackBtn = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        IEjabatanInput = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        IEshiftInput = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        IEkar1Opt = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        IEnamaInput = new javax.swing.JTextField();
        IEkar2Opt = new javax.swing.JRadioButton();
        jLabel11 = new javax.swing.JLabel();
        IEkalenderInput = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        IEnomorIDoutput = new javax.swing.JTextPane();
        IEprintIDbtn = new javax.swing.JButton();
        IEsaveBtn = new javax.swing.JButton();
        IEclearBtn = new javax.swing.JButton();
        IEsaveToCSVBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(100, 202, 255));

        IDUserLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        IDUserLabel.setText("user");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("SELAMAT DATANG");

        jLabel3.setText("v1.0.01");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(IDUserLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(IDUserLabel)
                    .addComponent(jLabel3))
                .addGap(15, 15, 15))
        );

        jPanel1.setBackground(new java.awt.Color(0, 102, 255));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SIPEKA");

        jLabel1.setFont(new java.awt.Font("Nirmala UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SISTEM PENGURUS KARYAWAN");

        jLabel4.setFont(new java.awt.Font("Arial Narrow", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("INPUT & EDIT DATA KARYAWAN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(jLabel4)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(200, 200, 200));

        IEbackBtn.setText("Kembali");
        IEbackBtn.addActionListener(this::IEbackBtnActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("POSISI");

        IEjabatanInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Operator Lapangan", "Teknisi", "Admin", "Supervisor", "Marketing", "Quality Control", "Maintenance", "IT Support", "Driver", "Security", "Helper Gudang", "Daily Worker" }));
        IEjabatanInput.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.lightGray, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.white));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("SHIFT");

        IEshiftInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Shift 1", "Shift 2", "Shift 3" }));
        IEshiftInput.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.white));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("TIPE");

        IEkar1Opt.setText("Karyawan Kontrak");
        IEkar1Opt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        IEkar1Opt.addActionListener(this::IEkar1OptActionPerformed);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("NAMA");

        IEnamaInput.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.white));
        IEnamaInput.addActionListener(this::IEnamaInputActionPerformed);

        IEkar2Opt.setText("Karyawan Tetap");
        IEkar2Opt.addActionListener(this::IEkar2OptActionPerformed);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("MASA BERLAKU");

        IEkalenderInput.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.white, java.awt.Color.white));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel6.setText("FORMULIR KARYAWAN");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("ID KARYAWAN");

        IEnomorIDoutput.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        IEnomorIDoutput.setRequestFocusEnabled(false);
        jScrollPane1.setViewportView(IEnomorIDoutput);

        IEprintIDbtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        IEprintIDbtn.setText("CETAK NOMOR ID");
        IEprintIDbtn.addActionListener(this::IEprintIDbtnActionPerformed);

        IEsaveBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        IEsaveBtn.setText("SUBMIT");
        IEsaveBtn.addActionListener(this::IEsaveBtnActionPerformed);

        IEclearBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        IEclearBtn.setText("BERSIHKAN");
        IEclearBtn.addActionListener(this::IEclearBtnActionPerformed);

        IEsaveToCSVBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        IEsaveToCSVBtn.setText("SIMPAN (.csv)");
        IEsaveToCSVBtn.addActionListener(this::IEsaveToCSVBtnActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap(562, Short.MAX_VALUE)
                        .addComponent(IEbackBtn))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(IEkalenderInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(IEnamaInput))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(IEjabatanInput, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(IEshiftInput, 0, 273, Short.MAX_VALUE))
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(IEkar1Opt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(IEkar2Opt)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(IEprintIDbtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(IEsaveBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(IEclearBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(IEsaveToCSVBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(IEnamaInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IEprintIDbtn))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(IEjabatanInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IEclearBtn))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(IEshiftInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IEsaveBtn))
                .addGap(12, 12, 12)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(IEkar1Opt)
                    .addComponent(IEkar2Opt))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(IEkalenderInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IEsaveToCSVBtn))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addComponent(IEbackBtn)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void IEbackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEbackBtnActionPerformed
        // TODO add your handling code here:
        DataKaryawan.cetakCSV();
        if (DataKaryawan.errGagalcsv != null) {
            JOptionPane.showMessageDialog(this, DataKaryawan.errGagalcsv, "Error CSV", JOptionPane.ERROR_MESSAGE);
            return;
        
        }
        
        HomePage HP = new HomePage(userOn);
        HP.setLocationRelativeTo(null);
        HP.setVisible(true);
        verifPage.VerifBack();
        this.dispose();
    }//GEN-LAST:event_IEbackBtnActionPerformed

    private void IEkar1OptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEkar1OptActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IEkar1OptActionPerformed

    private void IEnamaInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEnamaInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IEnamaInputActionPerformed

    private void IEkar2OptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEkar2OptActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IEkar2OptActionPerformed

    private void IEsaveBtnActionPerformed(java.awt.event.ActionEvent evt) {
        String errMsgTitle = "Error";
        int selisihhariresult = 0;

        try {
            stateKaryawan();
            Nama = IEnamaInput.getText().trim();
            Object itemPosisi = IEjabatanInput.getSelectedItem();
            Object itemShift = IEshiftInput.getSelectedItem();
            Posisi = itemPosisi != null ? itemPosisi.toString().trim() : null;
            Shift = itemShift != null ? itemShift.toString().trim() : null;

            boolean isEdit = (editIndex >= 0);

            // Fallback nilai lama untuk field yang kosong/tidak dipilih saat mode edit
            if (isEdit && dataLamaEdit != null) {
                if (Nama.isBlank() && dataLamaEdit[0] != null) {
                    Nama = dataLamaEdit[0].trim();
                }
                ID = (idAsli != null && !idAsli.isBlank()) ? idAsli : dataLamaEdit[1];

                if (Posisi == null || Posisi.isBlank() || IEjabatanInput.getSelectedIndex() <= 0) {
                    Posisi = dataLamaEdit[2];
                }
                if (Shift == null || Shift.isBlank() || IEshiftInput.getSelectedIndex() <= 0) {
                    Shift = dataLamaEdit[3];
                }
                if (!IEkar1Opt.isSelected() && !IEkar2Opt.isSelected() && dataLamaEdit[4] != null) {
                    Tipe = dataLamaEdit[4].trim();
                    type = "Tetap".equalsIgnoreCase(Tipe) ? 2 : 1;
                }
            } else {
                ID = createID;
            }

            // Cek tanggal
            java.util.Date tanggal = IEkalenderInput.getDate();
            if (type == 2) {
                MasaBerlaku = "N/A";
            } else if (tanggal == null) {
                MasaBerlaku = (isEdit && dataLamaEdit != null) ? dataLamaEdit[5] : null;
            } else {
                MasaBerlaku = tglSDF.format(tanggal);
            }
            
            boolean tanggalBerubah = (dataLamaEdit == null) || !String.valueOf(MasaBerlaku).trim().equals(String.valueOf(dataLamaEdit[5]).trim());

            if (type == 1 && MasaBerlaku != null && !"N/A".equalsIgnoreCase(MasaBerlaku)) {
                LocalDate tglskrg = LocalDate.parse(tgl.trim(), tglfrmt);
                LocalDate tglexp = LocalDate.parse(MasaBerlaku.trim(), tglfrmt);
                selisihhariresult = Math.toIntExact(ChronoUnit.DAYS.between(tglskrg, tglexp));
            }       

            else if (type == 1 && (!isEdit || tanggalBerubah) && selisihhariresult < 90) {
            JOptionPane.showMessageDialog(this, "masa berlaku: " + selisihhariresult + " hari, minimal 90 hari!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
            }

            // Hitung selisih jika tanggal terisi dan karyawan kontrak
            if (type == 1 && MasaBerlaku != null && !"N/A".equalsIgnoreCase(MasaBerlaku)) {
                LocalDate tglskrg = LocalDate.parse(tgl, tglfrmt);
                LocalDate tglexp = LocalDate.parse(MasaBerlaku, tglfrmt);
                long selisihHari = ChronoUnit.DAYS.between(tglskrg, tglexp);
                selisihhariresult = Math.toIntExact(selisihHari);
            }

            // Cek duplikat (abaikan baris yang sedang diedit saat mode edit)
            boolean duplikat = false;
            synchronized (DataKaryawan.Karyawan) {
                for (int i = 0; i < DataKaryawan.Karyawan.size(); i++) {
                    if (isEdit && i == editIndex) continue;
                    String[] r = DataKaryawan.Karyawan.get(i);
                    if (r != null && r.length >= 5 && Nama.equalsIgnoreCase(String.valueOf(r[0]).trim()) && String.valueOf(Posisi).equals(String.valueOf(r[2]).trim()) && String.valueOf(Shift).equals(String.valueOf(r[3]).trim()) && String.valueOf(Tipe).equals(String.valueOf(r[4]).trim())) {
                        duplikat = true;
                        break;
                    }
                }
            }

            if (duplikat) {
                JOptionPane.showMessageDialog(
                        this, "Data: " + Nama + ", " + Posisi + ", " + Shift + ", Karyawan " + Tipe + ", sudah ada.", "Warning", JOptionPane.WARNING_MESSAGE);
            } 
            else if (!IsSubmitted) {
                if (Nama.isBlank() || ID == null || ID.isBlank() || Posisi == null || Shift == null) {
                    JOptionPane.showMessageDialog(this, "Data Tidak Boleh Kosong!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
                } 
                else if (MasaBerlaku == null && type == 1) {
                    JOptionPane.showMessageDialog(this, "Karyawan yang terdaftar adalah Karyawan " + Tipe + ". Silahkan masukkan tanggal masa berlakunya!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
                } 
                else if (type == 1 && (!isEdit || tanggalBerubah) && selisihhariresult < 90) {
                    JOptionPane.showMessageDialog(this, "masa berlaku: " + selisihhariresult + " hari, minimal 90 hari!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
                }
                else {
                    String[] rowData = {Nama, ID, Posisi, Shift, Tipe, MasaBerlaku};
                    synchronized (DataKaryawan.Karyawan) {
                        if (isEdit) {
                            DataKaryawan.Karyawan.set(editIndex, rowData);
                        } else {
                            DataKaryawan.Karyawan.add(rowData);
                        }
                        nourut = DataKaryawan.Karyawan.size();
                    }

                    DataKaryawan.cetakCSV();
                    if (DataKaryawan.errGagalcsv != null) {
                        JOptionPane.showMessageDialog(this, DataKaryawan.errGagalcsv, "Error CSV", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    JOptionPane.showMessageDialog(
                        this,
                        isEdit
                            ? "Data ID " + ID + " sukses diperbarui."
                            : "Data: " + Nama + ", " + Posisi + ", " + Shift + ", Karyawan " + Tipe + "," + MasaBerlaku + ", " + ID + ". Sukses didaftarkan."
                    );

                    if (isEdit) {
                        resetModeTambah();
                    } else {
                        cetakReset = true;
                        IsSubmitted = true;
                    }
                }
            } 
            else {
                JOptionPane.showMessageDialog(
                    this,
                    "Data Telah Terkirim, atau Data Berubah dan Belum Cetak ID!",
                    errMsgTitle,
                    JOptionPane.WARNING_MESSAGE
                );
            }
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Internal Aplikasi", errMsgTitle, JOptionPane.WARNING_MESSAGE);
            System.out.println(MasaBerlaku);
            clear = true;
        }
    }
    
    /* ini yang ga kepake
    private void IEsaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEsaveBtnActionPerformed
        // TODO add your handling code here:
        String errMsgTitle = "Error";
        int  selisihhariresult=0;
        boolean isEdit = (editIndex >= 0);
        ID = isEdit ? idAsli : createID;
        
        try{
        stateKaryawan();
        Nama = IEnamaInput.getText();
        Posisi = String.valueOf(IEjabatanInput.getSelectedItem());
        Shift = String.valueOf(IEshiftInput.getSelectedItem());
        ID = createID;
        
        // Cek tanggal
        java.util.Date tanggal = IEkalenderInput.getDate();
        if (type == 2) {
            MasaBerlaku = "N/A";
        } 
        else if (tanggal == null) {
            MasaBerlaku = null;
        } 
        else {
            MasaBerlaku = tglSDF.format(tanggal);
        }

        // Hitung selisih jika tanggal terisi dan karyawan kontrak
        if (type == 1 && MasaBerlaku != null) {
            LocalDate tglskrg = LocalDate.parse(tgl, tglfrmt);
            LocalDate tglexp = LocalDate.parse(MasaBerlaku, tglfrmt);

            long selisihHari = ChronoUnit.DAYS.between(tglskrg, tglexp);
            selisihhariresult = Math.toIntExact(selisihHari);
        }
        
        //cek statement
        if(DataKaryawan.cekKaryawan(Nama, Posisi, Shift, Tipe) != null){
            JOptionPane.showMessageDialog(null, "Data: " + Nama + ", " + Posisi + ", " + Shift + ", Karyawan " + Tipe + ". Dengan ID: " + DataKaryawan.IDkar + "dan Masa belaku" + DataKaryawan.TglExpire + ", sudah ada.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
        else if(!IsSubmitted){
            if(Nama == null || Nama.isBlank() || ID == null || Posisi == null || Shift == null){
                JOptionPane.showMessageDialog(this, "Data Tidak Boleh Kosong!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
            }
            else if(MasaBerlaku==null && type==1){
                JOptionPane.showMessageDialog(this, "Karyawan yang terdaftar adalah Karyawan " + Tipe + ". Silahkan masukkan tanggal masa berlakunya!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
            }
            else if(type==1 && selisihhariresult<90){
                JOptionPane.showMessageDialog(this, "masa berlaku: " + selisihhariresult + " hari, minimal 90 hari!", errMsgTitle, JOptionPane.ERROR_MESSAGE);
            }
            else{
                String[] addKaryawan = {Nama, ID, Posisi, Shift, Tipe, MasaBerlaku};
                DataKaryawan.Karyawan.add(addKaryawan);
                DataKaryawan.cetakCSV();
                if (DataKaryawan.errGagalcsv != null){
                    JOptionPane.showMessageDialog(this, DataKaryawan.errGagalcsv, "Error CSV", JOptionPane.ERROR_MESSAGE);
                return;
                }
                JOptionPane.showMessageDialog(null, "Data: " + Nama + ", " + Posisi + ", " + Shift + ", Karyawan " + Tipe + "," + MasaBerlaku + ", " + ID + ". Sukses didaftarkan.");
                cetakReset=true;
                IsSubmitted=true;
            }
        }
        else JOptionPane.showMessageDialog(this, "Data Telah Terkirim!", errMsgTitle, JOptionPane.WARNING_MESSAGE);
        }
        
        catch (Exception e){
            JOptionPane.showMessageDialog(this, "Error Internal Aplikasi", errMsgTitle, JOptionPane.WARNING_MESSAGE);
            System.out.println(MasaBerlaku);
            clear=true; //mengijinkan mengurangi counter pada no urut
        }
    }//GEN-LAST:event_IEsaveBtnActionPerformed
*/
    
    private void IEprintIDbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEprintIDbtnActionPerformed
        // TODO add your handling code here:
        //mencetak untuk ID karyawan
        boolean chkCombo;

        stateKaryawan();
        Nama = IEnamaInput.getText();
        pos = IEjabatanInput.getSelectedIndex();
        shf = IEshiftInput.getSelectedIndex();

        chkCombo = !(pos <= 0 || shf <= 0);

        String posINT = Integer.toString(pos);
        String shfINT = Integer.toString(shf);
        String typeINT = Integer.toString(type);

        if (editIndex >= 0) {
            JOptionPane.showMessageDialog(this, "Mode edit: ID karyawan (" + idAsli + ") dipertahankan.", "Info", JOptionPane.INFORMATION_MESSAGE);
        } 
        else {
            if (Nama == null || Nama.isBlank() || pos <= 0 || type <= 0 || !chkCombo) {
                JOptionPane.showMessageDialog(this, "Data Tidak Boleh Kosong!", "Error", JOptionPane.ERROR_MESSAGE);
            } 
            else if (!cetakReset) {
                JOptionPane.showMessageDialog(null, "silahkan submit terlebih dahulu", "Warning", JOptionPane.WARNING_MESSAGE);
            } 
            else {
                if (cetakReset) {
                    nourut++;
                    String nouINT = Integer.toString(nourut);
                    nourutINT = (nourut < 10) ? "0" + nouINT : nouINT;
                }
                createID = "26" + posINT + shfINT + typeINT + "0" + nourutINT;
                IEnomorIDoutput.setText(createID);
                cetakReset = false;
                IsSubmitted = false;
            }
        }
    }//GEN-LAST:event_IEprintIDbtnActionPerformed

    private void IEclearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEclearBtnActionPerformed
        // TODO add your handling code here:
        boolean wasEdit = (editIndex >= 0);
        resetModeTambah();
        if (!wasEdit && clear) {
            nourut--;
            clear = false;
        }
    }//GEN-LAST:event_IEclearBtnActionPerformed

    private void IEsaveToCSVBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IEsaveToCSVBtnActionPerformed
        // TODO add your handling code here:
        DataKaryawan.cetakCSV();
        if (DataKaryawan.errGagalcsv != null) {
            JOptionPane.showMessageDialog(this, DataKaryawan.errGagalcsv, "Error CSV", JOptionPane.ERROR_MESSAGE);
        }
        JOptionPane.showMessageDialog(this, "Sukses menyimpan data dalam .csv");
    }//GEN-LAST:event_IEsaveToCSVBtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new InputEditData(null, "").setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel IDUserLabel;
    private javax.swing.JButton IEbackBtn;
    private javax.swing.JButton IEclearBtn;
    private javax.swing.JComboBox<String> IEjabatanInput;
    private com.toedter.calendar.JDateChooser IEkalenderInput;
    private javax.swing.JRadioButton IEkar1Opt;
    private javax.swing.JRadioButton IEkar2Opt;
    private javax.swing.JTextField IEnamaInput;
    private javax.swing.JTextPane IEnomorIDoutput;
    private javax.swing.JButton IEprintIDbtn;
    private javax.swing.JButton IEsaveBtn;
    private javax.swing.JButton IEsaveToCSVBtn;
    private javax.swing.JComboBox<String> IEshiftInput;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

}
