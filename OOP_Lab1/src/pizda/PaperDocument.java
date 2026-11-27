package pizda;

public class PaperDocument {
    private String title;
    private int pageCount;
    private String paperFormat;

    public PaperDocument(String title, int pageCount, String paperFormat) {
        this.title = title;
        this.pageCount = pageCount;
        this.paperFormat = paperFormat;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public int getPageCount() {
        return pageCount;
    }
    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public String getPaperFormat() {
        return paperFormat;
    }
    public void setPaperFormat(String paperFormat) {
        this.paperFormat = paperFormat;
    }
    @Override
    public String toString() {
        return "Документ: " + title + " страниц: " + pageCount + " формат: " + paperFormat;

    }

    public void printCopies(int copies) {
        System.out.println("Печатается " + copies + " экз. документа " + title + " (" + (pageCount * copies) + " листов)");
    }

    public int countSheetsDuplex() {
        int sheets = pageCount / 2;
        if (pageCount % 2 != 0) {
            sheets = sheets + 1;
        }
        return sheets;
    }
}
