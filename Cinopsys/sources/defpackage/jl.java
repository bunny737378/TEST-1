package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class jl extends ojg implements vt5 {
    public Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ dib y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        byte b2 = 3;
        woi woiVar = woi.a;
        dib dibVar = (dib) obj;
        switch (b) {
            case 0:
                jl jlVar = new jl((ut5) this.A, (ja3) obj3, (byte) 0);
                jlVar.y = dibVar;
                jlVar.z = (up6) obj2;
                return jlVar.x(woiVar);
            case 1:
                jl jlVar2 = new jl(b2, (ja3) obj3);
                jlVar2.y = dibVar;
                jlVar2.z = (up6) obj2;
                return jlVar2.x(woiVar);
            case 2:
                jl jlVar3 = new jl((jn6) this.A, (ja3) obj3, (byte) 2);
                jlVar3.y = dibVar;
                jlVar3.z = obj2;
                return jlVar3.x(woiVar);
            default:
                jl jlVar4 = new jl((xt5) this.A, (ja3) obj3, b2);
                jlVar4.y = dibVar;
                return jlVar4.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        j23 j23Var;
        up6 up6VarD;
        zs1 zs1VarB;
        jl jlVar;
        aki akiVar;
        xp6 xp6Var;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                dib dibVar = this.y;
                up6 up6Var = (up6) this.z;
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
                ut5 ut5Var = (ut5) this.A;
                this.y = dibVar;
                this.z = null;
                this.x = (byte) 1;
                obj = ut5Var.p(up6Var, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                up6 up6Var2 = (up6) obj;
                if (up6Var2 != null) {
                    this.y = null;
                    this.z = null;
                    this.x = (byte) 2;
                    if (dibVar.d(this, up6Var2) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 1:
                dib dibVar2 = this.y;
                up6 up6Var3 = (up6) this.z;
                byte b3 = this.x;
                try {
                    try {
                        if (b3 != 0) {
                            if (b3 == 1) {
                                j23Var = (j23) this.A;
                                d26.N(obj);
                                up6VarD = ((ln6) obj).d();
                                al0 al0Var = se4.a;
                                up6Var3.getClass();
                                zs1VarB = up6Var3.b();
                                if (!zs1VarB.i()) {
                                    try {
                                        zs1VarB.a(null);
                                    } catch (Exception e) {
                                        ((ff8) se4.c.getValue()).g("Failed to cancel response body", e);
                                    }
                                }
                                j23Var.e(se4.b, woiVar);
                                this.y = null;
                                this.z = null;
                                this.A = null;
                                this.x = (byte) 2;
                                if (dibVar2.d(this, up6VarD) == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                if (b3 != 2) {
                                    ds.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                d26.N(obj);
                            }
                            break;
                        } else {
                            d26.N(obj);
                            ln6 ln6VarN = up6Var3.N();
                            j23 attributes = ln6VarN.getAttributes();
                            al0 al0Var2 = se4.a;
                            attributes.getClass();
                            al0Var2.getClass();
                            if (attributes.c().containsKey(al0Var2)) {
                                ff8 ff8Var = (ff8) se4.c.getValue();
                                if (v7h.d0(ff8Var)) {
                                    ff8Var.i("Skipping body saving for " + ln6VarN.c().y());
                                }
                            } else {
                                ff8 ff8Var2 = (ff8) se4.c.getValue();
                                if (v7h.d0(ff8Var2)) {
                                    ff8Var2.i("Saving body for " + ln6VarN.c().y());
                                }
                                this.y = dibVar2;
                                this.z = up6Var3;
                                this.A = attributes;
                                this.x = (byte) 1;
                                obj = fcb.R(ln6VarN, this);
                                if (obj == jc3Var) {
                                    return jc3Var;
                                }
                                j23Var = attributes;
                                up6VarD = ((ln6) obj).d();
                                al0 al0Var3 = se4.a;
                                up6Var3.getClass();
                                zs1VarB = up6Var3.b();
                                if (!zs1VarB.i()) {
                                    zs1VarB.a(null);
                                }
                                j23Var.e(se4.b, woiVar);
                                this.y = null;
                                this.z = null;
                                this.A = null;
                                this.x = (byte) 2;
                                if (dibVar2.d(this, up6VarD) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            break;
                        }
                        return woiVar;
                    } catch (CancellationException e2) {
                        throw e2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        al0 al0Var4 = se4.a;
                        up6Var3.getClass();
                        zs1 zs1VarB2 = up6Var3.b();
                        if (zs1VarB2.i()) {
                            throw th2;
                        }
                        try {
                            zs1VarB2.a(th);
                            throw th2;
                        } catch (Exception e3) {
                            ((ff8) se4.c.getValue()).g("Failed to cancel response body", e3);
                            throw th2;
                        }
                    }
                }
            case 2:
                dib dibVar3 = this.y;
                Object obj2 = this.z;
                byte b4 = this.x;
                if (b4 != 0) {
                    if (b4 == 1) {
                        d26.N(obj);
                    } else {
                        if (b4 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                if (!(obj2 instanceof ln6)) {
                    StringBuilder sb = new StringBuilder("Error: HttpClientCall expected, but found ");
                    sb.append(obj2);
                    kg2 kg2VarA = r1d.a(obj2.getClass());
                    sb.append('(');
                    sb.append(kg2VarA);
                    sb.append(").");
                    throw new IllegalStateException(sb.toString().toString());
                }
                ap6 ap6Var = ((jn6) this.A).y;
                up6 up6VarD2 = ((ln6) obj2).d();
                this.y = dibVar3;
                this.z = obj2;
                this.x = (byte) 1;
                obj = ap6Var.a(woiVar, up6VarD2, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                up6 up6Var4 = (up6) obj;
                ln6 ln6Var = (ln6) obj2;
                ln6Var.getClass();
                up6Var4.getClass();
                ln6Var.u = up6Var4;
                this.y = null;
                this.z = null;
                this.x = (byte) 2;
                if (dibVar3.d(this, obj2) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            default:
                dib dibVar4 = this.y;
                byte b5 = this.x;
                if (b5 == 0) {
                    d26.N(obj);
                    xp6 xp6Var2 = (xp6) dibVar4.b();
                    aki akiVar2 = xp6Var2.a;
                    Object obj3 = xp6Var2.b;
                    if (obj3 instanceof zs1) {
                        xt5 xt5Var = (xt5) this.A;
                        zfi zfiVar = new zfi();
                        up6 up6VarD3 = ((ln6) dibVar4.q).d();
                        this.y = dibVar4;
                        this.z = akiVar2;
                        this.x = (byte) 1;
                        jlVar = this;
                        obj = xt5Var.q(zfiVar, up6VarD3, obj3, akiVar2, jlVar);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        akiVar = akiVar2;
                        if (obj != null) {
                            if (obj instanceof vja) {
                            }
                            xp6Var = new xp6(akiVar, obj);
                            jlVar.y = null;
                            jlVar.z = null;
                            jlVar.x = (byte) 2;
                            if (dibVar4.d(jlVar, xp6Var) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                } else if (b5 == 1) {
                    akiVar = (aki) this.z;
                    d26.N(obj);
                    jlVar = this;
                    if (obj != null) {
                        if ((obj instanceof vja) && !akiVar.a.e(obj)) {
                            throw new IllegalStateException("transformResponseBody returned " + obj + " but expected value of type " + akiVar);
                        }
                        xp6Var = new xp6(akiVar, obj);
                        jlVar.y = null;
                        jlVar.z = null;
                        jlVar.x = (byte) 2;
                        if (dibVar4.d(jlVar, xp6Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (b5 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl(int i, ja3 ja3Var) {
        super(i, ja3Var);
        this.w = (byte) 1;
    }
}
