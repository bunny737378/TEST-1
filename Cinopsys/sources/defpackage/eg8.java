package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class eg8 implements Iterable, zc7 {
    public final long q;
    public final long t;

    public eg8(long j, long j2) {
        this.q = j;
        if (j < j2) {
            j2 -= 0 < 0 ? 1L : 0L;
        }
        this.t = j2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof eg8)) {
            return false;
        }
        if (isEmpty() && ((eg8) obj).isEmpty()) {
            return true;
        }
        eg8 eg8Var = (eg8) obj;
        return this.q == eg8Var.q && this.t == eg8Var.t;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return ((Long.hashCode(this.t) + (Long.hashCode(this.q) * 31)) * 31) + 1;
    }

    public boolean isEmpty() {
        return this.q > this.t;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fg8(this.q, this.t);
    }

    public String toString() {
        return this.q + ".." + this.t + " step 1";
    }
}
