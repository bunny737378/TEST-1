package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bxi {
    public final /* synthetic */ jw6 a;
    public final /* synthetic */ w04 b;
    public final /* synthetic */ p56 c;

    public bxi(jw6 jw6Var, w04 w04Var, p56 p56Var) {
        this.a = jw6Var;
        this.b = w04Var;
        this.c = p56Var;
    }

    public final kh4 a(int i, long j) {
        Object kh4Var;
        xwi xwiVar = new xwi(this.a.j, Float.floatToIntBits(this.b.b()), (int) (j >> 32), (int) (j & 4294967295L), i);
        p56 p56Var = this.c;
        synchronized (p56Var.a) {
            j8j j8jVar = (j8j) p56Var.b.g(xwiVar);
            kh4Var = j8jVar != null ? j8jVar.get() : null;
            if (kh4Var == null) {
                if (p56Var.b.e >= 100) {
                    p56Var.a();
                }
                kh4Var = new kh4();
                p56Var.b.m(xwiVar, new j8j(kh4Var));
            }
        }
        return (kh4) kh4Var;
    }
}
