package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sm3 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ ugd C;
    public final /* synthetic */ gt5 D;
    public final /* synthetic */ byte w;
    public rfi x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sm3(boolean z, boolean z2, ugd ugdVar, ja3 ja3Var, gt5 gt5Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = z;
        this.B = z2;
        this.C = ugdVar;
        this.D = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        ugg uggVar = (ugg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((sm3) v(ja3Var, uggVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                sm3 sm3Var = new sm3(this.A, this.B, this.C, ja3Var, this.D, (byte) 0);
                sm3Var.z = obj;
                return sm3Var;
            default:
                sm3 sm3Var2 = new sm3(this.A, this.B, this.C, ja3Var, this.D, (byte) 1);
                sm3Var2.z = obj;
                return sm3Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ugg uggVar;
        Object objC;
        ugg uggVar2;
        rfi rfiVar;
        Object objE;
        Object objC2;
        Object obj2;
        ugg uggVar3;
        Object objC3;
        ugg uggVar4;
        rfi rfiVar2;
        Object objE2;
        Object objC4;
        Object obj3;
        byte b = this.w;
        rfi rfiVar3 = rfi.t;
        rfi rfiVar4 = rfi.q;
        boolean z = this.A;
        jc3 jc3Var = jc3.q;
        boolean z2 = this.B;
        ugd ugdVar = this.C;
        gt5 gt5Var = this.D;
        switch (b) {
            case 0:
                byte b2 = this.y;
                if (b2 == 0) {
                    d26.N(obj);
                    uggVar = (ugg) this.z;
                    if (!z) {
                        uggVar.getClass();
                        return gt5Var.j(uggVar.b());
                    }
                    if (z2) {
                        rfiVar3 = rfiVar4;
                    }
                    if (!z2) {
                        this.z = uggVar;
                        this.x = rfiVar3;
                        this.y = (byte) 1;
                        objC = uggVar.c(this);
                        if (objC == jc3Var) {
                            return jc3Var;
                        }
                        rfi rfiVar5 = rfiVar3;
                        uggVar2 = uggVar;
                        rfiVar = rfiVar5;
                    }
                    rm3 rm3Var = new rm3((byte) 0, null, gt5Var);
                    this.z = uggVar;
                    this.x = null;
                    this.y = (byte) 3;
                    objE = uggVar.e(rfiVar3, rm3Var, this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    if (!z2) {
                        return objE;
                    }
                    this.z = objE;
                    this.y = (byte) 4;
                    objC2 = uggVar.c(this);
                    if (objC2 != jc3Var) {
                        return jc3Var;
                    }
                    obj2 = objE;
                    if (((Boolean) objC2).booleanValue()) {
                        return obj2;
                    }
                    y87 y87VarF = ugdVar.f();
                    y87VarF.b.g(y87VarF.e, y87VarF.f);
                    return obj2;
                }
                if (b2 == 1) {
                    rfiVar = this.x;
                    uggVar2 = (ugg) this.z;
                    d26.N(obj);
                    objC = obj;
                } else if (b2 == 2) {
                    rfiVar = this.x;
                    uggVar2 = (ugg) this.z;
                    d26.N(obj);
                    ugg uggVar5 = uggVar2;
                    rfiVar3 = rfiVar;
                    uggVar = uggVar5;
                    rm3 rm3Var2 = new rm3((byte) 0, null, gt5Var);
                    this.z = uggVar;
                    this.x = null;
                    this.y = (byte) 3;
                    objE = uggVar.e(rfiVar3, rm3Var2, this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    if (!z2) {
                        return objE;
                    }
                    this.z = objE;
                    this.y = (byte) 4;
                    objC2 = uggVar.c(this);
                    if (objC2 != jc3Var) {
                        return jc3Var;
                    }
                    obj2 = objE;
                } else if (b2 == 3) {
                    uggVar = (ugg) this.z;
                    d26.N(obj);
                    objE = obj;
                    if (!z2) {
                        return objE;
                    }
                    this.z = objE;
                    this.y = (byte) 4;
                    objC2 = uggVar.c(this);
                    if (objC2 != jc3Var) {
                        return jc3Var;
                    }
                    obj2 = objE;
                } else {
                    if (b2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj4 = this.z;
                    d26.N(obj);
                    obj2 = obj4;
                    objC2 = obj;
                }
                if (((Boolean) objC2).booleanValue()) {
                    return obj2;
                }
                y87 y87VarF2 = ugdVar.f();
                y87VarF2.b.g(y87VarF2.e, y87VarF2.f);
                return obj2;
                if (!((Boolean) objC).booleanValue()) {
                    y87 y87VarF3 = ugdVar.f();
                    this.z = uggVar2;
                    this.x = rfiVar;
                    this.y = (byte) 2;
                    if (y87VarF3.a(this) == jc3Var) {
                        return jc3Var;
                    }
                }
                ugg uggVar6 = uggVar2;
                rfiVar3 = rfiVar;
                uggVar = uggVar6;
                rm3 rm3Var3 = new rm3((byte) 0, null, gt5Var);
                this.z = uggVar;
                this.x = null;
                this.y = (byte) 3;
                objE = uggVar.e(rfiVar3, rm3Var3, this);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                if (!z2) {
                    return objE;
                }
                this.z = objE;
                this.y = (byte) 4;
                objC2 = uggVar.c(this);
                if (objC2 != jc3Var) {
                    return jc3Var;
                }
                obj2 = objE;
                if (((Boolean) objC2).booleanValue()) {
                    return obj2;
                }
                y87 y87VarF4 = ugdVar.f();
                y87VarF4.b.g(y87VarF4.e, y87VarF4.f);
                return obj2;
            default:
                byte b3 = this.y;
                if (b3 == 0) {
                    d26.N(obj);
                    uggVar3 = (ugg) this.z;
                    if (!z) {
                        uggVar3.getClass();
                        return gt5Var.j(uggVar3.b());
                    }
                    if (z2) {
                        rfiVar3 = rfiVar4;
                    }
                    if (!z2) {
                        this.z = uggVar3;
                        this.x = rfiVar3;
                        this.y = (byte) 1;
                        objC3 = uggVar3.c(this);
                        if (objC3 == jc3Var) {
                            return jc3Var;
                        }
                        rfi rfiVar6 = rfiVar3;
                        uggVar4 = uggVar3;
                        rfiVar2 = rfiVar6;
                    }
                    rm3 rm3Var4 = new rm3((byte) 1, null, gt5Var);
                    this.z = uggVar3;
                    this.x = null;
                    this.y = (byte) 3;
                    objE2 = uggVar3.e(rfiVar3, rm3Var4, this);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    if (!z2) {
                        return objE2;
                    }
                    this.z = objE2;
                    this.y = (byte) 4;
                    objC4 = uggVar3.c(this);
                    if (objC4 != jc3Var) {
                        return jc3Var;
                    }
                    obj3 = objE2;
                    if (((Boolean) objC4).booleanValue()) {
                        return obj3;
                    }
                    y87 y87VarF5 = ugdVar.f();
                    y87VarF5.b.g(y87VarF5.e, y87VarF5.f);
                    return obj3;
                }
                if (b3 == 1) {
                    rfiVar2 = this.x;
                    uggVar4 = (ugg) this.z;
                    d26.N(obj);
                    objC3 = obj;
                } else if (b3 == 2) {
                    rfiVar2 = this.x;
                    uggVar4 = (ugg) this.z;
                    d26.N(obj);
                    ugg uggVar7 = uggVar4;
                    rfiVar3 = rfiVar2;
                    uggVar3 = uggVar7;
                    rm3 rm3Var5 = new rm3((byte) 1, null, gt5Var);
                    this.z = uggVar3;
                    this.x = null;
                    this.y = (byte) 3;
                    objE2 = uggVar3.e(rfiVar3, rm3Var5, this);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    if (!z2) {
                        return objE2;
                    }
                    this.z = objE2;
                    this.y = (byte) 4;
                    objC4 = uggVar3.c(this);
                    if (objC4 != jc3Var) {
                        return jc3Var;
                    }
                    obj3 = objE2;
                } else if (b3 == 3) {
                    uggVar3 = (ugg) this.z;
                    d26.N(obj);
                    objE2 = obj;
                    if (!z2) {
                        return objE2;
                    }
                    this.z = objE2;
                    this.y = (byte) 4;
                    objC4 = uggVar3.c(this);
                    if (objC4 != jc3Var) {
                        return jc3Var;
                    }
                    obj3 = objE2;
                } else {
                    if (b3 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj5 = this.z;
                    d26.N(obj);
                    obj3 = obj5;
                    objC4 = obj;
                }
                if (((Boolean) objC4).booleanValue()) {
                    return obj3;
                }
                y87 y87VarF6 = ugdVar.f();
                y87VarF6.b.g(y87VarF6.e, y87VarF6.f);
                return obj3;
                if (!((Boolean) objC3).booleanValue()) {
                    y87 y87VarF7 = ugdVar.f();
                    this.z = uggVar4;
                    this.x = rfiVar2;
                    this.y = (byte) 2;
                    if (y87VarF7.a(this) == jc3Var) {
                        return jc3Var;
                    }
                }
                ugg uggVar8 = uggVar4;
                rfiVar3 = rfiVar2;
                uggVar3 = uggVar8;
                rm3 rm3Var6 = new rm3((byte) 1, null, gt5Var);
                this.z = uggVar3;
                this.x = null;
                this.y = (byte) 3;
                objE2 = uggVar3.e(rfiVar3, rm3Var6, this);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                if (!z2) {
                    return objE2;
                }
                this.z = objE2;
                this.y = (byte) 4;
                objC4 = uggVar3.c(this);
                if (objC4 != jc3Var) {
                    return jc3Var;
                }
                obj3 = objE2;
                if (((Boolean) objC4).booleanValue()) {
                    return obj3;
                }
                y87 y87VarF8 = ugdVar.f();
                y87VarF8.b.g(y87VarF8.e, y87VarF8.f);
                return obj3;
        }
    }
}
