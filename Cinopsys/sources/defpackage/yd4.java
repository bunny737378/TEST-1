package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yd4 {
    public final String a;
    public final int b;

    public yd4(String str, int i) {
        String strB = jhk.b(str);
        if (strB == null) {
            ds.i("unexpected hostname: ".concat(str));
            throw null;
        }
        this.a = strB;
        if (i == -1) {
            i = 443;
        } else if (1 > i || i >= 65536) {
            ds.i(bjb.C(i, "unexpected port: "));
            throw null;
        }
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yd4)) {
            return false;
        }
        yd4 yd4Var = (yd4) obj;
        return yd4Var.a.equals(this.a) && yd4Var.b == this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        int i = this.b;
        String str = this.a;
        if (i == 443) {
            return str;
        }
        return str + ':' + i;
    }
}
