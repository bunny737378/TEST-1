package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mxc {
    public final v2 a;
    public final vtc b;
    public final cn c;
    public final boolean d;
    public final int e;
    public final rxc f;

    public mxc(v2 v2Var, vtc vtcVar, cn cnVar, boolean z, int i, rxc rxcVar) {
        v2Var.getClass();
        rxcVar.getClass();
        this.a = v2Var;
        this.b = vtcVar;
        this.c = cnVar;
        this.d = z;
        this.e = i;
        this.f = rxcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mxc)) {
            return false;
        }
        mxc mxcVar = (mxc) obj;
        return this.a.equals(mxcVar.a) && this.b == mxcVar.b && e77.i(this.c, mxcVar.c) && this.d == mxcVar.d && this.e == mxcVar.e && this.f == mxcVar.f;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cn cnVar = this.c;
        return this.f.hashCode() + bjb.b(this.e, tb2.d((iHashCode + (cnVar == null ? 0 : cnVar.hashCode())) * 31, 31, this.d), 31);
    }

    public final String toString() {
        return "RatingsSheetModel(points=" + this.a + ", source=" + this.b + ", alternate=" + this.c + ", gridAvailable=" + this.d + ", seasonCount=" + this.e + ", view=" + this.f + ")";
    }
}
