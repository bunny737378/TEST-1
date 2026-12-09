package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ic7 implements id7 {
    public final le0 a;

    public ic7(le0 le0Var) {
        this.a = le0Var;
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVarE = e9e.e(jv3Var);
        return e9e.A(tmbVarE.d(), f(tmbVarE.m()), this.a, tmbVarE);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cb7 cb7VarF = e9e.f(yp4Var);
        cb7VarF.B(zsk.c0(cb7VarF.d(), obj, this.a));
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.a.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wa7 f(wa7 wa7Var) {
        wa7Var.getClass();
        if (!(wa7Var instanceof ja7)) {
            return new ja7(mp4.q);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) wa7Var) {
            if (obj instanceof pb7) {
                arrayList.add(obj);
            }
        }
        return new ja7(arrayList);
    }
}
