package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kl5 implements jgc {
    public final /* synthetic */ byte q;
    public final n37 t;
    public final hj8 u;

    public /* synthetic */ kl5(n37 n37Var, hj8 hj8Var, byte b) {
        this.q = b;
        this.t = n37Var;
        this.u = hj8Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        hj8 hj8Var = this.u;
        n37 n37Var = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) n37Var.q;
                Map map = (Map) hj8Var.b();
                wv0Var.getClass();
                return new ml5(wv0Var, map);
            default:
                wv0 wv0Var2 = (wv0) n37Var.q;
                Map map2 = (Map) hj8Var.b();
                wv0Var2.getClass();
                return new zs5(wv0Var2, map2);
        }
    }
}
