package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class kib implements w04 {
    public boolean q;

    public static void k(kib kibVar, lib libVar, long j) {
        kibVar.f(libVar);
        libVar.p0(r47.d(j, libVar.w), 0.0f, null);
    }

    public static void m(kib kibVar, lib libVar, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (kibVar.d() == eh7.q || kibVar.e() == 0) {
            kibVar.f(libVar);
            libVar.p0(r47.d(j, libVar.w), 0.0f, null);
        } else {
            int iE = (kibVar.e() - libVar.q) - ((int) (j >> 32));
            kibVar.f(libVar);
            libVar.p0(r47.d((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), libVar.w), 0.0f, null);
        }
    }

    public static void o(kib kibVar, lib libVar, int i, int i2, gt5 gt5Var, int i3) {
        if ((i3 & 8) != 0) {
            gt5Var = ick.h;
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (kibVar.d() == eh7.q || kibVar.e() == 0) {
            kibVar.f(libVar);
            libVar.p0(r47.d(j, libVar.w), 0.0f, gt5Var);
        } else {
            kibVar.f(libVar);
            libVar.p0(r47.d((((long) ((kibVar.e() - libVar.q) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), libVar.w), 0.0f, gt5Var);
        }
    }

    public static void p(kib kibVar, lib libVar, long j) {
        x5a x5aVar = ick.h;
        if (kibVar.d() == eh7.q || kibVar.e() == 0) {
            kibVar.f(libVar);
            libVar.p0(r47.d(j, libVar.w), 0.0f, x5aVar);
        } else {
            int iE = (kibVar.e() - libVar.q) - ((int) (j >> 32));
            kibVar.f(libVar);
            libVar.p0(r47.d((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), libVar.w), 0.0f, x5aVar);
        }
    }

    public static void r(kib kibVar, lib libVar, long j, j56 j56Var) {
        if (kibVar.d() == eh7.q || kibVar.e() == 0) {
            kibVar.f(libVar);
            libVar.q0(r47.d(j, libVar.w), 0.0f, j56Var);
        } else {
            int iE = (kibVar.e() - libVar.q) - ((int) (j >> 32));
            kibVar.f(libVar);
            libVar.q0(r47.d((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), libVar.w), 0.0f, j56Var);
        }
    }

    public static void s(kib kibVar, lib libVar, int i, int i2, gt5 gt5Var, int i3) {
        if ((i3 & 8) != 0) {
            gt5Var = ick.h;
        }
        kibVar.f(libVar);
        libVar.p0(r47.d((((long) i) << 32) | (((long) i2) & 4294967295L), libVar.w), 0.0f, gt5Var);
    }

    public static void u(kib kibVar, lib libVar, long j) {
        x5a x5aVar = ick.h;
        kibVar.f(libVar);
        libVar.p0(r47.d(j, libVar.w), 0.0f, x5aVar);
    }

    public dh7 c() {
        return null;
    }

    public abstract eh7 d();

    public abstract int e();

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(lib libVar) {
        if (libVar instanceof ft9) {
            ((ft9) libVar).Q(this.q);
        }
    }

    public final void g(lib libVar, int i, int i2, float f) {
        f(libVar);
        libVar.p0(r47.d((((long) i) << 32) | (((long) i2) & 4294967295L), libVar.w), f, null);
    }

    public final void v(gt5 gt5Var) {
        this.q = true;
        gt5Var.j(this);
        this.q = false;
    }

    public float a(bl6 bl6Var, float f) {
        return f;
    }
}
