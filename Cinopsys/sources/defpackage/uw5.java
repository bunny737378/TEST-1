package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uw5 {
    public final long a;
    public final String b;
    public final int c;
    public final int d;
    public final euh e;
    public final String f;

    public uw5(long j, String str, int i, int i2, euh euhVar, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = euhVar;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw5)) {
            return false;
        }
        uw5 uw5Var = (uw5) obj;
        return this.a == uw5Var.a && e77.i(this.b, uw5Var.b) && this.c == uw5Var.c && this.d == uw5Var.d && this.e.equals(uw5Var.e) && e77.i(this.f, uw5Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + bjb.b(this.d, bjb.b(this.c, bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "GifItem(id=", ", previewUrl=", this.b);
        lra.C(sbJ, ", previewWidth=", this.c, ", previewHeight=", this.d);
        sbJ.append(", gif=");
        sbJ.append(this.e);
        sbJ.append(", title=");
        sbJ.append(this.f);
        sbJ.append(")");
        return sbJ.toString();
    }
}
