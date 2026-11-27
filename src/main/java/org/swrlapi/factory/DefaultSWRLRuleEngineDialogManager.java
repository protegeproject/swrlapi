package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.swrlapi.ui.dialog.ExtensionFilter;
import org.swrlapi.ui.dialog.SWRLRuleEditorDialog;
import org.swrlapi.ui.dialog.SWRLRuleEngineDialogManager;
import org.swrlapi.ui.model.SWRLRuleEngineModel;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DefaultSWRLRuleEngineDialogManager implements SWRLRuleEngineDialogManager
{
  private final @NonNull SWRLRuleEngineModel swrlRuleEngineModel;
  private @MonotonicNonNull SWRLRuleEditorDialog swrlRuleEditorDialog;
  private @Nullable File lastDirectory = null;

  // The dialog retains its manager for event callbacks after construction and initialization.
  @SuppressWarnings("nullness:argument")
  public DefaultSWRLRuleEngineDialogManager(@NonNull SWRLRuleEngineModel swrlRuleEngineModel)
  {
    this.swrlRuleEngineModel = swrlRuleEngineModel;
    this.swrlRuleEditorDialog = new SWRLRuleEditorDialog(swrlRuleEngineModel, this);
    this.swrlRuleEditorDialog.initialize();
  }

  @Override public @NonNull JDialog getSWRLRuleEditorDialog(@NonNull Component parent)
  {
    createSWRLRuleEditorDialogIfNecessary();
    this.swrlRuleEditorDialog.setLocationRelativeTo(parent);
    this.swrlRuleEditorDialog.setCreateMode();

    return this.swrlRuleEditorDialog;
  }

  @Override public @NonNull JDialog getSWRLRuleEditorDialog(@NonNull Component parent, @NonNull String ruleName,
    @NonNull String ruleText, @NonNull String comment)
  {
    createSWRLRuleEditorDialogIfNecessary();
    this.swrlRuleEditorDialog.setLocationRelativeTo(parent);
    this.swrlRuleEditorDialog.setEditMode(ruleName, ruleText, comment);

    return this.swrlRuleEditorDialog;
  }

  @Override public int showConfirmCancelDialog(@NonNull Component parent, @NonNull String message,
    @NonNull String title)
  {
    return JOptionPane.showConfirmDialog(parent, message, title, JOptionPane.YES_NO_CANCEL_OPTION);
  }

  @Override public boolean showConfirmDialog(@NonNull Component parent, @NonNull String message, @NonNull String title)
  {
    return JOptionPane.showConfirmDialog(parent, message, title, JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
  }

  @Override public void showErrorMessageDialog(@NonNull Component parent, @NonNull String message,
    @NonNull String title)
  {
    JOptionPane.showMessageDialog(parent, message, title, JOptionPane.ERROR_MESSAGE);
  }

  @Override public String showInputDialog(@NonNull Component parent, @NonNull String message,
    @NonNull String initialValue)
  {
    if (initialValue == null) {
      initialValue = "";
    }
    return JOptionPane.showInputDialog(parent, message, initialValue);
  }

  @Override public void showMessageDialog(@NonNull Component parent, @NonNull String message, @NonNull String title)
  {
    JOptionPane.showMessageDialog(parent, message, title, JOptionPane.INFORMATION_MESSAGE);
  }

  @Override public @NonNull JFileChooser createFileChooser(@NonNull String title, @NonNull String fileDescription,
    @Nullable String fileExtension)
  {
    JFileChooser chooser = new JFileChooser(this.lastDirectory)
    {
      private static final long serialVersionUID = 1L;

      @Override public int showDialog(@Nullable Component c, @Nullable String s)
      {
        int rval = super.showDialog(c, s);
        if (rval == APPROVE_OPTION) {
          DefaultSWRLRuleEngineDialogManager.this.lastDirectory = getCurrentDirectory();
        }
        return rval;
      }
    };
    chooser.setDialogTitle(title);

    if (fileExtension == null) {
      chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    } else if (fileExtension.length() > 0) {
      chooser.setFileFilter(new ExtensionFilter(fileExtension, fileDescription));
    }
    return chooser;
  }

  @Override public @NonNull JFileChooser createSaveFileChooser(@NonNull String title, @NonNull String fileDescription,
    @Nullable String fileExtension, final boolean overwrite)
  {
    JFileChooser chooser = new JFileChooser(this.lastDirectory)
    {
      private static final long serialVersionUID = 1L;

      @Override public int showDialog(@Nullable Component c, @Nullable String s)
      {
        int rval = super.showDialog(c, s);
        if (rval == APPROVE_OPTION) {
          DefaultSWRLRuleEngineDialogManager.this.lastDirectory = getCurrentDirectory();
        }
        return rval;
      }

      @Override public void approveSelection()
      {
        if (!overwrite) {
          return;
        }

        File f = getSelectedFile();

        if (f != null && f.exists()) {
          String msg = "The file '" + f.getName() + "' already exists!\nDo you want to replace it?";
          String title = getDialogTitle();
          int option = JOptionPane
            .showConfirmDialog(this, msg, title, JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
          if (option == JOptionPane.NO_OPTION) {
            return;
          }
        }
        super.approveSelection();
      }
    };

    chooser.setDialogType(JFileChooser.SAVE_DIALOG);
    chooser.setDialogTitle(title);

    if (fileExtension != null) {
      chooser.setFileFilter(new ExtensionFilter(fileExtension, fileDescription));
    }
    return chooser;
  }

  @EnsuresNonNull("swrlRuleEditorDialog")
  private void createSWRLRuleEditorDialogIfNecessary()
  {
    if (this.swrlRuleEditorDialog == null) {
      this.swrlRuleEditorDialog = new SWRLRuleEditorDialog(swrlRuleEngineModel, this);
      this.swrlRuleEditorDialog.initialize();
    }
  }
}
