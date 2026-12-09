package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iyi implements mh7 {
    public final r2h q;
    public final int t;
    public final agi u;
    public final et5 v;

    public iyi(r2h r2hVar, int i, agi agiVar, et5 et5Var) {
        this.q = r2hVar;
        this.t = i;
        this.u = agiVar;
        this.v = et5Var;
    }

    @Override // defpackage.mh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(g63.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(libVarI.t, g63.g(j));
        return ab9Var.a0(libVarI.q, iMin, np4.q, new i32(this, libVarI, iMin, (byte) 7));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iyi) {
            iyi iyiVar = (iyi) obj;
            if (this.q == iyiVar.q && this.t == iyiVar.t && this.u.equals(iyiVar.u) && e77.i(this.v, iyiVar.v)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.v.hashCode() + ((this.u.hashCode() + bjb.b(this.t, this.q.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.q + ", cursorOffset=" + this.t + ", transformedText=" + this.u + ", textLayoutResultProvider=" + this.v + ")";
    }
}
