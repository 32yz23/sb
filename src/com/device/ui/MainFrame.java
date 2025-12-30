package com.device.ui;

import com.device.singleton.DeviceManager;
import com.device.observer.LogObserver;
import com.device.model.*;
import com.device.factory.*;
import com.device.decorator.*;
import com.device.strategy.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

/**
 * 主界面
 */
public class MainFrame extends JFrame {
    private DeviceManager deviceManager;
    private LogObserver logObserver;
    private JTable deviceTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;
    private SearchStrategy searchStrategy;

    public MainFrame() {
        deviceManager = DeviceManager.getInstance();
        logObserver = new LogObserver();
        deviceManager.addObserver(logObserver);
        searchStrategy = new SearchByName();

        initUI();
        initSampleData();
    }

    private void initUI() {
        setTitle("设备管理系统 - 设计模式演示");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 240, 245));

        // 顶部标题
        JPanel titlePanel = createTitlePanel();
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // 中间分割面板
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(750);
        splitPane.setLeftComponent(createDevicePanel());
        splitPane.setRightComponent(createLogPanel());

        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel createTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(70, 130, 180));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("设备管理系统");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("工厂 | 单例 | 装饰 | 策略 | 观察者模式");
        subtitleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(220, 220, 220));

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(subtitleLabel, BorderLayout.CENTER);

        panel.add(textPanel, BorderLayout.WEST);

        return panel;
    }

    private JPanel createDevicePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "设备列表",
            0, 0,
            new Font("微软雅黑", Font.BOLD, 14),
            new Color(70, 130, 180)
        ));

        // 搜索面板
        JPanel searchPanel = createSearchPanel();
        panel.add(searchPanel, BorderLayout.NORTH);

        // 表格
        String[] columns = {"ID", "名称", "类型", "价格", "状态", "描述"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        deviceTable = new JTable(tableModel);
        deviceTable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        deviceTable.setRowHeight(30);
        deviceTable.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 12));
        deviceTable.getTableHeader().setBackground(new Color(70, 130, 180));
        deviceTable.getTableHeader().setForeground(Color.WHITE);
        deviceTable.setSelectionBackground(new Color(173, 216, 230));

        JScrollPane scrollPane = new JScrollPane(deviceTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // 按钮面板
        JPanel buttonPanel = createButtonPanel();
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(Color.WHITE);

        JLabel label = new JLabel("搜索策略:");
        label.setFont(new Font("微软雅黑", Font.PLAIN, 12));

        String[] strategies = {"按名称", "按类型", "按ID"};
        JComboBox<String> strategyBox = new JComboBox<>(strategies);
        strategyBox.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        strategyBox.addActionListener(e -> {
            String selected = (String) strategyBox.getSelectedItem();
            switch (selected) {
                case "按名称": searchStrategy = new SearchByName(); break;
                case "按类型": searchStrategy = new SearchByType(); break;
                case "按ID": searchStrategy = new SearchById(); break;
            }
        });

        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("微软雅黑", Font.PLAIN, 12));

        JButton searchBtn = createStyledButton("搜索", new Color(70, 130, 180));
        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) {
                refreshTable();
            } else {
                var results = searchStrategy.search(deviceManager.getAllDevices(), keyword);
                updateTable(results);
            }
        });

        JButton resetBtn = createStyledButton("重置", new Color(100, 149, 237));
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        panel.add(label);
        panel.add(strategyBox);
        panel.add(searchField);
        panel.add(searchBtn);
        panel.add(resetBtn);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(Color.WHITE);

        JButton addBtn = createStyledButton("添加设备", new Color(60, 179, 113));
        addBtn.addActionListener(e -> showAddDeviceDialog());

        JButton decorateBtn = createStyledButton("装饰设备", new Color(255, 140, 0));
        decorateBtn.addActionListener(e -> showDecorateDialog());

        JButton deleteBtn = createStyledButton("删除设备", new Color(220, 20, 60));
        deleteBtn.addActionListener(e -> deleteSelectedDevice());

        JButton refreshBtn = createStyledButton("刷新列表", new Color(70, 130, 180));
        refreshBtn.addActionListener(e -> refreshTable());

        panel.add(addBtn);
        panel.add(decorateBtn);
        panel.add(deleteBtn);
        panel.add(refreshBtn);

        return panel;
    }

    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "操作日志 (观察者模式)",
            0, 0,
            new Font("微软雅黑", Font.BOLD, 14),
            new Color(70, 130, 180)
        ));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setBackground(new Color(250, 250, 250));

        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton clearBtn = createStyledButton("清空日志", new Color(220, 20, 60));
        clearBtn.addActionListener(e -> {
            logObserver.clearLogs();
            logArea.setText("");
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(clearBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        // 定时更新日志
        Timer timer = new Timer(500, e -> logArea.setText(logObserver.getLogs()));
        timer.start();

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void showAddDeviceDialog() {
        JDialog dialog = new JDialog(this, "添加设备 (工厂模式)", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        String[] deviceTypes = {"计算机", "服务器", "打印机"};
        JComboBox<String> typeBox = new JComboBox<>(deviceTypes);
        JTextField idField = new JTextField(15);
        JTextField nameField = new JTextField(15);
        JTextField priceField = new JTextField(15);
        JTextField param1Field = new JTextField(15);
        JTextField param2Field = new JTextField(15);

        JLabel param1Label = new JLabel("CPU:");
        JLabel param2Label = new JLabel("内存:");

        typeBox.addActionListener(e -> {
            String type = (String) typeBox.getSelectedItem();
            switch (type) {
                case "计算机":
                    param1Label.setText("CPU:");
                    param2Label.setText("内存:");
                    break;
                case "服务器":
                    param1Label.setText("核心数:");
                    param2Label.setText("存储:");
                    break;
                case "打印机":
                    param1Label.setText("类型:");
                    param2Label.setText("速度:");
                    break;
            }
        });

        int row = 0;
        addFormField(panel, gbc, row++, "设备类型:", typeBox);
        addFormField(panel, gbc, row++, "设备ID:", idField);
        addFormField(panel, gbc, row++, "设备名称:", nameField);
        addFormField(panel, gbc, row++, "价格:", priceField);
        addFormField(panel, gbc, row++, param1Label, param1Field);
        addFormField(panel, gbc, row++, param2Label, param2Field);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton confirmBtn = createStyledButton("确认", new Color(60, 179, 113));
        JButton cancelBtn = createStyledButton("取消", new Color(128, 128, 128));

        confirmBtn.addActionListener(e -> {
            try {
                String type = (String) typeBox.getSelectedItem();
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String param1 = param1Field.getText().trim();
                String param2 = param2Field.getText().trim();

                if (id.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "ID和名称不能为空！");
                    return;
                }

                DeviceFactory factory = null;
                switch (type) {
                    case "计算机": factory = new ComputerFactory(); break;
                    case "服务器": factory = new ServerFactory(); break;
                    case "打印机": factory = new PrinterFactory(); break;
                }

                Device device = factory.createDevice(id, name, price, param1, param2);
                deviceManager.addDevice(device);
                refreshTable();
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "价格格式错误！");
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(confirmBtn);
        buttonPanel.add(cancelBtn);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showDecorateDialog() {
        int selectedRow = deviceTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选择一个设备！");
            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 0);
        Device device = deviceManager.getDeviceById(id);

        JDialog dialog = new JDialog(this, "装饰设备 (装饰模式)", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JCheckBox warrantyCheck = new JCheckBox("添加保修服务");
        JTextField warrantyField = new JTextField("3", 10);
        JCheckBox insuranceCheck = new JCheckBox("添加保险服务");
        String[] insuranceTypes = {"基础保险", "全面保险", "高级保险"};
        JComboBox<String> insuranceBox = new JComboBox<>(insuranceTypes);

        int row = 0;
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("当前设备: " + device.getName()), gbc);

        gbc.gridy = row++; gbc.gridwidth = 1;
        panel.add(warrantyCheck, gbc);
        gbc.gridx = 1;
        panel.add(new JLabel("年限:"), gbc);
        gbc.gridx = 0; gbc.gridy = row++;
        panel.add(warrantyField, gbc);

        gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(insuranceCheck, gbc);
        gbc.gridy = row++;
        panel.add(insuranceBox, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton confirmBtn = createStyledButton("确认", new Color(60, 179, 113));
        JButton cancelBtn = createStyledButton("取消", new Color(128, 128, 128));

        confirmBtn.addActionListener(e -> {
            Device decorated = device;
            if (warrantyCheck.isSelected()) {
                int years = Integer.parseInt(warrantyField.getText());
                decorated = new WarrantyDecorator(decorated, years);
            }
            if (insuranceCheck.isSelected()) {
                String type = (String) insuranceBox.getSelectedItem();
                decorated = new InsuranceDecorator(decorated, type);
            }

            // 更新设备信息
            tableModel.setValueAt(String.format("%.2f", decorated.getPrice()), selectedRow, 3);
            tableModel.setValueAt(decorated.getDescription(), selectedRow, 5);
            deviceManager.updateDevice(device);

            dialog.dispose();
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(confirmBtn);
        buttonPanel.add(cancelBtn);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void deleteSelectedDevice() {
        int selectedRow = deviceTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选择一个设备！");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除该设备吗？", "确认删除", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String id = (String) tableModel.getValueAt(selectedRow, 0);
            Device device = deviceManager.getDeviceById(id);
            deviceManager.removeDevice(device);
            refreshTable();
        }
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        addFormField(panel, gbc, row, label, field);
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, JLabel label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void refreshTable() {
        updateTable(deviceManager.getAllDevices());
    }

    private void updateTable(java.util.List<Device> devices) {
        tableModel.setRowCount(0);
        for (Device device : devices) {
            Object[] row = {
                device.getId(),
                device.getName(),
                device.getType(),
                String.format("%.2f", device.getPrice()),
                device.getStatus(),
                device.getDescription()
            };
            tableModel.addRow(row);
        }
    }

    private void initSampleData() {
        DeviceFactory computerFactory = new ComputerFactory();
        DeviceFactory serverFactory = new ServerFactory();
        DeviceFactory printerFactory = new PrinterFactory();

        deviceManager.addDevice(computerFactory.createDevice("C001", "戴尔工作站", 5999.0, "Intel i7", "16GB"));
        deviceManager.addDevice(computerFactory.createDevice("C002", "联想笔记本", 4599.0, "AMD Ryzen 5", "8GB"));
        deviceManager.addDevice(serverFactory.createDevice("S001", "IBM服务器", 25999.0, "16", "2TB"));
        deviceManager.addDevice(printerFactory.createDevice("P001", "惠普激光打印机", 1299.0, "激光", "40"));

        refreshTable();
    }
}
