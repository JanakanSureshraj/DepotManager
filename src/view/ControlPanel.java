/*
 *  complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

/** Holds the buttons the user interacts with to drive the simulation. */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final JButton processNextButton = new JButton("Process Next Customer");
    private final JButton endDayButton = new JButton("End Day");

    /**
     * Creates the panel of buttons that drive the simulation. It must
     * contain at least a "Process Next Customer" button, which asks the
     * controller to process the next customer and shows the result in the
     * processing panel, and an "End Day" button, which asks the controller to
     * write the end-of-day report and log file and tells the user (with a
     * dialog) whether this succeeded. Use anonymous ActionListener classes,
     * not lambdas.
     *
     * @param controller      the controller that performs the actions
     * @param processingPanel the panel in which to show each processing result
     */
    public ControlPanel(DepotController controller, ProcessingPanel processingPanel) {
        if (controller == null || processingPanel == null) {
            throw new IllegalArgumentException("Controller and processing panel must not be null");
        }

        setLayout(new FlowLayout(FlowLayout.CENTER, 12, 8));
        processNextButton.setToolTipText("Process the next customer in the queue");
        endDayButton.setToolTipText("Write the end-of-day report and event log");
        add(processNextButton);
        add(endDayButton);

        processNextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                processingPanel.showResult(controller.processNextCustomer());
            }
        });

        endDayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                String reportPath = "end_of_day_report.txt";
                String logPath = "depot_log.txt";
                try {
                    controller.endDay(reportPath, logPath);
                    JOptionPane.showMessageDialog(ControlPanel.this,
                            "Report and log saved to:\n" + reportPath + "\n" + logPath,
                            "End of Day Complete", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException exception) {
                    JOptionPane.showMessageDialog(ControlPanel.this,
                            "Could not write the end-of-day files:\n" + exception.getMessage(),
                            "End of Day Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
