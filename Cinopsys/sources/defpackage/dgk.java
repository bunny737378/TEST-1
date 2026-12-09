package defpackage;

import j$.time.DateTimeException;
import j$.time.Month;
import j$.time.YearMonth;
import j$.time.format.DateTimeFormatter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class dgk implements Comparable<dgk>, Serializable {
    public static final cgk Companion = new cgk();
    public final YearMonth q;

    public dgk(int i, zr9 zr9Var) {
        zr9Var.getClass();
        try {
            Month monthOf = Month.of(ck7.D(zr9Var));
            monthOf.getClass();
            YearMonth yearMonthOf = YearMonth.of(i, monthOf);
            yearMonthOf.getClass();
            this.q = yearMonthOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(dgk dgkVar) {
        dgkVar.getClass();
        return this.q.compareTo(dgkVar.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dgk) {
            return e77.i(this.q, ((dgk) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        String str = ((DateTimeFormatter) lgk.a.getValue()).format(this.q);
        str.getClass();
        return str;
    }

    public dgk(int i, int i2) {
        try {
            YearMonth yearMonthOf = YearMonth.of(i, i2);
            yearMonthOf.getClass();
            this.q = yearMonthOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public dgk(YearMonth yearMonth) {
        yearMonth.getClass();
        this.q = yearMonth;
    }
}
