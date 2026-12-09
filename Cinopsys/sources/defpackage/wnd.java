package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wnd {
    public final float a;
    public final long b;
    public final id5 c;

    public wnd(float f, long j, id5 id5Var) {
        this.a = f;
        this.b = j;
        this.c = id5Var;
    }

    public final id5 a() {
        return this.c;
    }

    public final float b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wnd)) {
            return false;
        }
        wnd wndVar = (wnd) obj;
        return this.a == wndVar.a && yfi.b(this.b, wndVar.b) && e77.i(this.c, wndVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.d(Float.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "ScaleConfig(scale=" + this.a + ", transformOrigin=" + yfi.c(this.b) + ", animationSpec=" + this.c + ")";
    }

    public /* synthetic */ wnd(float f, long j, id5 id5Var, int i) {
        this(f, j, id5Var);
    }
}
