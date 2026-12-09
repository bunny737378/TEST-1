package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ob6 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;

    public ob6(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob6)) {
            return false;
        }
        ob6 ob6Var = (ob6) obj;
        return e77.i(this.a, ob6Var.a) && this.b == ob6Var.b && e77.i(this.c, ob6Var.c) && this.d == ob6Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.e(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("HeroColumn(label=", this.b, this.a, ", minutes=", ", detail=");
        sbN.append(this.c);
        sbN.append(", rewatches=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
