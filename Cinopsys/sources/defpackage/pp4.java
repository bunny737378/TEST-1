package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pp4 implements id7 {
    public final id7 a;
    public final i9e b;

    public pp4(id7 id7Var) {
        id7Var.getClass();
        this.a = id7Var;
        this.b = id7Var.e();
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        id7 id7Var = this.a;
        if (tmbVar == null) {
            return id7Var.c(jv3Var);
        }
        wa7 wa7VarM = tmbVar.m();
        if ((wa7VarM instanceof pb7) && !((pb7) wa7VarM).q.isEmpty()) {
            try {
                return tmbVar.d().a(id7Var, wa7VarM);
            } catch (o9e unused) {
            }
        }
        return null;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        if (obj != null) {
            this.a.d(yp4Var, obj);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.b;
    }
}
