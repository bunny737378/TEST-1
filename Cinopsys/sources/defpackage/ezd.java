package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ezd extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ezd(Object obj, int i, int i2, int i3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
        this.y = i;
        this.z = i2;
        this.A = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ezd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new ezd((wzd) obj2, this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ezd((obi) obj2, this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        tyd tydVar;
        Object value2;
        tyd tydVar2;
        Object objT;
        Object value3;
        tyd tydVar3;
        Object value4;
        tyd tydVar4;
        Object objE;
        byte b = this.w;
        Object obj2 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                wzd wzdVar = (wzd) obj2;
                n5g n5gVar = wzdVar.z;
                boolean z = this.x;
                int i = this.z;
                int i2 = this.A;
                try {
                    if (!z) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                            tydVar2 = (tyd) value2;
                        } while (!n5gVar.i(value2, tyd.a(tydVar2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, tydVar2.s0.d(new Integer(i2)), null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870847)));
                        obi obiVar = wzdVar.b;
                        int i3 = this.y;
                        this.x = true;
                        objT = i53.T(obiVar.f, new ezd(obiVar, i3, i, i2, null, (byte) 1), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    zfh zfhVar = (zfh) objT;
                    if (((Number) wzdVar.x.getValue()).intValue() != i) {
                        do {
                            value4 = n5gVar.getValue();
                            tydVar4 = (tyd) value4;
                        } while (!n5gVar.i(value4, tyd.a(tydVar4, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, tydVar4.s0.l(new Integer(i2)), null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870847)));
                    } else {
                        do {
                            value3 = n5gVar.getValue();
                            tydVar3 = (tyd) value3;
                        } while (!n5gVar.i(value3, tyd.a(tydVar3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, zfhVar != null ? tydVar3.r0.i(new Integer(i2), zfhVar) : tydVar3.r0, tydVar3.s0.l(new Integer(i2)), null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870815)));
                    }
                } catch (Exception unused) {
                    do {
                        value = n5gVar.getValue();
                        tydVar = (tyd) value;
                    } while (!n5gVar.i(value, tyd.a(tydVar, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, tydVar.s0.l(new Integer(i2)), null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870847)));
                }
                return woi.a;
            default:
                boolean z2 = this.x;
                try {
                    if (z2) {
                        if (z2) {
                            d26.N(obj);
                            objE = obj;
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    obi obiVar2 = (obi) obj2;
                    zmh zmhVar = obiVar2.b;
                    int i4 = this.y;
                    int i5 = this.z;
                    int i6 = this.A;
                    String strK = obiVar2.c.k();
                    this.x = true;
                    bm2 bm2Var = zmhVar.a;
                    objE = bm2Var.e(qo6.b, "tv/{tv_id}/season/{season_number}/episode/{episode_number}/credits", new wmh((byte) 0, i4, i5, i6, strK), new dff(bm2Var, (byte) 26), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    pbd pbdVar = (pbd) objE;
                    if (pbdVar.a()) {
                        return (zfh) pbdVar.d;
                    }
                } catch (Exception unused2) {
                }
                return null;
        }
    }
}
