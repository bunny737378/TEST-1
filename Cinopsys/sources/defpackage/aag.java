package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aag implements po1 {
    public final et5 b;
    public final eh7 c;
    public final boolean d;
    public final po1 e;

    public aag(et5 et5Var, eh7 eh7Var, boolean z, po1 po1Var) {
        this.b = et5Var;
        this.c = eh7Var;
        this.d = z;
        this.e = po1Var;
    }

    @Override // defpackage.po1
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.b()).intValue();
        boolean z = this.c == eh7.t;
        if (this.d || !z) {
            f -= fIntValue;
        }
        return this.e.a(f, f2, f3 - fIntValue);
    }
}
