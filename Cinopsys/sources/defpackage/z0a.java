package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z0a {
    public static final y0a Companion = new y0a();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public /* synthetic */ z0a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i5;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i6;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i7;
        }
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0a)) {
            return false;
        }
        z0a z0aVar = (z0a) obj;
        return this.a == z0aVar.a && this.b == z0aVar.b && this.c == z0aVar.c && this.d == z0aVar.d && this.e == z0aVar.e && this.f == z0aVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "MovieStats(plays=", ", watched=", ", minutes=");
        lra.B(sbS, this.c, ", collected=", this.d, ", ratings=");
        return cg5.p(sbS, this.e, ", comments=", this.f, ")");
    }
}
