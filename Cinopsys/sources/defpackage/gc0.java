package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gc0 implements szi {
    public final Map a;
    public final rsf b;
    public final Map c;

    public gc0(Map map, rsf rsfVar, Map map2) {
        this.a = map;
        this.b = rsfVar;
        this.c = map2;
    }

    @Override // defpackage.szi
    public final pzi c(kg2 kg2Var, x2a x2aVar) {
        et5 et5Var = (et5) this.b.get(kg2Var);
        if (et5Var == null) {
            et5 et5Var2 = (et5) this.a.get(kg2Var);
            if (et5Var2 == null) {
                w46.s("Unknown model class ", kg2Var);
                return null;
            }
            Object objB = et5Var2.b();
            objB.getClass();
            return (pzi) objB;
        }
        k7a k7aVar = (k7a) et5Var.b();
        k7aVar.getClass();
        tmd tmdVarY = bn1.y(x2aVar);
        g31 g31Var = k7aVar.a;
        z6a z6aVar = (z6a) g31Var.a.getValue();
        s77 s77Var = (s77) g31Var.b.getValue();
        z6aVar.getClass();
        s77Var.getClass();
        return new m7a(z6aVar, s77Var, tmdVarY);
    }

    public final et5 d(kg2 kg2Var) {
        et5 et5Var = (et5) this.c.get(kg2Var);
        if (et5Var != null) {
            bki.h(0, et5Var);
            return et5Var;
        }
        qp3.i("No manual viewModel provider found for ", kg2Var);
        return null;
    }
}
