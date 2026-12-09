package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iu7 {
    public final v2 a;
    public final boolean b;
    public final String c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public iu7(v2 v2Var, boolean z, String str, int i, boolean z2, boolean z3) {
        v2Var.getClass();
        this.a = v2Var;
        this.b = z;
        this.c = str;
        this.d = i;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu7)) {
            return false;
        }
        iu7 iu7Var = (iu7) obj;
        return this.a.equals(iu7Var.a) && this.b == iu7Var.b && this.c.equals(iu7Var.c) && this.d == iu7Var.d && this.e == iu7Var.e && this.f == iu7Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + tb2.d(bjb.b(this.d, bjb.e(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LimitsNudgeState(limitStatuses=");
        sb.append(this.a);
        sb.append(", isVisible=");
        sb.append(this.b);
        sb.append(", severityHash=");
        cg5.w(this.d, this.c, ", approachingCount=", ", hasReachedLimit=", sb);
        return lra.s(sb, this.e, ", isVip=", this.f, ")");
    }
}
