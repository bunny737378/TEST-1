package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class cpk implements dsk {
    public final Double q;

    public cpk(Double d) {
        if (d == null) {
            this.q = Double.valueOf(Double.NaN);
        } else {
            this.q = d;
        }
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        Double d = this.q;
        boolean z = false;
        if (!Double.isNaN(d.doubleValue()) && d.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return null;
    }

    @Override // defpackage.dsk
    public final Double e() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cpk) {
            return this.q.equals(((cpk) obj).q);
        }
        return false;
    }

    @Override // defpackage.dsk
    public final String f() {
        Double d = this.q;
        if (Double.isNaN(d.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d.doubleValue())) {
            return d.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        return (i >= 0 ? i >= 21 : i <= -7) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new lsk(f());
        }
        throw new IllegalArgumentException(f() + "." + str + " is not a function.");
    }

    @Override // defpackage.dsk
    public final dsk p() {
        return new cpk(this.q);
    }

    public final String toString() {
        return f();
    }
}
