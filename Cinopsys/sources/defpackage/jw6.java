package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jw6 {
    public static int k;
    public static final jy1 l = new jy1((byte) 15);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ywi f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public jw6(String str, float f, float f2, float f3, float f4, ywi ywiVar, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = ywiVar;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw6)) {
            return false;
        }
        jw6 jw6Var = (jw6) obj;
        return e77.i(this.a, jw6Var.a) && cf4.c(this.b, jw6Var.b) && cf4.c(this.c, jw6Var.c) && this.d == jw6Var.d && this.e == jw6Var.e && this.f.equals(jw6Var.f) && ili.a(this.g, jw6Var.g) && this.h == jw6Var.h && this.i == jw6Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + bjb.b(this.h, bjb.d((this.f.hashCode() + fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31, 31, this.g), 31);
    }
}
