package com.designpattern.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        System.out.println("=== FACTORY PATTERN DEMO ===\n");

        System.out.println("1. Xuất PDF:");
        DocumentExporter pdfExporter = DocumentExporterFactory.createExporter("pdf");
        pdfExporter.export("report", "Báo cáo quý 1");

        System.out.println("\n2. Xuất Excel:");
        DocumentExporter excelExporter = DocumentExporterFactory.createExporter("excel");
        excelExporter.export("data", "Bảng tính doanh số");

        System.out.println("\n3. Xuất Word:");
        DocumentExporter wordExporter = DocumentExporterFactory.createExporter("word");
        wordExporter.export("document", "Tài liệu marketing");

        System.out.println("\n4. Thử loại không hỗ trợ:");
        try {
            DocumentExporter unsupported = DocumentExporterFactory.createExporter("txt");
        } catch (IllegalArgumentException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }
}
