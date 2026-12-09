package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dn9 {
    public final boolean a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final boolean f;

    public dn9(int i, int i2, String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = str2;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn9)) {
            return false;
        }
        dn9 dn9Var = (dn9) obj;
        return this.a == dn9Var.a && e77.i(this.b, dn9Var.b) && this.c == dn9Var.c && this.d == dn9Var.d && e77.i(this.e, dn9Var.e) && this.f == dn9Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + bjb.e(bjb.b(this.d, bjb.b(this.c, bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorNoteRow(isMovie=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", seasonNumber=");
        lra.B(sb, this.c, ", episodeNumber=", this.d, ", text=");
        sb.append(this.e);
        sb.append(", confirmed=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
