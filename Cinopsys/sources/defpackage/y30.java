package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y30 {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public /* synthetic */ y30(x30 x30Var, int i, int i2, String str, int i3) {
        this(i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, x30Var, (i3 & 8) != 0 ? "" : str);
    }

    public final a40 a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            k17.c("Item.end should be set first");
        }
        return new a40(this.b, i, this.a, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y30)) {
            return false;
        }
        y30 y30Var = (y30) obj;
        return e77.i(this.a, y30Var.a) && this.b == y30Var.b && this.c == y30Var.c && e77.i(this.d, y30Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.c;
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        return b3.k(i, ", tag=", this.d, ")", sb);
    }

    public y30(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
