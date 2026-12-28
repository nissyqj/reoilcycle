package com.reoilcycle.model;

import java.sql.SQLException;
import java.util.Map;

public interface StatsProvider {
    Map<String, String> load() throws SQLException;
}