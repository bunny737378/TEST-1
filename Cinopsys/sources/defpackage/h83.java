package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h83 extends ojg implements vt5 {
    public final /* synthetic */ i83 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h83(ja3 ja3Var, i83 i83Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = i83Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        i83 i83Var = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                h83 h83Var = new h83(ja3Var, i83Var, (byte) 0);
                h83Var.y = sg5Var;
                h83Var.z = obj2;
                return h83Var.x(woiVar);
            default:
                h83 h83Var2 = new h83(ja3Var, i83Var, (byte) 1);
                h83Var2.y = sg5Var;
                h83Var2.z = obj2;
                return h83Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        i83 i83Var = this.A;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    c83 c83VarA = i83Var.a((wv0) obj2);
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var, c83VarA, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    wv0 wv0Var = (wv0) obj3;
                    g83 g83VarB = i83Var.b(wv0Var);
                    c83 c83VarA2 = i83Var.a(wv0Var);
                    y73 y73Var = new y73(3, ja3Var, (byte) 0);
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    s06.L(sg5Var2);
                    Object objM = d26.m(this, sg5Var2, z63.u, new ci5((Object) y73Var, ja3Var, (byte) 4), new rg5[]{g83VarB, c83VarA2});
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
