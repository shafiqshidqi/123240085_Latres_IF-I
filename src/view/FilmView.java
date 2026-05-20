package view;

import controller.FilmController;
import model.Film;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FilmView extends JFrame {

    private FilmController controller;

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtJudul, txtAlur, txtPenokohan, txtAkting;
    private JButton btnTambah, btnUpdate, btnDelete, btnClear;

    private int selectedId = -1;

    public FilmView() {
        controller = new FilmController();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Manajemen Data Movie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---- Table (left/center) ----
        String[] columns = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> onRowSelected());

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ---- Right panel ----
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new GridBagLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Judul
        gbc.gridy = 0;
        rightPanel.add(new JLabel("Judul"), gbc);
        gbc.gridy = 1;
        txtJudul = new JTextField(15);
        rightPanel.add(txtJudul, gbc);

        // Alur
        gbc.gridy = 2;
        rightPanel.add(new JLabel("Alur"), gbc);
        gbc.gridy = 3;
        txtAlur = new JTextField(15);
        rightPanel.add(txtAlur, gbc);

        // Penokohan
        gbc.gridy = 4;
        rightPanel.add(new JLabel("Penokohan"), gbc);
        gbc.gridy = 5;
        txtPenokohan = new JTextField(15);
        rightPanel.add(txtPenokohan, gbc);

        // Akting
        gbc.gridy = 6;
        rightPanel.add(new JLabel("Akting"), gbc);
        gbc.gridy = 7;
        txtAkting = new JTextField(15);
        rightPanel.add(txtAkting, gbc);

        // Buttons
        btnTambah = new JButton("Tambah");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear  = new JButton("Clear");

        gbc.gridy = 8;  rightPanel.add(btnTambah, gbc);
        gbc.gridy = 9;  rightPanel.add(btnUpdate, gbc);
        gbc.gridy = 10; rightPanel.add(btnDelete, gbc);
        gbc.gridy = 11; rightPanel.add(btnClear, gbc);

        add(rightPanel, BorderLayout.EAST);

        // ---- Button actions ----
        btnTambah.addActionListener(e -> tambah());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnClear.addActionListener(e -> clearForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Film> films = controller.getAllFilm();
        for (Film f : films) {
            tableModel.addRow(new Object[]{
                f.getJudul(), f.getAlur(), f.getPenokohan(), f.getAkting(), f.getNilai()
            });
        }
    }

    private void onRowSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        List<Film> films = controller.getAllFilm();
        Film f = films.get(row);
        selectedId = f.getIdFilm();
        txtJudul.setText(f.getJudul());
        txtAlur.setText(String.valueOf(f.getAlur()));
        txtPenokohan.setText(String.valueOf(f.getPenokohan()));
        txtAkting.setText(String.valueOf(f.getAkting()));
    }

    private void tambah() {
        try {
            String judul = txtJudul.getText().trim();
            if (judul.isEmpty()) { JOptionPane.showMessageDialog(this, "Judul tidak boleh kosong!"); return; }
            float alur = Float.parseFloat(txtAlur.getText().trim());
            float penokohan = Float.parseFloat(txtPenokohan.getText().trim());
            float akting = Float.parseFloat(txtAkting.getText().trim());
            if (!validNilai(alur) || !validNilai(penokohan) || !validNilai(akting)) {
                JOptionPane.showMessageDialog(this, "Nilai harus antara 0 sampai 5!");
                return;
            }
            controller.tambahFilm(judul, alur, penokohan, akting);
            JOptionPane.showMessageDialog(this, "Data Movie Berhasil Ditambahkan");
            clearForm();
            loadData();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nilai Alur, Penokohan, dan Akting harus berupa angka!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void update() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!"); return; }
        try {
            String judul = txtJudul.getText().trim();
            if (judul.isEmpty()) { JOptionPane.showMessageDialog(this, "Judul tidak boleh kosong!"); return; }
            float alur = Float.parseFloat(txtAlur.getText().trim());
            float penokohan = Float.parseFloat(txtPenokohan.getText().trim());
            float akting = Float.parseFloat(txtAkting.getText().trim());
            if (!validNilai(alur) || !validNilai(penokohan) || !validNilai(akting)) {
                JOptionPane.showMessageDialog(this, "Nilai harus antara 0 sampai 5!");
                return;
            }
            controller.updateFilm(selectedId, judul, alur, penokohan, akting);
            JOptionPane.showMessageDialog(this, "Data Movie Berhasil Diupdate");
            clearForm();
            loadData();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nilai Alur, Penokohan, dan Akting harus berupa angka!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void delete() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!"); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.deleteFilm(selectedId);
                JOptionPane.showMessageDialog(this, "Data Movie Berhasil Dihapus");
                clearForm();
                loadData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    private void clearForm() {
        txtJudul.setText("");
        txtAlur.setText("");
        txtPenokohan.setText("");
        txtAkting.setText("");
        selectedId = -1;
        table.clearSelection();
    }

    private boolean validNilai(float val) {
        return val >= 0 && val <= 5;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FilmView().setVisible(true));
    }
}
