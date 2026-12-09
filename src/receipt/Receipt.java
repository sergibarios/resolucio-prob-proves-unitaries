package receipt;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private BigDecimal total;
    private boolean closed;

    private static class Line {
        private final BigDecimal pricePerUnit;
        private final int numUnits;

        public Line(BigDecimal pricePerUnit, int numUnits) {
            this.pricePerUnit = pricePerUnit;
            this.numUnits = numUnits;
        }

        public BigDecimal getPricePerUnit() {
            return pricePerUnit;
        }

        public int getNumUnits() {
            return numUnits;
        }
    }

    private List<Line> receipt;


    public Receipt(){
        total = BigDecimal.valueOf(0.0);
        receipt = new ArrayList<>();
        closed = false;
    }

    public void closeReceipt(){
        closed = true;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits)
        throws IsClosedException {
        if(closed) throw new IsClosedException("Cannot add line due to closed receipt");
        receipt.add(new Line(pricePerUnit, numUnits));
        BigDecimal subtotal = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
        total = total.add(subtotal);

    }

    public void addTaxes(BigDecimal percent)
        throws IsClosedException {
        if(closed) throw new IsClosedException("Cannot add line due to closed receipt");
        BigDecimal taxes = total.multiply(percent);
        total = total.add(taxes);
    }

    public BigDecimal getTotal(){
        return total;
    }
}
