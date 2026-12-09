package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cl6 implements mh7 {
    public final r2h q;
    public final int t;
    public final agi u;
    public final et5 v;

    public cl6(r2h r2hVar, int i, agi agiVar, et5 et5Var) {
        this.q = r2hVar;
        this.t = i;
        this.u = agiVar;
        this.v = et5Var;
    }

    @Override // defpackage.mh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        long j2;
        if (sa9Var.D(g63.g(j)) < g63.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = g63.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        lib libVarI = sa9Var.I(j);
        int iMin = Math.min(libVarI.q, g63.h(j2));
        return ab9Var.a0(iMin, libVarI.t, np4.q, new w6(this, ab9Var, libVarI, iMin, (byte) 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cl6) {
            cl6 cl6Var = (cl6) obj;
            if (this.q == cl6Var.q && this.t == cl6Var.t && this.u.equals(cl6Var.u) && e77.i(this.v, cl6Var.v)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.v.hashCode() + ((this.u.hashCode() + bjb.b(this.t, this.q.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.q + ", cursorOffset=" + this.t + ", transformedText=" + this.u + ", textLayoutResultProvider=" + this.v + ")";
    }
}
