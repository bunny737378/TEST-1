package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tm9 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public tm9(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm9)) {
            return false;
        }
        tm9 tm9Var = (tm9) obj;
        return this.a == tm9Var.a && e77.i(this.b, tm9Var.b) && this.c == tm9Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorFlagRow(isMovie=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", confirmed=");
        return lra.r(sb, this.c, ")");
    }
}
