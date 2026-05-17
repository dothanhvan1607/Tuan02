package com.designpattern.factory;

public interface DocumentExporter {
    void export(String fileName, String content);
    String getFileExtension();
}

class PdfExporter implements DocumentExporter {
    @Override
    public void export(String fileName, String content) {
        System.out.println("[PdfExporter] Xuất file: " + fileName + ".pdf");
        System.out.println("[PdfExporter] Nội dung: " + content);
        System.out.println("[PdfExporter] ✓ Xuất PDF thành công");
    }

    @Override
    public String getFileExtension() {
        return "pdf";
    }
}

class ExcelExporter implements DocumentExporter {
    @Override
    public void export(String fileName, String content) {
        System.out.println("[ExcelExporter] Xuất file: " + fileName + ".xlsx");
        System.out.println("[ExcelExporter] Dữ liệu (tabular): " + content);
        System.out.println("[ExcelExporter] ✓ Xuất Excel thành công");
    }

    @Override
    public String getFileExtension() {
        return "xlsx";
    }
}

class WordExporter implements DocumentExporter {
    @Override
    public void export(String fileName, String content) {
        System.out.println("[WordExporter] Xuất file: " + fileName + ".docx");
        System.out.println("[WordExporter] Văn bản: " + content);
        System.out.println("[WordExporter] ✓ Xuất Word thành công");
    }

    @Override
    public String getFileExtension() {
        return "docx";
    }
}

public class DocumentExporterFactory {
    public static DocumentExporter createExporter(String type) {
        switch (type.toLowerCase()) {
            case "pdf":
                return new PdfExporter();
            case "excel":
                return new ExcelExporter();
            case "word":
                return new WordExporter();
            default:
                throw new IllegalArgumentException("Loại file không hỗ trợ: " + type);
        }
    }
}
