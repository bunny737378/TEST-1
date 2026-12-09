package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b8 extends ojg implements gt5 {
    public final /* synthetic */ z8 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ t8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(boolean z, z8 z8Var, t8 t8Var, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 3;
        this.y = z;
        this.A = z8Var;
        this.z = t8Var;
        this.B = i;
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
        return ((b8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new b8(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new b8(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
            case 2:
                return new b8(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
            default:
                return new b8(this.y, this.A, this.z, this.B, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        Object objM1;
        Object objM2;
        Object objM3;
        byte b = this.w;
        t8 t8Var = this.z;
        z8 z8Var = this.A;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        int iIntValue = 0;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (z) {
                        k7 k7Var = t8Var.e;
                        String str = ((x8) z8Var).a;
                        this.x = true;
                        objM0 = leg.M0(this, new c7(this.B, str, ja3Var, (byte) 3), k7Var.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return new Integer(iIntValue);
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM0 = obj;
                iIntValue = ((Number) objM0).intValue();
                return new Integer(iIntValue);
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    if (z) {
                        x7 x7Var = t8.h;
                        String str2 = ((x8) z8Var).a;
                        this.x = true;
                        k7 k7Var2 = t8Var.e;
                        String str3 = (String) x7Var.b;
                        String str4 = (String) x7Var.c;
                        Integer num = (Integer) x7Var.d;
                        byte b2 = x7Var.a;
                        objM1 = leg.M0(this, new g7(this.B, b2, null, num, str3, str4, str2), k7Var2.a, true, false);
                        if (objM1 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return new Integer(iIntValue);
                }
                if (!z3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM1 = obj;
                iIntValue = ((Number) objM1).intValue();
                return new Integer(iIntValue);
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    if (z) {
                        x7 x7Var2 = t8.i;
                        String str5 = ((x8) z8Var).a;
                        this.x = true;
                        k7 k7Var3 = t8Var.e;
                        String str6 = (String) x7Var2.b;
                        String str7 = (String) x7Var2.c;
                        Integer num2 = (Integer) x7Var2.d;
                        byte b3 = x7Var2.a;
                        objM2 = leg.M0(this, new g7(this.B, b3, null, num2, str6, str7, str5), k7Var3.a, true, false);
                        if (objM2 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return new Integer(iIntValue);
                }
                if (!z4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM2 = obj;
                iIntValue = ((Number) objM2).intValue();
                return new Integer(iIntValue);
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    if (z) {
                        x8 x8Var = (x8) z8Var;
                        if (x8Var.h && !x8Var.b) {
                            k7 k7Var4 = t8Var.e;
                            String str8 = x8Var.a;
                            this.x = true;
                            objM3 = leg.M0(this, new b7(this.B, "movie", str8, (ja3) null, (byte) 0), k7Var4.a, true, false);
                            if (objM3 == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                    return new Integer(iIntValue);
                }
                if (!z5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM3 = obj;
                iIntValue = ((Number) objM3).intValue();
                return new Integer(iIntValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b8(boolean z, t8 t8Var, z8 z8Var, int i, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = z;
        this.z = t8Var;
        this.A = z8Var;
        this.B = i;
    }
}
