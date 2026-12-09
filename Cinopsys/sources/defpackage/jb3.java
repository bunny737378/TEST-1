package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jb3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lb3 t;

    public /* synthetic */ jb3(lb3 lb3Var, byte b) {
        this.q = b;
        this.t = lb3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        lb3 lb3Var = this.t;
        switch (b) {
            case 0:
                rn3.O(lb3Var);
                return woiVar;
            case 1:
                lb3Var.N.e(true);
                break;
            case 2:
                lb3Var.N.a(true);
                break;
            case 3:
                lb3Var.N.c();
                break;
            case 4:
                rn3.O(lb3Var);
                return woiVar;
            case 5:
                lb3Var.N.o();
                break;
            case 6:
                ya3 ya3Var = lb3Var.K.w;
                ya3Var.t.r.b(lb3Var.O.e);
                break;
            default:
                eq7 eq7Var = lb3Var.K;
                ck5 ck5Var = lb3Var.P;
                if (!eq7Var.c()) {
                    ck5.b(ck5Var);
                } else {
                    e1g e1gVar = eq7Var.c;
                    if (e1gVar != null) {
                        ((e04) e1gVar).b();
                    }
                }
                break;
        }
        return Boolean.TRUE;
    }
}
