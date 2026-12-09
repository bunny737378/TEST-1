package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cm1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ yz y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm1(yz yzVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yzVar;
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
            case 1:
                break;
        }
        return ((cm1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new cm1(this.y, ja3Var, (byte) 0);
            case 1:
                return new cm1(this.y, ja3Var, (byte) 1);
            default:
                return new cm1(this.y, ja3Var, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Float f;
        tji tjiVarO0;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                Float f2 = new Float(0.87f);
                tji tjiVarO1 = ayc.o0(100, 0, et9.a, 2);
                this.x = (byte) 1;
                if (yz.a(this.y, f2, tjiVarO1, null, null, this, 12) == jc3Var) {
                    return jc3Var;
                }
                Float f3 = new Float(1.0f);
                tji tjiVarO2 = ayc.o0(140, 0, et9.a, 2);
                this.x = (byte) 2;
                if (yz.a(this.y, f3, tjiVarO2, null, null, this, 12) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 1:
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                this.x = (byte) 1;
                if (bf3.p(600L, this) == jc3Var) {
                    return jc3Var;
                }
                Float f4 = new Float(1.0f);
                tji tjiVarO3 = ayc.o0(400, 0, null, 6);
                this.x = (byte) 2;
                if (yz.a(this.y, f4, tjiVarO3, null, null, this, 12) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            default:
                byte b4 = this.x;
                if (b4 == 0) {
                    d26.N(obj);
                    if (!h6e.c) {
                        this.x = (byte) 1;
                        if (bf3.p(500L, this) == jc3Var) {
                            return jc3Var;
                        }
                        this.x = (byte) 2;
                        if (h6e.Z(this) == jc3Var) {
                            return jc3Var;
                        }
                        if (!h6e.c) {
                            h6e.c = true;
                            f = new Float(1.0f);
                            tjiVarO0 = ayc.o0(600, 0, nl4.e, 2);
                            this.x = (byte) 3;
                            if (yz.a(this.y, f, tjiVarO0, null, null, this, 12) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                } else if (b4 == 1) {
                    d26.N(obj);
                    this.x = (byte) 2;
                    if (h6e.Z(this) == jc3Var) {
                        return jc3Var;
                    }
                    if (!h6e.c) {
                        h6e.c = true;
                        f = new Float(1.0f);
                        tjiVarO0 = ayc.o0(600, 0, nl4.e, 2);
                        this.x = (byte) 3;
                        if (yz.a(this.y, f, tjiVarO0, null, null, this, 12) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else if (b4 == 2) {
                    d26.N(obj);
                    if (!h6e.c) {
                        h6e.c = true;
                        f = new Float(1.0f);
                        tjiVarO0 = ayc.o0(600, 0, nl4.e, 2);
                        this.x = (byte) 3;
                        if (yz.a(this.y, f, tjiVarO0, null, null, this, 12) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (b4 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
