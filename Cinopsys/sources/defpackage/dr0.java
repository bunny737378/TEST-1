package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dr0 extends jgd {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public dr0(long j, String str, String str2, String str3, String str4) {
        if (str == null) {
            vbd.s("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            vbd.s("Null parameterKey");
            throw null;
        }
        this.c = str2;
        if (str3 == null) {
            vbd.s("Null parameterValue");
            throw null;
        }
        this.d = str3;
        if (str4 == null) {
            vbd.s("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jgd) {
            dr0 dr0Var = (dr0) ((jgd) obj);
            if (this.b.equals(dr0Var.b) && this.c.equals(dr0Var.c) && this.d.equals(dr0Var.d) && this.e.equals(dr0Var.e) && this.f == dr0Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return cg5.q(sb, this.f, "}");
    }
}
