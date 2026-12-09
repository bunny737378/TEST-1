package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a40 {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public a40(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        k17.a("Reversed range is not supported");
    }

    public static a40 a(a40 a40Var, x30 x30Var, int i, int i2, int i3) {
        Object obj = x30Var;
        if ((i3 & 1) != 0) {
            obj = a40Var.a;
        }
        if ((i3 & 2) != 0) {
            i = a40Var.b;
        }
        if ((i3 & 4) != 0) {
            i2 = a40Var.c;
        }
        return new a40(i, i2, obj, a40Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a40)) {
            return false;
        }
        a40 a40Var = (a40) obj;
        return e77.i(this.a, a40Var.a) && this.b == a40Var.b && this.c == a40Var.c && e77.i(this.d, a40Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        return b3.k(this.c, ", tag=", this.d, ")", sb);
    }

    public a40(int i, int i2, Object obj) {
        this(i, i2, obj, "");
    }
}
