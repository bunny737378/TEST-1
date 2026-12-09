package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class js7 implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ js7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.jd4
    public final void a() throws Exception {
        ss7 ss7VarH;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((ns7) obj3).h().f((is7) obj2);
                ys7 ys7Var = (ys7) ((o1d) obj).q;
                if (ys7Var != null) {
                    ys7Var.a();
                }
                break;
            case 1:
                ns7 ns7Var = (ns7) obj3;
                if (ns7Var != null && (ss7VarH = ns7Var.h()) != null) {
                    ss7VarH.f((v2d) obj2);
                }
                e03 e03Var = (e03) obj;
                cs7 cs7Var = cs7.ON_DESTROY;
                e03Var.getClass();
                e03Var.t = cs7Var.a();
                e03Var.a();
                break;
            case 2:
                bvc.w((zzi) obj3);
                if (((ss7) obj2).i.compareTo(ds7.u) >= 0) {
                    c0j c0jVar = (c0j) obj;
                    a0j a0jVar = (a0j) c0jVar.a().b.g(akd.S);
                    if (a0jVar == null || a0jVar.c <= 0) {
                        c0jVar.a().d();
                    }
                }
                break;
            default:
                ekd ekdVar = (ekd) obj3;
                kkd kkdVar = (kkd) obj;
                if (ekdVar.t.k(obj2) == kkdVar) {
                    ekdVar.q.put(obj2, kkdVar.q.d());
                }
                break;
        }
    }
}
