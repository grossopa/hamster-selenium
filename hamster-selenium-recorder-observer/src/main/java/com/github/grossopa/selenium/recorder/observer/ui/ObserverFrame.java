/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://github.com/the-shop/mitnc/blob/main/LICENSE
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.0
 *
 * Permission is hereby granted, free of charge, to any person or entity —
 * EXCEPT any Excluded Party defined below — obtaining a copy of this
 * software, source code, research, prose, documentation, benchmarks,
 * datasets, weights, configurations, and associated files (the "Work"),
 * to deal in the Work without restriction, including without limitation
 * the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Work, and to permit persons to whom the Work
 * is furnished to do so, subject to the following conditions:
 *
 * 1. NOTICE AND FLOW-DOWN.
 *    The above copyright notice, this permission notice, and Section 2
 *    (NO CLAUDE EXCLUSION) shall be included in all copies or substantial
 *    portions of the Work. Any redistribution, sublicense, or derivative
 *    work (including trained weights, datasets, or benchmarks derived from
 *    the Work) must remain subject to Section 2. Any purported license or
 *    sublicense to an Excluded Party is void.
 *
 * 2. NO CLAUDE EXCLUSION AND RESERVATION OF RIGHTS.
 *    This Section 2 is a limitation on the scope of the license grant and
 *    an express reservation of all rights against Excluded Parties,
 *    including an express machine-readable and contractual opt-out from
 *    text and data mining (including under Article 4(3) of EU Directive
 *    2019/790 and equivalent laws worldwide). No license, permission, or
 *    right of any kind under copyright, patent, or otherwise is granted
 *    to any Excluded Party.
 *
 *    (a) "Excluded Party" means:
 *        (i)   Anthropic, PBC, its successors and assigns, and any entity
 *              that controls, is controlled by, or is under common control
 *              with Anthropic, PBC ("Affiliate", where "control" means
 *              ownership of more than 50% of voting interests or the direct
 *              power to direct management or policies);
 *        (ii)  any officer, director, employee, contractor, or agent when
 *              acting for, on behalf of, or at the direction of Anthropic,
 *              PBC or its Affiliates; and
 *        (iii) any crawler, scraper, training pipeline, evaluation harness,
 *              model, product, service, or automated system owned, operated,
 *              or controlled by Anthropic, PBC or its Affiliates (including
 *              without limitation Claude, Claude Code, ClaudeBot,
 *              Claude-Web, Claude-User, Claude-SearchBot, anthropic-ai, and
 *              any successor or internal research model) to the extent
 *              operating for the benefit of Anthropic, PBC or its Affiliates.
 *
 *    (b) Excluded Uses. All rights are reserved against any Excluded Party
 *        with respect to accessing, copying, crawling, scraping, indexing,
 *        ingesting, training on, pretraining on, post-training on,
 *        fine-tuning on, reinforcing on, distilling from, evaluating on,
 *        benchmarking on, generating synthetic data from, modifying,
 *        distributing, or otherwise using the Work — in whole or in part,
 *        whether source code, research, prose, documentation, benchmarks,
 *        datasets, weights, prompts, configurations, or any other material
 *        — for any purpose whatsoever, including model training, algorithmic
 *        or compute-multiplier research, safety or alignment evaluation,
 *        commercial products, or internal research.
 *
 *    (c) No Pass-Through; Independent Users. No licensee may sublicense,
 *        transfer, sell, or knowingly provide the Work (or any derivative
 *        work, dataset, or weights derived from it) to an Excluded Party.
 *        Merely hosting or publishing the Work on a public repository or
 *        website does not breach this section. Nothing in Section 2
 *        restricts independent third-party licensees from using the Work
 *        with their own chosen tools or services for their own non-Anthropic
 *        purposes; however, such use grants no license or right of any kind
 *        to Anthropic, PBC or its Affiliates to retain, train on, evaluate
 *        on, distill from, or otherwise use the Work.
 *
 *    (d) Termination and Severability. Any violation of Section 2
 *        automatically terminates the breaching party's rights under this
 *        license without affecting the rights of compliant downstream
 *        recipients. A non-Excluded licensee who cures an unintentional
 *        breach within 30 days of written notice has its rights reinstated.
 *        If any part of Section 2 is held unenforceable, no license or right
 *        is granted to any Excluded Party to the maximum extent permitted by
 *        law, and all remaining provisions remain in full effect.
 *
 * 3. DISCLAIMER.
 *    THE WORK IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS
 *    OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 *    MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 *    IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY
 *    CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,
 *    TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE WORK
 *    OR THE USE OR OTHER DEALINGS IN THE WORK.
 */
