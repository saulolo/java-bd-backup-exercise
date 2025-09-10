package org.educatiom;

import org.educatiom.view.BackupRestoreView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(BackupRestoreView::new);

    }
}