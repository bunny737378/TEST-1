package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class tgh extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgh(String str, ajh ajhVar, String str2, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.B = str;
        this.x = ajhVar;
        this.z = str2;
        this.A = i;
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
        return ((tgh) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.z;
        switch (b) {
            case 0:
                return new tgh((jhh) obj, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new tgh((jhh) obj, this.A, this.B, ja3Var, (byte) 1);
            default:
                int i = this.A;
                return new tgh(this.B, (ajh) this.x, (String) obj, i, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objE;
        pbd pbdVar;
        Object objJ;
        pbd pbdVar2;
        int i;
        Object objM0;
        Object objM1;
        byte b = this.w;
        int i2 = this.A;
        String str = this.B;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                jhh jhhVar = (jhh) obj2;
                byte b2 = this.y;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                        objE = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        pbdVar = (pbd) this.x;
                        d26.N(obj);
                    }
                    return new ja5(true, new Integer(pbdVar.a));
                }
                d26.N(obj);
                zmh zmhVar = jhhVar.a;
                this.y = (byte) 1;
                objE = zmh.e(zmhVar, i2, null, this, 6);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar3 = (pbd) objE;
                boolean zA = pbdVar3.a();
                int i3 = pbdVar3.a;
                if (!zA) {
                    return new ja5(false, new Integer(i3));
                }
                vjh vjhVar = (vjh) pbdVar3.d;
                if (vjhVar == null) {
                    return new ja5(false, new Integer(i3));
                }
                this.x = pbdVar3;
                this.y = (byte) 2;
                Set set = jhh.r;
                if (jhhVar.p(this.A, vjhVar, this.B, "movie", this) == jc3Var) {
                    return jc3Var;
                }
                pbdVar = pbdVar3;
                return new ja5(true, new Integer(pbdVar.a));
            case 1:
                jhh jhhVar2 = (jhh) obj2;
                byte b3 = this.y;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                        objJ = obj;
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        pbdVar2 = (pbd) this.x;
                        d26.N(obj);
                    }
                    return new ja5(true, new Integer(pbdVar2.a));
                }
                d26.N(obj);
                zmh zmhVar2 = jhhVar2.a;
                this.y = (byte) 1;
                objJ = zmhVar2.j(i2, this, null, "content_ratings,watch/providers,credits,aggregate_credits,keywords");
                if (objJ == jc3Var) {
                    return jc3Var;
                }
                pbdVar2 = (pbd) objJ;
                boolean zA2 = pbdVar2.a();
                int i4 = pbdVar2.a;
                if (!zA2) {
                    return new ja5(false, new Integer(i4));
                }
                cnh cnhVar = (cnh) pbdVar2.d;
                if (cnhVar == null) {
                    return new ja5(false, new Integer(i4));
                }
                this.x = pbdVar2;
                this.y = (byte) 2;
                Set set2 = jhh.r;
                if (jhhVar2.t(i2, cnhVar, str, this) == jc3Var) {
                    return jc3Var;
                }
                return new ja5(true, new Integer(pbdVar2.a));
            default:
                String str2 = (String) obj2;
                ajh ajhVar = (ajh) this.x;
                qb9 qb9Var = ajhVar.e;
                byte b4 = this.y;
                ja3 ja3Var = null;
                woi woiVar = woi.a;
                String str3 = "movie";
                String str4 = "show";
                int i5 = this.A;
                if (b4 == 0) {
                    d26.N(obj);
                    if (str.equals("show")) {
                        ate ateVar = ajhVar.c;
                        this.y = (byte) 1;
                        Object objM2 = leg.M0(this, new nud(i5, str2, ja3Var, (byte) 17), ateVar.a, false, true);
                        if (objM2 != jc3Var) {
                            objM2 = woiVar;
                        }
                        if (objM2 == jc3Var) {
                            return jc3Var;
                        }
                        this.y = (byte) 2;
                        objM0 = leg.M0(this, new b7(i5, str2, str4, ja3Var, (byte) 28), qb9Var.a, false, true);
                        if (objM0 != jc3Var) {
                            objM0 = woiVar;
                        }
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        i = i5;
                        if (str.equals("movie")) {
                            mv9 mv9Var = ajhVar.d;
                            this.y = (byte) 3;
                            Object objM3 = leg.M0(this, new c7(i, str2, ja3Var, (byte) 27), mv9Var.a, false, true);
                            if (objM3 != jc3Var) {
                                objM3 = woiVar;
                            }
                            if (objM3 == jc3Var) {
                                return jc3Var;
                            }
                            this.y = (byte) 4;
                            objM1 = leg.M0(this, new b7(i, str2, str3, ja3Var, (byte) 28), qb9Var.a, false, true);
                            if (objM1 != jc3Var) {
                                objM1 = woiVar;
                            }
                            if (objM1 == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                } else if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            d26.N(obj);
                            i = i5;
                            this.y = (byte) 4;
                            objM1 = leg.M0(this, new b7(i, str2, str3, ja3Var, (byte) 28), qb9Var.a, false, true);
                            if (objM1 != jc3Var) {
                                objM1 = woiVar;
                            }
                            if (objM1 == jc3Var) {
                                return jc3Var;
                            }
                        } else if (b4 != 4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    d26.N(obj);
                } else {
                    d26.N(obj);
                    this.y = (byte) 2;
                    objM0 = leg.M0(this, new b7(i5, str2, str4, ja3Var, (byte) 28), qb9Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tgh(jhh jhhVar, int i, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = jhhVar;
        this.A = i;
        this.B = str;
    }
}
