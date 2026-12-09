package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xwi {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public xwi(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xwi)) {
            return false;
        }
        xwi xwiVar = (xwi) obj;
        return this.a == xwiVar.a && this.b == xwiVar.b && this.c == xwiVar.c && this.d == xwiVar.d && this.e == xwiVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e ? 1 : 0) + (((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31);
    }
}
