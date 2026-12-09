package defpackage;

import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.Month;
import j$.time.chrono.ChronoLocalDate;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ea8 implements Comparable<ea8>, Serializable {
    public static final ca8 Companion = new ca8();
    public static final ea8 t;
    public static final ea8 u;
    public final LocalDate q;

    static {
        LocalDate localDate = LocalDate.MIN;
        localDate.getClass();
        t = new ea8(localDate);
        LocalDate localDate2 = LocalDate.MAX;
        localDate2.getClass();
        u = new ea8(localDate2);
    }

    public ea8(int i, int i2, int i3) {
        try {
            LocalDate localDateOf = LocalDate.of(i, i2, i3);
            localDateOf.getClass();
            this.q = localDateOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ea8 ea8Var) {
        ea8Var.getClass();
        return this.q.compareTo((ChronoLocalDate) ea8Var.q);
    }

    public final pu3 b() {
        DayOfWeek dayOfWeek = this.q.getDayOfWeek();
        dayOfWeek.getClass();
        return (pu3) pu3.t.get(dayOfWeek.getValue() - 1);
    }

    public final zr9 c() {
        Month month = this.q.getMonth();
        month.getClass();
        return ez1.Y(month);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ea8) {
            return e77.i(this.q, ((ea8) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        String string = this.q.toString();
        string.getClass();
        return string;
    }

    public ea8(LocalDate localDate) {
        localDate.getClass();
        this.q = localDate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ea8(int i, zr9 zr9Var) {
        this(i, ck7.D(zr9Var), 1);
        zr9Var.getClass();
    }
}
