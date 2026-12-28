package com.reoilcycle.model;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface ReportGenerator {
    void generate(List<MonthlySummary> summaries, File file) throws IOException;
}