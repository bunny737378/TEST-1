package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s44 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 2;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s44(m9 m9Var, do7 do7Var, int i, int i2, String str, c4b c4bVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = m9Var;
        this.C = do7Var;
        this.y = i;
        this.z = i2;
        this.A = str;
        this.D = c4bVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((s44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((s44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((s44) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        switch (b) {
            case 0:
                return new s44((w44) this.B, (y9h) this.C, this.y, this.A, this.z, (String) obj2, ja3Var);
            case 1:
                return new s44((m9) this.B, (do7) this.C, this.y, this.z, this.A, (c4b) obj2, ja3Var);
            default:
                int i = this.z;
                s44 s44Var = new s44(this.y, this.A, (String) obj2, i, ja3Var);
                s44Var.C = obj;
                return s44Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        xn7 xn7Var;
        int iH;
        int i;
        int i2;
        jjd jjdVar;
        Object objQ;
        byte b = this.w;
        int i3 = this.z;
        int i4 = this.y;
        String str = this.A;
        Object obj2 = this.D;
        jc3 jc3Var = jc3.q;
        Object obj3 = null;
        switch (b) {
            case 0:
                w44 w44Var = (w44) this.B;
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
                k3b k3bVarL = w44.l((y9h) this.C);
                String str2 = (String) k3bVarL.q;
                String str3 = (String) k3bVarL.t;
                yg3 yg3Var = w44Var.f;
                this.x = true;
                Object objM0 = leg.M0(this, new wg3(this.y, this.A, (String) obj2, str2, str3, this.z, (ja3) null), yg3Var.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
                do7 do7Var = (do7) this.C;
                boolean z2 = this.x;
                woi woiVar = woi.a;
                if (!z2) {
                    d26.N(obj);
                    if (((m9) this.B) != null) {
                        wn7 wn7VarH = do7Var.h();
                        for (Object obj4 : wn7VarH.n) {
                            if (((xn7) obj4).k.equals(str)) {
                                obj3 = obj4;
                                xn7Var = (xn7) obj3;
                                if (xn7Var != null) {
                                    int i5 = wn7VarH.p - i4;
                                    i2 = xn7Var.o;
                                    if (i3 <= i2 || i2 > i5) {
                                        if (xn7Var != null) {
                                            iH = xn7Var.a;
                                        } else {
                                            zk4 zk4Var = jpi.a;
                                            iH = ((c4b) obj2).h();
                                        }
                                        i = iH != 0 ? -i3 : 0;
                                        this.x = true;
                                        if (do7Var.f(iH, i, this) == jc3Var) {
                                            return jc3Var;
                                        }
                                    }
                                } else {
                                    if (xn7Var != null) {
                                        iH = xn7Var.a;
                                    } else {
                                        zk4 zk4Var2 = jpi.a;
                                        iH = ((c4b) obj2).h();
                                    }
                                    if (iH != 0) {
                                    }
                                    this.x = true;
                                    if (do7Var.f(iH, i, this) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                            }
                        }
                        xn7Var = (xn7) obj3;
                        if (xn7Var != null) {
                            int i6 = wn7VarH.p - i4;
                            i2 = xn7Var.o;
                            if (i3 <= i2) {
                                if (xn7Var != null) {
                                    iH = xn7Var.a;
                                } else {
                                    zk4 zk4Var3 = jpi.a;
                                    iH = ((c4b) obj2).h();
                                }
                                if (iH != 0) {
                                }
                                this.x = true;
                                if (do7Var.f(iH, i, this) == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                if (xn7Var != null) {
                                    iH = xn7Var.a;
                                } else {
                                    zk4 zk4Var4 = jpi.a;
                                    iH = ((c4b) obj2).h();
                                }
                                if (iH != 0) {
                                }
                                this.x = true;
                                if (do7Var.f(iH, i, this) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                        } else {
                            if (xn7Var != null) {
                                iH = xn7Var.a;
                            } else {
                                zk4 zk4Var5 = jpi.a;
                                iH = ((c4b) obj2).h();
                            }
                            if (iH != 0) {
                            }
                            this.x = true;
                            if (do7Var.f(iH, i, this) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                bjd bjdVar = (bjd) this.C;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("DELETE FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'episode' AND show_backend_id = ? AND season_number = ? AND episode_number = ? AND watched_at = ?");
                    try {
                        jjdVarF0.A(1, str);
                        jjdVarF0.e(2, i4);
                        jjdVarF0.e(3, i3);
                        jjdVarF0.A(4, (String) obj2);
                        jjdVarF0.Z();
                        this.C = null;
                        this.B = jjdVarF0;
                        this.x = true;
                        objQ = e9e.q(bjdVar);
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF0;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.B;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s44(int i, String str, String str2, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.y = i;
        this.z = i2;
        this.D = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s44(w44 w44Var, y9h y9hVar, int i, String str, int i2, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = w44Var;
        this.C = y9hVar;
        this.y = i;
        this.A = str;
        this.z = i2;
        this.D = str2;
    }
}
