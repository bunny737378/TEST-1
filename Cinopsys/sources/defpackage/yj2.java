package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yj2 {
    public final float a;
    public final b4b b;

    public yj2(float f, float f2) {
        this.a = f2;
        this.b = new b4b(f);
    }

    public final boolean a() {
        return c() > 0.01f && c() < 0.99f;
    }

    public final float b() {
        return this.b.h();
    }

    public final float c() {
        float f = this.a;
        if (f == 0.0f) {
            return 0.0f;
        }
        return zsk.t((-this.b.h()) / f, 0.0f, 1.0f);
    }

    public final float d(float f) {
        if (f > 500.0f) {
            return 0.0f;
        }
        float f2 = this.a;
        if (f < -500.0f || c() > 0.4f) {
            return -f2;
        }
        return 0.0f;
    }

    public final float e(float f) {
        b4b b4bVar = this.b;
        float fH = b4bVar.h();
        float fT = zsk.t(f + fH, -this.a, 0.0f);
        b4bVar.i(fT);
        return fT - fH;
    }

    public final void f(float f) {
        this.b.i(zsk.t(f, -this.a, 0.0f));
    }
}
