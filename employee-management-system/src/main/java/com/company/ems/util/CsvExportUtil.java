package com.company.ems.util;

import com.company.ems.dto.response.EmployeeResponseDto;

import java.util.List;

public class CsvExportUtil {

    private CsvExportUtil() {}

    public static String toCsv(List<EmployeeResponseDto> employees) {
        StringBuilder sb = new StringBuilder();
        sb.append("id,employeeId,firstName,lastName,email,phone,department,designation,salary,hireDate,isActive\n");

        for (EmployeeResponseDto e : employees) {
            sb.append(safe(e.getId())).append(",")
              .append(safe(e.getEmployeeId())).append(",")
              .append(safe(e.getFirstName())).append(",")
              .append(safe(e.getLastName())).append(",")
              .append(safe(e.getEmail())).append(",")
              .append(safe(e.getPhone())).append(",")
              .append(safe(e.getDepartment())).append(",")
              .append(safe(e.getDesignation())).append(",")
              .append(safe(e.getSalary())).append(",")
              .append(safe(e.getHireDate())).append(",")
              .append(safe(e.getIsActive()))
              .append("\n");
        }
        return sb.toString();
    }

    private static String safe(Object value) {
        if (value == null) return "";
        String s = value.toString().replace("\"", "\"\"");
        if (s.contains(",") || s.contains("\n")) {
            return "\"" + s + "\"";
        }
        return s;
    }
}
