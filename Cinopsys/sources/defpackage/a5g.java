package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a5g implements oqe {
    public final short q;

    /* JADX WARN: Type inference failed for: r0v0, types: [int, short] */
    public a5g(long j) {
        this.q = (int) j;
        if (j >= 0) {
            return;
        }
        ds.g(bjb.k(j, "stopTimeout(", " ms) cannot be negative"));
        throw null;
    }

    @Override // defpackage.oqe
    public final rg5 c(ueg uegVar) {
        return leg.a0(new kh5(di5.b(uegVar, new z4g(this, null)), new tse(2, null, (byte) 10), (byte) 1));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a5g) && ((long) this.q) == ((long) ((a5g) obj).q);
    }

    public final int hashCode() {
        return (Long.hashCode(this.q) * 31) - Integer.MIN_VALUE;
    }

    public final String toString() {
        pw7 pw7Var = new pw7(2);
        long j = this.q;
        if (j > 0) {
            pw7Var.add("stopTimeout=" + j + "ms");
        }
        return tb2.p(new StringBuilder("SharingStarted.WhileSubscribed("), ql2.R0(bn1.n(pw7Var), null, null, null, null, 63), ')');
    }
}
