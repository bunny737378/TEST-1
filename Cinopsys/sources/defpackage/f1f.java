package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f1f {
    public static final e1f Companion = new e1f();
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public /* synthetic */ f1f(int i, int i2, int i3, int i4, int i5) {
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
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1f)) {
            return false;
        }
        f1f f1fVar = (f1f) obj;
        return this.a == f1fVar.a && this.b == f1fVar.b && this.c == f1fVar.c && this.d == f1fVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "ShowStats(watched=", ", collected=", ", ratings="), this.c, ", comments=", this.d, ")");
    }
}
