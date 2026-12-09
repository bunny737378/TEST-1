package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qgj extends ojg implements gt5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 2;
    public boolean x;
    public final /* synthetic */ long y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgj(etj etjVar, nv9 nv9Var, String str, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = etjVar;
        this.B = nv9Var;
        this.z = str;
        this.y = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((qgj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.B;
        switch (b) {
            case 0:
                return new qgj((wgj) obj, this.z, this.y, ja3Var);
            case 1:
                String str = this.z;
                return new qgj((rnj) this.A, this.y, (tyj) obj, str, ja3Var);
            default:
                return new qgj((etj) this.A, (nv9) obj, this.z, this.y, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        wgj wgjVar;
        Object objE;
        byte b = this.w;
        String str = this.z;
        long j = this.y;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    wgjVar = (wgj) obj2;
                    rcj rcjVar = wgjVar.b;
                    this.A = wgjVar;
                    this.x = true;
                    bm2 bm2Var = rcjVar.a;
                    objE = bm2Var.e(qo6.b, str + "/" + j + "/stats", d60.t, new qcj(bm2Var, (byte) 4), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wgj wgjVar2 = (wgj) this.A;
                    d26.N(obj);
                    wgjVar = wgjVar2;
                    objE = obj;
                }
                wgjVar.getClass();
                return wgj.Y((pbd) objE, "stats");
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                erj erjVar = ((rnj) this.A).a;
                this.x = true;
                bm2 bm2Var2 = erjVar.a;
                Object objE2 = bm2Var2.e(qo6.c, bjb.k(j, "sync/lists/", "/items/reorder"), new b5h(str, (tyj) obj2, (byte) 11), new drj(bm2Var2, (byte) 2), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            default:
                nv9 nv9Var = (nv9) obj2;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    etj etjVar = (etj) this.A;
                    String str2 = nv9Var.a;
                    Integer numB = gk7.B(nv9Var);
                    String strS = gk7.s(nv9Var);
                    if (strS == null || xcg.X0(strS)) {
                        strS = null;
                    }
                    Integer num = nv9Var.i;
                    if (num == null || num.intValue() <= 0) {
                        num = null;
                    }
                    Double d = nv9Var.g;
                    ea8 ea8Var = nv9Var.j;
                    String string = ea8Var != null ? ea8Var.toString() : null;
                    this.x = true;
                    if (etjVar.u(str2, numB, strS, num, d, string, this.z, this.y, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgj(rnj rnjVar, long j, tyj tyjVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = rnjVar;
        this.y = j;
        this.B = tyjVar;
        this.z = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qgj(wgj wgjVar, String str, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = wgjVar;
        this.z = str;
        this.y = j;
    }
}
