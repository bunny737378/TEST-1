package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b3b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public b3b(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static b3b a(b3b b3bVar, int i) {
        return new b3b(b3bVar.a, b3bVar.b, i, b3bVar.d);
    }

    public final boolean b() {
        return this.a < this.c;
    }

    public final Integer c() {
        if (b()) {
            return Integer.valueOf(this.a + 1);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3b)) {
            return false;
        }
        b3b b3bVar = (b3b) obj;
        return this.a == b3bVar.a && this.b == b3bVar.b && this.c == b3bVar.c && this.d == b3bVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "PaginationInfo(page=", ", limit=", ", pageCount="), this.c, ", itemCount=", this.d, ")");
    }
}