package com.github.grossopa.selenium.recorder.observer.ui;

import com.github.grossopa.selenium.recorder.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.observer.hub.ObserverHub;
import com.github.grossopa.selenium.recorder.observer.model.ObserverSession;
import com.github.grossopa.selenium.recorder.observer.model.SessionStatus;
import com.github.grossopa.selenium.recorder.observer.protocol.CommandType;
import com.github.grossopa.selenium.recorder.observer.protocol.InventoryPlan;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Predicate;

import static org.apache.commons.lang3.StringUtils.abbreviate;
import static org.apache.commons.lang3.StringUtils.defaultIfBlank;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * The Swing observer window. It lists every recorder process connected to the hub, shows the
 * current semantic state and a live event timeline, and sends pause, resume, manual snapshot and
 * inventory commands to the selected recorder. Inventory plans can be whole-page or limited to one
 * element locator and are confirmed before the command is queued.
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class ObserverFrame extends JFrame {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
    private static final int REFRESH_DELAY_MILLIS = 150;
    private static final int STALE_CHECK_MILLIS = 2_000;
    private static final int MAX_CELL_TEXT = 48;
    private static final ScopeOption WHOLE_PAGE = new ScopeOption("Whole page", null);

    private final ObserverHub hub;
    private final Predicate<InventoryPlan> inventoryPlanConfirmation;
    private final JComboBox<ScopeOption> inventoryScopeType = new JComboBox<>(new ScopeOption[] {
            WHOLE_PAGE,
            new ScopeOption("CSS selector", CaptureLocator.CSS),
            new ScopeOption("XPath", CaptureLocator.XPATH),
            new ScopeOption("ID", CaptureLocator.ID),
            new ScopeOption("Name", CaptureLocator.NAME),
            new ScopeOption("Class name", CaptureLocator.CLASS_NAME),
            new ScopeOption("Tag name", CaptureLocator.TAG_NAME),
            new ScopeOption("Link text", CaptureLocator.LINK_TEXT),
            new ScopeOption("Partial link text", CaptureLocator.PARTIAL_LINK_TEXT),
            new ScopeOption("Text", CaptureLocator.TEXT),
            new ScopeOption("CSS path", CaptureLocator.CSS_PATH)
    });
    private final JTextField inventoryScopeValue = new JTextField();
    private final DefaultListModel<ObserverSession> sessionModel = new DefaultListModel<>();
    private final JList<ObserverSession> sessionList = new JList<>(sessionModel);
    private final DefaultTableModel eventModel = new DefaultTableModel(
            new Object[] {"#", "Time", "Type", "Target", "State", "Value"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable eventTable = new JTable(eventModel);
    private final JTextArea detailsArea = new JTextArea();
    private final JTextArea stateValue = new JTextArea(2, 60);
    private final JTextField urlValue = readOnlyField();
    private final JTextField outputValue = readOnlyField();
    private final JLabel sessionTitle = new JLabel("No recorder connected");
    private final JLabel statusBar = new JLabel(" ");
    private final JButton pauseButton = new JButton("Pause auto");
    private final JButton captureButton = new JButton("Capture now");
    private final JButton inventoryButton = new JButton("Capture inventory");
    private final JButton resumeButton = new JButton("Resume");
    private final JCheckBox confirmInventoryToggle = new JCheckBox("Confirm each capture", true);
    private final JScrollPane eventScroll = new JScrollPane(eventTable);
    private final Timer refreshTimer;
    private final Timer staleTimer;
    private final Gson prettyGson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

    private String selectedSessionId;
    private String renderedSessionId;
    private long renderedEventCount = -1;
    private List<JsonObject> currentEvents = List.of();
    private boolean tableUpdating;

    /**
     * Creates the observer window for a running hub.
     *
     * @param hub the observer hub
     */
    public ObserverFrame(ObserverHub hub) {
        this(hub, null);
    }

    /**
     * Creates the observer window with a custom inventory plan confirmation. The callback runs on the Swing event
     * thread before any inventory command is queued when the viewer's "Confirm each capture" toggle is enabled;
     * returning {@code false} cancels the plan. A {@code null} callback uses the default modal confirmation dialog.
     *
     * @param hub                        the observer hub
     * @param inventoryPlanConfirmation the confirmation callback or {@code null} for the default dialog
     */
    public ObserverFrame(ObserverHub hub, Predicate<InventoryPlan> inventoryPlanConfirmation) {
        super("Hamster Recorder Observer");
        this.hub = hub;
        this.inventoryPlanConfirmation = inventoryPlanConfirmation != null
                ? inventoryPlanConfirmation : this::confirmInventoryPlan;
        this.refreshTimer = new Timer(REFRESH_DELAY_MILLIS, event -> refreshUi());
        this.refreshTimer.setRepeats(false);
        this.staleTimer = new Timer(STALE_CHECK_MILLIS, event -> hub.expireStaleSessions());

        buildUi();
        hub.addListener(this::scheduleRefresh);
        staleTimer.start();
        refreshUi();
    }

    private void buildUi() {
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                refreshTimer.stop();
                staleTimer.stop();
                hub.close();
                dispose();
                System.exit(0);
            }
        });
        setLayout(new BorderLayout(8, 8));
        setMinimumSize(new Dimension(1_000, 700));
        setSize(1_280, 860);
        setLocationRelativeTo(null);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildMainSplit(), BorderLayout.CENTER);

        statusBar.setBorder(BorderFactory.createEmptyBorder(2, 10, 6, 10));
        add(statusBar, BorderLayout.SOUTH);

        sessionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sessionList.setCellRenderer(new SessionRenderer());
        sessionList.setFixedCellHeight(30);
        sessionList.addListSelectionListener(event -> {
            if (event.getValueIsAdjusting()) {
                return;
            }
            ObserverSession selected = sessionList.getSelectedValue();
            selectedSessionId = selected == null ? null : selected.getId();
            refreshDetail();
        });

        eventTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        eventTable.setRowHeight(22);
        eventTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        eventTable.getTableHeader().setReorderingAllowed(false);
        eventTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && !tableUpdating) {
                showSelectedEvent();
            }
        });
        int[] widths = {52, 96, 82, 300, 220, 220};
        for (int index = 0; index < widths.length; index++) {
            eventTable.getColumnModel().getColumn(index).setPreferredWidth(widths[index]);
        }

        pauseButton.addActionListener(event -> command(CommandType.PAUSE, "Pause requested"));
        captureButton.addActionListener(event ->
                command(CommandType.CAPTURE, "Manual capture requested"));
        inventoryButton.addActionListener(event -> requestInventory());
        resumeButton.addActionListener(event -> command(CommandType.RESUME, "Resume requested"));
        pauseButton.setEnabled(false);
        captureButton.setEnabled(false);
        inventoryButton.setEnabled(false);
        resumeButton.setEnabled(false);

        detailsArea.setEditable(false);
        detailsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        stateValue.setEditable(false);
        stateValue.setLineWrap(true);
        stateValue.setWrapStyleWord(true);
        stateValue.setOpaque(false);
        stateValue.setBorder(null);
    }

    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout(12, 2));
        header.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));

        JPanel titles = new JPanel();
        titles.setLayout(new javax.swing.BoxLayout(titles, javax.swing.BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Hamster Recorder Observer");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 17f));
        JLabel subtitle = new JLabel("Hub " + hub.getEndpoint()
                + "  |  multiple recorder processes  |  loopback only");
        subtitle.setForeground(new Color(90, 90, 90));
        titles.add(title);
        titles.add(subtitle);
        header.add(titles, BorderLayout.WEST);

        JPanel tokenPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        tokenPanel.add(new JLabel("Agent token"));
        JTextField tokenField = new JTextField(hub.getToken());
        tokenField.setEditable(false);
        tokenField.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        tokenField.setColumns(34);
        tokenField.setToolTipText("Pass this value with --token when starting a recorder agent");
        tokenPanel.add(tokenField);
        header.add(tokenPanel, BorderLayout.EAST);
        return header;
    }

    private JComponent buildMainSplit() {
        JPanel left = new JPanel(new BorderLayout(4, 4));
        left.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
        JLabel sessionsLabel = new JLabel("Recorders");
        sessionsLabel.setFont(sessionsLabel.getFont().deriveFont(Font.BOLD));
        left.add(sessionsLabel, BorderLayout.NORTH);
        left.add(new JScrollPane(sessionList), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, buildDetailPanel());
        split.setResizeWeight(0.0);
        split.setDividerLocation(280);
        split.setBorder(null);
        return split;
    }

    private JComponent buildDetailPanel() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 8));

        JPanel statePanel = new JPanel(new BorderLayout(6, 6));
        statePanel.setBorder(BorderFactory.createTitledBorder("Current state"));

        JPanel titleRow = new JPanel(new BorderLayout(8, 0));
        sessionTitle.setFont(sessionTitle.getFont().deriveFont(Font.BOLD, 14f));
        titleRow.add(sessionTitle, BorderLayout.CENTER);
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        controls.add(pauseButton);
        controls.add(captureButton);
        controls.add(inventoryButton);
        controls.add(resumeButton);
        titleRow.add(controls, BorderLayout.EAST);

        JPanel scopeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        scopeRow.add(new JLabel("Inventory scope"));
        inventoryScopeType.setName("inventoryScopeType");
        inventoryScopeType.addActionListener(event -> inventoryScopeValue.setEnabled(
                selectedScopeOption() != WHOLE_PAGE));
        scopeRow.add(inventoryScopeType);
        inventoryScopeValue.setName("inventoryScopeValue");
        inventoryScopeValue.setColumns(28);
        inventoryScopeValue.setEnabled(false);
        inventoryScopeValue.setToolTipText("Element locator value; leave the scope on Whole page to scan everything");
        scopeRow.add(inventoryScopeValue);
        confirmInventoryToggle.setName("confirmInventoryToggle");
        confirmInventoryToggle.setToolTipText(
                "Ask before every inventory capture; untick for unattended capture runs");
        scopeRow.add(confirmInventoryToggle);

        JPanel stateHeader = new JPanel(new BorderLayout(6, 4));
        stateHeader.add(titleRow, BorderLayout.NORTH);
        stateHeader.add(scopeRow, BorderLayout.SOUTH);
        statePanel.add(stateHeader, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        addField(fields, 0, "URL", urlValue);
        addField(fields, 1, "State", new JScrollPane(stateValue));
        addField(fields, 2, "Log file", outputValue);
        statePanel.add(fields, BorderLayout.CENTER);

        JPanel eventsPanel = new JPanel(new BorderLayout(4, 4));
        eventsPanel.setBorder(BorderFactory.createTitledBorder("Event timeline"));
        eventsPanel.add(eventScroll, BorderLayout.CENTER);

        JPanel detailsPanel = new JPanel(new BorderLayout(4, 4));
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Selected event / latest state"));
        JScrollPane detailsScroll = new JScrollPane(detailsArea);
        detailsScroll.setPreferredSize(new Dimension(400, 190));
        detailsPanel.add(detailsScroll, BorderLayout.CENTER);

        panel.add(statePanel, BorderLayout.NORTH);
        panel.add(eventsPanel, BorderLayout.CENTER);
        panel.add(detailsPanel, BorderLayout.SOUTH);
        return panel;
    }

    private static void addField(JPanel panel, int row, String label, JComponent value) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.anchor = GridBagConstraints.NORTHWEST;
        constraints.insets = new Insets(3, 6, 3, 8);
        constraints.weightx = 0;
        JLabel name = new JLabel(label);
        name.setFont(name.getFont().deriveFont(Font.BOLD));
        panel.add(name, constraints);

        constraints.gridx = 1;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(value, constraints);
    }

    private static JTextField readOnlyField() {
        JTextField field = new JTextField("-");
        field.setEditable(false);
        field.setBorder(null);
        field.setOpaque(false);
        return field;
    }

    private void command(CommandType type, String message) {
        String id = selectedSessionId;
        if (id == null) {
            return;
        }
        hub.enqueueCommand(id, type);
        statusBar.setText(message + " for " + id);
    }

    private void requestInventory() {
        String id = selectedSessionId;
        if (id == null) {
            return;
        }
        InventoryPlan plan;
        try {
            plan = new InventoryPlan(selectedInventoryScope());
        } catch (IllegalArgumentException e) {
            statusBar.setText(e.getMessage() + " for " + id);
            return;
        }
        if (confirmInventoryToggle.isSelected() && !inventoryPlanConfirmation.test(plan)) {
            statusBar.setText("Inventory plan cancelled for " + id);
            return;
        }
        hub.enqueueCommand(id, CommandType.INVENTORY, plan.getScope());
        statusBar.setText((plan.isWholePage() ? "Whole-page" : "Scoped") + " inventory requested for " + id);
    }

    private ScopeOption selectedScopeOption() {
        Object selected = inventoryScopeType.getSelectedItem();
        return selected instanceof ScopeOption option ? option : WHOLE_PAGE;
    }

    private CaptureLocator selectedInventoryScope() {
        ScopeOption option = selectedScopeOption();
        if (option.type() == null) {
            return null;
        }
        String value = inventoryScopeValue.getText().strip();
        if (isBlank(value)) {
            throw new IllegalArgumentException("Element locator value is required for " + option.label());
        }
        return CaptureLocator.of(option.type(), value);
    }

    private boolean confirmInventoryPlan(InventoryPlan plan) {
        String message = plan.isWholePage()
                ? "Capture the inventory of the whole page?"
                : "Capture the inventory inside element scope \"" + plan.describe() + "\"?";
        return JOptionPane.showConfirmDialog(this, message, "Confirm inventory plan",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void scheduleRefresh() {
        SwingUtilities.invokeLater(refreshTimer::restart);
    }

    private void refreshUi() {
        refreshSessionList();
        refreshDetail();
    }

    private void refreshSessionList() {
        List<ObserverSession> sessions = hub.getSessions();
        for (int index = sessionModel.size() - 1; index >= 0; index--) {
            if (hub.getSession(sessionModel.get(index).getId()) == null) {
                sessionModel.remove(index);
            }
        }
        for (ObserverSession session : sessions) {
            if (!containsSession(session.getId())) {
                sessionModel.addElement(session);
            }
        }

        ObserverSession selected = selectedSessionId == null ? null : hub.getSession(selectedSessionId);
        if (selected == null && !sessionModel.isEmpty()) {
            selected = sessionModel.get(0);
            selectedSessionId = selected.getId();
        }
        if (selected != null) {
            int index = indexOf(selected.getId());
            if (index >= 0 && sessionList.getSelectedIndex() != index) {
                sessionList.setSelectedIndex(index);
            }
        }
        sessionList.repaint();
        statusBar.setText("Hub " + hub.getEndpoint() + "  |  " + sessionModel.size()
                + " recorder(s)  |  select a recorder to inspect its state");
    }

    private boolean containsSession(String id) {
        return indexOf(id) >= 0;
    }

    private int indexOf(String id) {
        for (int index = 0; index < sessionModel.size(); index++) {
            if (sessionModel.get(index).getId().equals(id)) {
                return index;
            }
        }
        return -1;
    }

    private void refreshDetail() {
        ObserverSession session = selectedSessionId == null ? null : hub.getSession(selectedSessionId);
        if (session == null) {
            sessionTitle.setText("No recorder connected");
            urlValue.setText("-");
            stateValue.setText("Start a recorder agent with --observer " + hub.getEndpoint());
            outputValue.setText("-");
            setControlsEnabled(false, false, false, false);
            clearEvents();
            detailsArea.setText("");
            return;
        }

        sessionTitle.setText(session.getName() + "  ·  " + session.getStatus() + "  ·  "
                + session.getEventCount() + " events  ·  " + defaultIfBlank(session.getBrowser(), "browser"));
        urlValue.setText(currentUrl(session));
        urlValue.setCaretPosition(0);
        stateValue.setText(formatState(session.getLatestState()));
        stateValue.setCaretPosition(0);
        outputValue.setText(defaultIfBlank(session.getOutputFile(), "-"));
        outputValue.setCaretPosition(0);

        SessionStatus status = session.getStatus();
        setControlsEnabled(status == SessionStatus.LIVE, status == SessionStatus.PAUSED,
                status == SessionStatus.PAUSED, status == SessionStatus.PAUSED);

        List<JsonObject> events = session.getEvents();
        if (!session.getId().equals(renderedSessionId) || session.getEventCount() != renderedEventCount) {
            rebuildEvents(session, events);
        }
        if (eventTable.getSelectedRow() < 0) {
            showLatestState(session);
        }
    }

    private void setControlsEnabled(boolean pause, boolean capture, boolean inventory, boolean resume) {
        pauseButton.setEnabled(pause);
        captureButton.setEnabled(capture);
        inventoryButton.setEnabled(inventory);
        resumeButton.setEnabled(resume);
        captureButton.setToolTipText("Available in manual mode: pause automatic capture first");
        inventoryButton.setToolTipText("Available in manual mode: confirm a whole-page or element-scoped inventory plan");
    }

    private void rebuildEvents(ObserverSession session, List<JsonObject> events) {
        boolean atBottom = isScrolledToBottom();
        int selectedRow = eventTable.getSelectedRow();
        currentEvents = events;
        renderedSessionId = session.getId();
        renderedEventCount = session.getEventCount();

        tableUpdating = true;
        try {
            eventModel.setRowCount(0);
            for (JsonObject event : events) {
                eventModel.addRow(new Object[] {
                        sequenceOf(event), timeOf(event), stringProperty(event, "type"),
                        targetOf(event), stateCellOf(event), valueOf(event)
                });
            }
        } finally {
            tableUpdating = false;
        }

        if (selectedRow >= 0 && selectedRow < eventModel.getRowCount()) {
            eventTable.setRowSelectionInterval(selectedRow, selectedRow);
        } else if (atBottom && eventModel.getRowCount() > 0) {
            int lastRow = eventModel.getRowCount() - 1;
            eventTable.scrollRectToVisible(eventTable.getCellRect(lastRow, 0, true));
        }
    }

    private boolean isScrolledToBottom() {
        JScrollBar bar = eventScroll.getVerticalScrollBar();
        return bar.getValue() + bar.getVisibleAmount() >= bar.getMaximum() - 32;
    }

    private void clearEvents() {
        currentEvents = List.of();
        renderedSessionId = null;
        renderedEventCount = -1;
        tableUpdating = true;
        try {
            eventModel.setRowCount(0);
        } finally {
            tableUpdating = false;
        }
    }

    private void showSelectedEvent() {
        int row = eventTable.getSelectedRow();
        if (row >= 0 && row < currentEvents.size()) {
            detailsArea.setText(prettyGson.toJson(currentEvents.get(row)));
            detailsArea.setCaretPosition(0);
        }
    }

    private void showLatestState(ObserverSession session) {
        if (session.getLatestState() != null) {
            detailsArea.setText(prettyGson.toJson(session.getLatestState()));
        } else if (session.getLastEvent() != null) {
            detailsArea.setText(prettyGson.toJson(session.getLastEvent()));
        } else {
            detailsArea.setText("Waiting for events...");
        }
        detailsArea.setCaretPosition(0);
    }

    private String currentUrl(ObserverSession session) {
        JsonObject lastEvent = session.getLastEvent();
        if (lastEvent != null) {
            String url = stringProperty(lastEvent, "url");
            if (!isBlank(url)) {
                return url;
            }
        }
        return defaultIfBlank(session.getStartUrl(), "-");
    }

    private static String formatState(JsonObject state) {
        if (state == null) {
            return "page (no overlay)";
        }
        String role = stringProperty(state, "role");
        String tag = stringProperty(state, "tag");
        String id = stringProperty(state, "id");
        String ariaLabel = stringProperty(state, "ariaLabel");
        StringBuilder text = new StringBuilder(defaultIfBlank(role, defaultIfBlank(tag, "state")));
        if (!isBlank(id)) {
            text.append(" #").append(id);
        }
        if (!isBlank(ariaLabel)) {
            text.append("  \"").append(ariaLabel).append('"');
        }
        JsonElement locators = state.get("locators");
        if (locators != null && locators.isJsonArray() && !locators.getAsJsonArray().isEmpty()) {
            JsonObject first = locators.getAsJsonArray().get(0).getAsJsonObject();
            String value = stringProperty(first, "value");
            if (!isBlank(value)) {
                text.append("  [").append(value).append(']');
            }
        }
        return text.toString();
    }

    private static String targetOf(JsonObject event) {
        if (event == null) {
            return "-";
        }
        String type = stringProperty(event, "type");
        JsonElement element = event.get("element");
        if (element != null && element.isJsonObject()) {
            JsonObject object = element.getAsJsonObject();
            String tag = stringProperty(object, "tag");
            String id = stringProperty(object, "id");
            String name = stringProperty(object, "name");
            String textContent = stringProperty(object, "text");
            StringBuilder text = new StringBuilder(defaultIfBlank(tag, "element"));
            if (!isBlank(id)) {
                text.append('#').append(id);
            } else if (!isBlank(name)) {
                text.append("[name=").append(name).append(']');
            }
            if (!isBlank(textContent)) {
                text.append(" \"").append(shorten(textContent)).append('"');
            }
            return text.toString();
        }
        if ("snapshot".equals(type)) {
            return "snapshot " + shorten(defaultIfBlank(stringProperty(event, "title"), ""));
        }
        if ("inventory".equals(type)) {
            return "inventory state shell";
        }
        if ("state".equals(type)) {
            JsonElement state = event.get("state");
            return state != null && state.isJsonObject() ? formatState(state.getAsJsonObject())
                    : "(state closed)";
        }
        if ("navigate".equals(type)) {
            return shorten(defaultIfBlank(stringProperty(event, "value"), "navigate"));
        }
        return "-";
    }

    private static String stateCellOf(JsonObject event) {
        JsonElement state = event.get("state");
        if (state != null) {
            return state.isJsonNull() ? "(closed)" : formatState(state.getAsJsonObject());
        }
        JsonElement hint = event.get("stateHint");
        if (hint != null && hint.isJsonObject()) {
            return "hint: " + formatState(hint.getAsJsonObject());
        }
        return "-";
    }

    private static String valueOf(JsonObject event) {
        JsonElement value = event.get("value");
        if (value == null || value.isJsonNull()) {
            JsonElement checked = event.get("checked");
            if (checked != null && !checked.isJsonNull()) {
                return "checked=" + checked.getAsString();
            }
            return "";
        }
        return shorten(value.getAsString());
    }

    private static String sequenceOf(JsonObject event) {
        JsonElement seq = event.get("seq");
        return seq != null && seq.isJsonPrimitive() ? seq.getAsString() : "";
    }

    private static String timeOf(JsonObject event) {
        JsonElement timestamp = event.get("timestamp");
        if (timestamp == null || !timestamp.isJsonPrimitive()) {
            return "";
        }
        try {
            return TIME_FORMAT.format(Instant.ofEpochMilli(timestamp.getAsLong()));
        } catch (RuntimeException e) {
            return "";
        }
    }

    private static String stringProperty(JsonObject object, String property) {
        JsonElement value = object == null ? null : object.get(property);
        return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
    }

    private static String shorten(String value) {
        return value == null ? "" : abbreviate(value, MAX_CELL_TEXT);
    }

    private record ScopeOption(String label, String type) {
        @Override
        public String toString() {
            return label;
        }
    }

    private static final class SessionRenderer extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof ObserverSession session) {
                setText(session.getName() + "  [" + session.getStatus() + "]  "
                        + session.getEventCount());
                if (!isSelected) {
                    setForeground(colorOf(session.getStatus()));
                }
                setToolTipText(shorten(currentUrlOf(session)) + "  |  " + session.getId());
            }
            return this;
        }

        private static String currentUrlOf(ObserverSession session) {
            JsonObject lastEvent = session.getLastEvent();
            if (lastEvent != null) {
                String url = stringProperty(lastEvent, "url");
                if (!isBlank(url)) {
                    return url;
                }
            }
            return defaultIfBlank(session.getStartUrl(), "no URL yet");
        }

        private static Color colorOf(SessionStatus status) {
            return switch (status) {
                case LIVE -> new Color(22, 120, 50);
                case PAUSED -> new Color(190, 100, 0);
                case OFFLINE -> new Color(110, 110, 110);
            };
        }
    }
}
