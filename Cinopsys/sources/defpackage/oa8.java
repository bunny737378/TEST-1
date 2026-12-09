package defpackage;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.chrono.ChronoLocalDateTime;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class oa8 implements Comparable<oa8>, Serializable {
    public static final ma8 Companion = new ma8();
    public final LocalDateTime q;

    static {
        LocalDateTime localDateTime = LocalDateTime.MIN;
        localDateTime.getClass();
        new oa8(localDateTime);
        LocalDateTime localDateTime2 = LocalDateTime.MAX;
        localDateTime2.getClass();
        new oa8(localDateTime2);
    }

    public oa8(int i, int i2, int i3, int i4, int i5) {
        try {
            LocalDateTime localDateTimeOf = LocalDateTime.of(i, i2, i3, i4, i5, 0, 0);
            localDateTimeOf.getClass();
            this.q = localDateTimeOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final ea8 a() {
        LocalDate localDate = this.q.m();
        localDate.getClass();
        return new ea8(localDate);
    }

    @Override // java.lang.Comparable
    public final int compareTo(oa8 oa8Var) {
        oa8 oa8Var2 = oa8Var;
        oa8Var2.getClass();
        return this.q.compareTo((ChronoLocalDateTime<?>) oa8Var2.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oa8) {
            return e77.i(this.q, ((oa8) obj).q);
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

    public oa8(ea8 ea8Var, bd8 bd8Var) {
        LocalDateTime localDateTimeOf = LocalDateTime.of(ea8Var.q, bd8Var.a());
        localDateTimeOf.getClass();
        this.q = localDateTimeOf;
    }

    public oa8(LocalDateTime localDateTime) {
        localDateTime.getClass();
        this.q = localDateTime;
    }
}
