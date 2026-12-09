package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class no8 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ String y;
    public final /* synthetic */ ep8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ no8(ep8 ep8Var, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = ep8Var;
        this.y = str;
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
            case 2:
                break;
        }
        return ((no8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.y;
        ep8 ep8Var = this.z;
        switch (b) {
            case 0:
                return new no8(str, ep8Var, ja3Var, (byte) 0);
            case 1:
                return new no8(str, ep8Var, ja3Var, (byte) 1);
            case 2:
                return new no8(ep8Var, str, ja3Var, (byte) 2);
            default:
                return new no8(ep8Var, str, ja3Var, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        pbd pbdVar;
        tkh tkhVar;
        pbd pbdVar2;
        byte b = this.w;
        String str = this.y;
        ep8 ep8Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    Integer numH0 = edg.H0(str);
                    if (numH0 != null) {
                        int iIntValue = numH0.intValue();
                        zmh zmhVar = ep8Var.b;
                        String strB0 = ep8Var.b0();
                        this.x = true;
                        obj = zmhVar.h(iIntValue, this, strB0, "external_ids");
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar = (pbd) obj;
                        if (pbdVar.a()) {
                            return h7e.f0(tkhVar);
                        }
                    }
                } else if (z) {
                    d26.N(obj);
                    pbdVar = (pbd) obj;
                    if (pbdVar.a() && (tkhVar = (tkh) pbdVar.d) != null) {
                        return h7e.f0(tkhVar);
                    }
                } else {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    Integer numH1 = edg.H0(str);
                    if (numH1 != null) {
                        int iIntValue2 = numH1.intValue();
                        zmh zmhVar2 = ep8Var.b;
                        String strB1 = ep8Var.b0();
                        this.x = true;
                        bm2 bm2Var = zmhVar2.a;
                        obj = bm2Var.e(qo6.b, "person/{person_id}/combined_credits", new xn8(iIntValue2, strB1, (byte) 11), new ymh(bm2Var, (byte) 6), this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar2 = (pbd) obj;
                        if (pbdVar2.a()) {
                            nkh nkhVar = (nkh) pbdVar2.d;
                            if (nkhVar != null) {
                            }
                        }
                    }
                } else if (z2) {
                    d26.N(obj);
                    pbdVar2 = (pbd) obj;
                    if (pbdVar2.a()) {
                        nkh nkhVar2 = (nkh) pbdVar2.d;
                        return nkhVar2 != null ? h7e.M(nkhVar2) : new kgb();
                    }
                } else {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    obj = ep8Var.T(str, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return ((k3b) obj).t;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    obj = ep8Var.Y(str, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return ((k3b) obj).t;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ no8(String str, ep8 ep8Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = str;
        this.z = ep8Var;
    }
}
