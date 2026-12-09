package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yp0 extends pf3 {
    public final zp0 a;
    public final String b;
    public final String c;
    public final long d;

    public yp0(zp0 zp0Var, String str, String str2, long j) {
        this.a = zp0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pf3)) {
            return false;
        }
        yp0 yp0Var = (yp0) ((pf3) obj);
        return this.a.equals(yp0Var.a) && this.b.equals(yp0Var.b) && this.c.equals(yp0Var.c) && this.d == yp0Var.d;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.a);
        sb.append(", parameterKey=");
        sb.append(this.b);
        sb.append(", parameterValue=");
        sb.append(this.c);
        sb.append(", templateVersion=");
        return cg5.q(sb, this.d, "}");
    }
}
