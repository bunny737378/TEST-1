package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cqc {
    public static final cqc d = new cqc(0, dvf.t, false);
    public final int a;
    public final v2 b;
    public final boolean c;

    public cqc(int i, v2 v2Var, boolean z) {
        v2Var.getClass();
        this.a = i;
        this.b = v2Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqc)) {
            return false;
        }
        cqc cqcVar = (cqc) obj;
        return this.a == cqcVar.a && e77.i(this.b, cqcVar.b) && this.c == cqcVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ee6.e(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RailState(earnedCount=");
        sb.append(this.a);
        sb.append(", tiles=");
        sb.append(this.b);
        sb.append(", counted=");
        return lra.r(sb, this.c, ")");
    }
}
