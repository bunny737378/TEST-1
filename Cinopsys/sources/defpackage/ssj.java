package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ssj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ etj y;
    public final /* synthetic */ ue2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ssj(etj etjVar, ue2 ue2Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = etjVar;
        this.z = ue2Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ssj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        ue2 ue2Var = this.z;
        etj etjVar = this.y;
        switch (b) {
            case 0:
                return new ssj(etjVar, ue2Var, ja3Var, (byte) 0);
            default:
                return new ssj(etjVar, ue2Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        final ue2 ue2Var = this.z;
        etj etjVar = this.y;
        jc3 jc3Var = jc3.q;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vt5 vt5Var = new vt5() { // from class: rsj
                    @Override // defpackage.vt5
                    public final Object g(Object obj2, Object obj3, Object obj4) {
                        byte b4 = b2;
                        woi woiVar = woi.a;
                        ue2 ue2Var2 = ue2Var;
                        Integer num = (Integer) obj2;
                        num.getClass();
                        Integer num2 = (Integer) obj3;
                        num2.getClass();
                        String str = (String) obj4;
                        switch (b4) {
                            case 0:
                                if (ue2Var2 != null) {
                                    ue2Var2.n(cng.A, num, num2, str);
                                }
                                break;
                            default:
                                if (ue2Var2 != null) {
                                    ue2Var2.n(cng.B, num, num2, str);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                this.x = true;
                Object objP = etjVar.p(false, vt5Var, this);
                return objP == jc3Var ? jc3Var : objP;
            default:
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
                vt5 vt5Var2 = new vt5() { // from class: rsj
                    @Override // defpackage.vt5
                    public final Object g(Object obj2, Object obj3, Object obj4) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        ue2 ue2Var2 = ue2Var;
                        Integer num = (Integer) obj2;
                        num.getClass();
                        Integer num2 = (Integer) obj3;
                        num2.getClass();
                        String str = (String) obj4;
                        switch (b4) {
                            case 0:
                                if (ue2Var2 != null) {
                                    ue2Var2.n(cng.A, num, num2, str);
                                }
                                break;
                            default:
                                if (ue2Var2 != null) {
                                    ue2Var2.n(cng.B, num, num2, str);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                this.x = true;
                Object objE = etjVar.e(false, vt5Var2, this);
                return objE == jc3Var ? jc3Var : objE;
        }
    }
}
