package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ab7 implements id7 {
    public static final ab7 a = new ab7();
    public static final k9e b = zsk.i("kotlinx.serialization.json.JsonElement", umb.E, new i9e[0], new mn6(9));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return e9e.e(jv3Var).m();
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wa7 wa7Var = (wa7) obj;
        wa7Var.getClass();
        e9e.f(yp4Var);
        if (wa7Var instanceof zb7) {
            yp4Var.g(cc7.a, wa7Var);
            return;
        }
        if (wa7Var instanceof pb7) {
            yp4Var.g(sb7.a, wa7Var);
        } else if (wa7Var instanceof ja7) {
            yp4Var.g(la7.a, wa7Var);
        } else {
            qp3.c();
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
