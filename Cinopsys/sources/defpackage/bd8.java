package defpackage;

import j$.time.DateTimeException;
import j$.time.LocalTime;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class bd8 implements Comparable<bd8>, Serializable {
    public static final ad8 Companion = new ad8();
    public final LocalTime q;

    static {
        LocalTime localTime = LocalTime.MIN;
        localTime.getClass();
        new bd8(localTime);
        LocalTime localTime2 = LocalTime.MAX;
        localTime2.getClass();
        new bd8(localTime2);
    }

    public bd8(int i, int i2, int i3, int i4) {
        try {
            LocalTime localTimeOf = LocalTime.of(i, i2, i3, i4);
            localTimeOf.getClass();
            this.q = localTimeOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final LocalTime a() {
        return this.q;
    }

    @Override // java.lang.Comparable
    public final int compareTo(bd8 bd8Var) {
        bd8 bd8Var2 = bd8Var;
        bd8Var2.getClass();
        return this.q.compareTo(bd8Var2.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bd8) {
            return e77.i(this.q, ((bd8) obj).q);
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

    public bd8(LocalTime localTime) {
        localTime.getClass();
        this.q = localTime;
    }
}
