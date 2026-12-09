package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ya3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ eq7 t;

    public /* synthetic */ ya3(eq7 eq7Var, byte b) {
        this.q = b;
        this.t = eq7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        eq7 eq7Var = this.t;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) obj;
                v4h v4hVarE = eq7Var.e();
                if (v4hVarE != null) {
                    v4hVarE.c = dh7Var;
                }
                return woiVar;
            case 1:
                f4b f4bVar = eq7Var.t;
                c4h c4hVar = (c4h) obj;
                String str = c4hVar.a.t;
                b40 b40Var = eq7Var.j;
                if (!e77.i(str, b40Var != null ? b40Var.t : null)) {
                    eq7Var.k.setValue(c76.q);
                    if (((Boolean) f4bVar.getValue()).booleanValue()) {
                        f4bVar.setValue(Boolean.FALSE);
                    } else {
                        eq7Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = h5h.b;
                eq7Var.g(j);
                eq7Var.f(j);
                eq7Var.u.j(c4hVar);
                eq7Var.b.b();
                return woiVar;
            case 2:
                eq7Var.r.b(((qw6) obj).a);
                return woiVar;
            case 3:
                return Boolean.valueOf(eq7Var.r.b(((qw6) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                eq7Var.q.setValue(bool);
                return woiVar;
        }
    }
}
