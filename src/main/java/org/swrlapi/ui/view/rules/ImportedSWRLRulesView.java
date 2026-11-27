package org.swrlapi.ui.view.rules;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.swrlapi.core.SWRLAPIRule;
import org.swrlapi.core.SWRLRuleEngine;
import org.swrlapi.core.SWRLRuleRenderer;
import org.swrlapi.ui.model.SWRLRuleEngineModel;
import org.swrlapi.ui.view.SWRLAPIView;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.Set;

public class ImportedSWRLRulesView extends JPanel implements SWRLAPIView
{
  private static final long serialVersionUID = 1L;

  private final @NonNull SWRLRuleEngineModel swrlRuleEngineModel;
  private final @NonNull SWRLRulesTableModel swrlRulesTableModel;
  private final @NonNull JTable swrlRulesTable;

  public ImportedSWRLRulesView(@NonNull SWRLRuleEngineModel ruleEngineModel)
  {
    this.swrlRuleEngineModel = ruleEngineModel;
    this.swrlRulesTableModel = new SWRLRulesTableModel();
    this.swrlRulesTable = new JTable(this.swrlRulesTableModel);
  }

  @Override public void initialize()
  {
    JScrollPane scrollPane = new JScrollPane(swrlRulesTable);
    JViewport viewPort = scrollPane.getViewport();
    setLayout(new BorderLayout());
    viewPort.setBackground(swrlRulesTable.getBackground());
    add(BorderLayout.CENTER, scrollPane);
  }

  @Override
  public void validate()
  {
    this.swrlRulesTableModel.fireTableDataChanged();
    super.validate();
  }

  @Override
  public void update()
  {
    validate();
  }

  private @NonNull SWRLRuleEngine getSWRLRuleEngine()
  {
    return this.swrlRuleEngineModel.getSWRLRuleEngine();
  }

  private @NonNull SWRLRuleRenderer createSWRLRuleRenderer()
  {
    return this.swrlRuleEngineModel.createSWRLRuleRenderer();
  }

  private class SWRLRulesTableModel extends AbstractTableModel
  {
    private static final long serialVersionUID = 1L;

    @Override
    public int getRowCount()
    {
      return ImportedSWRLRulesView.this.getSWRLRuleEngine().getNumberOfImportedSWRLRules();
    }

    @Override
    public int getColumnCount()
    {
      return 1;
    }

    @Override public
    @NonNull Object getValueAt(int row, int column)
    {
      if (row < 0 || row >= getRowCount())
        return "<OUT OF BOUNDS>";
      else {
        Set<@NonNull SWRLAPIRule> swrlRules = ImportedSWRLRulesView.this.getSWRLRuleEngine().getSWRLRules();
        SWRLAPIRule[] swrlRuleArray = swrlRules.toArray(new SWRLAPIRule[0]);
        SWRLAPIRule swrlRule = swrlRuleArray[row];
        return swrlRule.accept(ImportedSWRLRulesView.this.createSWRLRuleRenderer());
      }
    }
  }
}
