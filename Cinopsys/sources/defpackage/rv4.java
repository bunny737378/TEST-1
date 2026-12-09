package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rv4 {
    public final String a;
    public final boolean b;
    public final int c;

    public rv4(int i, String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final int a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv4)) {
            return false;
        }
        rv4 rv4Var = (rv4) obj;
        return e77.i(this.a, rv4Var.a) && this.b == rv4Var.b && this.c == rv4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeMarkOutcome(showBackendId=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", nonce=");
        return bjb.r(sb, this.c, ")");
    }
}
