package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gg8 extends eg8 {
    public gg8(long j, long j2) {
        super(j, j2);
    }

    public final Comparable b() {
        return Long.valueOf(this.t);
    }

    public final Comparable d() {
        return Long.valueOf(this.q);
    }

    @Override // defpackage.eg8
    public final boolean equals(Object obj) {
        if (!(obj instanceof gg8)) {
            return false;
        }
        if (isEmpty() && ((gg8) obj).isEmpty()) {
            return true;
        }
        gg8 gg8Var = (gg8) obj;
        return this.q == gg8Var.q && this.t == gg8Var.t;
    }

    @Override // defpackage.eg8
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.t) + (Long.hashCode(this.q) * 31);
    }

    @Override // defpackage.eg8
    public final boolean isEmpty() {
        return this.q > this.t;
    }

    @Override // defpackage.eg8
    public final String toString() {
        return this.q + ".." + this.t;
    }
}
