package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class fwi implements Comparable, Serializable {
    public static final fwi u = new fwi(0, 0);
    public final long q;
    public final long t;

    public fwi(long j, long j2) {
        this.q = j;
        this.t = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fwi fwiVar = (fwi) obj;
        fwiVar.getClass();
        long j = fwiVar.q;
        long j2 = this.q;
        return j2 != j ? Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE) : Long.compare(this.t ^ Long.MIN_VALUE, fwiVar.t ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwi)) {
            return false;
        }
        fwi fwiVar = (fwi) obj;
        return this.q == fwiVar.q && this.t == fwiVar.t;
    }

    public final int hashCode() {
        return Long.hashCode(this.q ^ this.t);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        bn1.D(this.q, bArr, 0, 0, 4);
        bArr[8] = 45;
        bn1.D(this.q, bArr, 9, 4, 6);
        bArr[13] = 45;
        bn1.D(this.q, bArr, 14, 6, 8);
        bArr[18] = 45;
        bn1.D(this.t, bArr, 19, 0, 2);
        bArr[23] = 45;
        bn1.D(this.t, bArr, 24, 2, 8);
        return edg.t0(bArr);
    }
}
