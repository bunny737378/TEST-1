package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q16 {
    public final r16 a;

    public q16(r16 r16Var) {
        this.a = r16Var;
    }

    public final void a(float f) {
        if (Math.abs(f) <= Float.MAX_VALUE) {
            this.a.m = zsk.t(f, 0.0f, 1.0f);
        } else {
            ds.i("alpha must be finite");
        }
    }

    public final void b(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 1.0f) {
            ds.g(lra.p("ambientResponse", " must be ", "finite and in 0f..1f"));
        } else {
            this.a.e = f;
        }
    }

    public final void c(long j) {
        if (j != 16) {
            this.a.f = j;
        } else {
            ds.i("backgroundColor must be specified");
        }
    }

    public final void d(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 2.0f) {
            ds.g(lra.p("chromaMultiplier", " must be ", "finite and in 0f..2f"));
        } else {
            this.a.p = f;
        }
    }

    public final void e(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 1.0f) {
            ds.g(lra.p("chromaticAberrationStrength", " must be ", "finite and in 0f..1f"));
        } else {
            this.a.j = f;
        }
    }

    public final void f(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < -1.0f || f > 1.0f) {
            ds.g(lra.p("contrast", " must be ", "finite and in -1f..1f"));
        } else {
            this.a.n = f;
        }
    }

    public final void g(long j) {
        if (j != 16) {
            this.a.d = j;
        } else {
            ds.i("edgeShadow must be specified");
        }
    }

    public final void h(float f) {
        qgl.g0(f, "edgeSoftness");
        this.a.h = f;
    }

    public final void i(tz5 tz5Var) {
        tz5Var.getClass();
        this.a.b = tz5Var;
    }

    public final void j(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f || f > 1.0f) {
            ds.g(lra.p("specularIntensity", " must be ", "finite and in 0f..1f"));
        } else {
            this.a.c = f;
        }
    }

    public final void k(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f < -1.0f || f > 1.0f) {
            ds.g(lra.p("whitePoint", " must be ", "finite and in -1f..1f"));
        } else {
            this.a.o = f;
        }
    }
}
