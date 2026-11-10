package com.fineui.java.examples.chart.pie;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/label-align")
public class LabelAlign extends PageBase {
    Chart ChartPieLabelAlignNone;
    Chart ChartPieLabelAlignLine;
    Chart ChartPieLabelAlignEdge;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = List.of(
                    Map.of("category", "Apples", "value", 70),
                    Map.of("category", "Strawberries", "value", 68),
                    Map.of("category", "Bananas", "value", 48),
                    Map.of("category", "Oranges", "value", 40),
                    Map.of("category", "Pears", "value", 32),
                    Map.of("category", "Pineapples", "value", 27),
                    Map.of("category", "Grapes", "value", 18)
            );
            ChartPieLabelAlignNone.setDataSource(rows);
            ChartPieLabelAlignNone.dataBind();
            ChartPieLabelAlignLine.setDataSource(rows);
            ChartPieLabelAlignLine.dataBind();
            ChartPieLabelAlignEdge.setDataSource(rows);
            ChartPieLabelAlignEdge.dataBind();
        }
    }
}
