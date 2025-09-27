public class SparseMatris {
    private SingleLinkedList rowList;
    private SingleLinkedList colList;
    private SingleLinkedList valueList;

    public SparseMatris() {
        rowList = new SingleLinkedList();
        colList = new SingleLinkedList();
        valueList = new SingleLinkedList();
    }

    public void addElement(int row, int col, Object value) {
        rowList.addElement(row);
        colList.addElement(col);
        valueList.addElement(value);
    }

    public Object getValue(int row, int col) {
        int size = rowList.size();
        for (int i = 0; i < size; i++) {
            if ((int) rowList.getValue(i) == row && (int) colList.getValue(i) == col) {
                return valueList.getValue(i);
            }
        }
        return 0; // sıfır olmayan değer yoksa
    }

    public void display() {
        int size = valueList.size();
        for (int i = 0; i < size; i++) {
            System.out.println("Row: " + rowList.getValue(i) +
                    ", Col: " + colList.getValue(i) +
                    ", Value: " + valueList.getValue(i));
        }
    }

    public void removeObject(int row, int col) {
        int size = rowList.size();
        for (int i = 0; i < size; i++) {
            if ((int) rowList.getValue(i) == row && (int) colList.getValue(i) == col) {
                rowList.removeElement(i);
                colList.removeElement(i);
                valueList.removeElement(i);
                return; // sadece ilk eşleşen elemanı sil
            }
        }
    }

    public SingleLinkedList getRowList() {
        return rowList;
    }

    public void setRowList(SingleLinkedList rowList) {
        this.rowList = rowList;
    }

    public SingleLinkedList getColList() {
        return colList;
    }

    public void setColList(SingleLinkedList colList) {
        this.colList = colList;
    }

}
