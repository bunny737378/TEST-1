package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sk5 {
    public final long a;
    public final String b;
    public final sui c;

    public sk5(long j, String str, sui suiVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = suiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk5)) {
            return false;
        }
        sk5 sk5Var = (sk5) obj;
        return this.a == sk5Var.a && e77.i(this.b, sk5Var.b) && this.c.equals(sk5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "FollowRequest(id=", ", requestedAt=", this.b);
        sbJ.append(", user=");
        sbJ.append(this.c);
        sbJ.append(")");
        return sbJ.toString();
    }
}
