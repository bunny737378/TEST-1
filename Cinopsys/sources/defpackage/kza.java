package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kza extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public final /* synthetic */ qza z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kza(qza qzaVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = qzaVar;
        this.A = str;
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
        return ((kza) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        qza qzaVar = this.z;
        switch (b) {
            case 0:
                return new kza(qzaVar, str, ja3Var, (byte) 0);
            default:
                return new kza(qzaVar, str, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b A[PHI: r0
      0x005b: PHI (r0v7 java.lang.Object) = (r0v6 java.lang.Object), (r0v6 java.lang.Object), (r0v8 java.lang.Object) binds: [B:18:0x0045, B:20:0x0059, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9 A[PHI: r0
      0x00b9: PHI (r0v3 java.lang.Object) = (r0v2 java.lang.Object), (r0v2 java.lang.Object), (r0v4 java.lang.Object) binds: [B:41:0x00a5, B:43:0x00b7, B:34:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objK;
        Object obj2;
        Throwable thA;
        roe roeVar;
        nm4 nm4VarW;
        Object objG;
        Object obj3;
        Throwable thA2;
        roe roeVar2;
        nm4 nm4VarW2;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        qza qzaVar = this.z;
        switch (b) {
            case 0:
                byte b2 = this.y;
                if (b2 == 0) {
                    d26.N(obj);
                    d98 d98Var = qzaVar.x;
                    this.y = (byte) 1;
                    objK = d98Var.k(str, this);
                    if (objK != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 == 1) {
                    d26.N(obj);
                    objK = ((dcd) obj).q;
                } else {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.x;
                    d26.N(obj);
                }
                thA = dcd.a(obj2);
                if (thA == null) {
                    return woiVar;
                }
                roeVar = qzaVar.O;
                nm4VarW = qza.w(thA);
                this.x = obj2;
                this.y = (byte) 3;
                if (roeVar.m(nm4VarW, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                obj2 = objK;
                if (obj2 instanceof acd) {
                    thA = dcd.a(obj2);
                    if (thA == null) {
                        return woiVar;
                    }
                    roeVar = qzaVar.O;
                    nm4VarW = qza.w(thA);
                    this.x = obj2;
                    this.y = (byte) 3;
                    if (roeVar.m(nm4VarW, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    vxa vxaVar = new vxa((String) obj2, null);
                    this.x = obj2;
                    this.y = (byte) 2;
                    if (qzaVar.m(vxaVar, this) != jc3Var) {
                        thA = dcd.a(obj2);
                        if (thA == null) {
                            return woiVar;
                        }
                        roeVar = qzaVar.O;
                        nm4VarW = qza.w(thA);
                        this.x = obj2;
                        this.y = (byte) 3;
                        if (roeVar.m(nm4VarW, this) != jc3Var) {
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            default:
                byte b3 = this.y;
                if (b3 == 0) {
                    d26.N(obj);
                    d98 d98Var2 = qzaVar.x;
                    this.y = (byte) 1;
                    objG = d98Var2.g(str, this);
                    if (objG != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 == 1) {
                    d26.N(obj);
                    objG = ((dcd) obj).q;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj3 = this.x;
                    d26.N(obj);
                }
                thA2 = dcd.a(obj3);
                if (thA2 == null) {
                    return woiVar;
                }
                roeVar2 = qzaVar.O;
                nm4VarW2 = qza.w(thA2);
                this.x = obj3;
                this.y = (byte) 3;
                if (roeVar2.m(nm4VarW2, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                obj3 = objG;
                if (obj3 instanceof acd) {
                    thA2 = dcd.a(obj3);
                    if (thA2 == null) {
                        return woiVar;
                    }
                    roeVar2 = qzaVar.O;
                    nm4VarW2 = qza.w(thA2);
                    this.x = obj3;
                    this.y = (byte) 3;
                    if (roeVar2.m(nm4VarW2, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    uxa uxaVar = new uxa(eub.v, (String) obj3);
                    this.x = obj3;
                    this.y = (byte) 2;
                    if (qzaVar.m(uxaVar, this) != jc3Var) {
                        thA2 = dcd.a(obj3);
                        if (thA2 == null) {
                            return woiVar;
                        }
                        roeVar2 = qzaVar.O;
                        nm4VarW2 = qza.w(thA2);
                        this.x = obj3;
                        this.y = (byte) 3;
                        if (roeVar2.m(nm4VarW2, this) != jc3Var) {
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
        }
    }
}
