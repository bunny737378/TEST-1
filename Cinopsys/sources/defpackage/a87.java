package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a87 implements jgc {
    public final /* synthetic */ byte q;
    public final da0 t;
    public final jgc u;
    public final jgc v;
    public final jgc w;

    public a87(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, da0 da0Var) {
        this.q = (byte) 0;
        this.u = ne4Var;
        this.v = ne4Var2;
        this.w = ne4Var3;
        this.t = da0Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jgc jgcVar = this.w;
        jgc jgcVar2 = this.v;
        jgc jgcVar3 = this.u;
        da0 da0Var = this.t;
        switch (b) {
            case 0:
                mi4 mi4Var = (mi4) ((ne4) jgcVar3).getValue();
                n61 n61Var = (n61) ((ne4) jgcVar2).getValue();
                ew0 ew0Var = (ew0) ((ne4) jgcVar).getValue();
                fck fckVar = (fck) da0Var.b();
                mi4Var.getClass();
                n61Var.getClass();
                ew0Var.getClass();
                fckVar.getClass();
                return new j87(mi4Var, n61Var, ew0Var, fckVar);
            case 1:
                mv9 mv9Var = (mv9) da0Var.b();
                ate ateVar = (ate) ((da0) jgcVar3).b();
                rud rudVar = (rud) ((da0) jgcVar2).b();
                w1j w1jVar = (w1j) ((da0) jgcVar).b();
                mv9Var.getClass();
                ateVar.getClass();
                rudVar.getClass();
                w1jVar.getClass();
                return new d1e(mv9Var, ateVar, rudVar, w1jVar);
            default:
                ibg ibgVar = (ibg) da0Var.b();
                ock ockVar = (ock) ((ne4) jgcVar3).getValue();
                jwb jwbVar = (jwb) ((ne4) jgcVar2).getValue();
                wv0 wv0Var = (wv0) ((n37) jgcVar).q;
                ibgVar.getClass();
                ockVar.getClass();
                jwbVar.getClass();
                wv0Var.getClass();
                return new nbg(ibgVar, ockVar, jwbVar, wv0Var);
        }
    }

    public /* synthetic */ a87(da0 da0Var, jgc jgcVar, jgc jgcVar2, jgc jgcVar3, byte b) {
        this.q = b;
        this.t = da0Var;
        this.u = jgcVar;
        this.v = jgcVar2;
        this.w = jgcVar3;
    }
}
