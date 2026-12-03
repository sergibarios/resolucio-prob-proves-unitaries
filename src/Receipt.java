import exceptions.IsClosedException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private record Line(BigDecimal pricePerUnit, int numUnits) {
        BigDecimal subtotal() {
            return pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
        }
    }

    private final List<Line> lines = new ArrayList<>();
    private BigDecimal taxAmount = BigDecimal.ZERO;
    private boolean closed = false;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("The receipt is already closed.");
        }
        lines.add(new Line(pricePerUnit, numUnits));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("The receipt is already closed.");
        }
        BigDecimal subtotal = getSubtotal();
        this.taxAmount = subtotal
                .multiply(percent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        this.closed = true;
    }

    public BigDecimal getTotal() {
        return getSubtotal().add(taxAmount);
    }

    private BigDecimal getSubtotal() {
        return lines.stream()
                .map(Line::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}