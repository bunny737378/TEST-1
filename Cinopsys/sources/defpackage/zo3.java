package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class zo3 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Serializable B;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ boolean y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo3(boolean z, w7f w7fVar, String str, wh9 wh9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = z;
        this.z = w7fVar;
        this.A = str;
        this.B = wh9Var;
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
        return ((zo3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Serializable serializable = this.B;
        Object obj = this.A;
        switch (b) {
            case 0:
                return new zo3((mp3) obj, (ap3) serializable, this.y, ja3Var);
            default:
                return new zo3(this.y, (w7f) this.z, (String) obj, (wh9) serializable, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objX;
        c5g jycVar;
        Object objH;
        Object objE;
        Object objE2;
        Object objA;
        pbd pbdVar;
        e4f e4fVar;
        pbd pbdVar2;
        ngf ngfVar;
        double dDoubleValue;
        wkf wkfVar;
        Double d;
        pbd pbdVar3;
        dnf dnfVar;
        byte b = this.w;
        Serializable serializable = this.B;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.A;
        iqf iqfVar = null;
        switch (b) {
            case 0:
                ap3 ap3Var = (ap3) serializable;
                byte b2 = this.x;
                try {
                    if (b2 == 0) {
                        d26.N(obj);
                        this.x = (byte) 1;
                        objH = ((mp3) obj2).h(true, ap3Var, this);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.z;
                            d26.N(obj);
                            objX = obj;
                            jycVar = new jyc(th, ((Number) objX).intValue());
                            return new k3b(jycVar, Boolean.TRUE);
                        }
                        d26.N(obj);
                        objH = obj;
                    }
                    jycVar = (c5g) objH;
                    break;
                } catch (Throwable th) {
                    th = th;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    this.z = th;
                    this.x = (byte) 2;
                    objX = ((ap3) ap3Var.v(this, boolValueOf)).x(woi.a);
                    if (objX == jc3Var) {
                        return jc3Var;
                    }
                }
                return new k3b(jycVar, Boolean.TRUE);
            default:
                String str = (String) obj2;
                m6f m6fVar = ((w7f) this.z).a;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    if (z) {
                        this.x = (byte) 1;
                        objA = m6fVar.a(str, null, this);
                        if (objA == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar = (pbd) objA;
                        if (pbdVar.a()) {
                            e4fVar = (e4f) pbdVar.d;
                            if (e4fVar != null) {
                                iqfVar = e4fVar.v;
                            }
                            if (iqfVar != null) {
                                dDoubleValue = 0.0d;
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            return new Double(dDoubleValue);
                        }
                        ds.r("Check failed.");
                    } else if (((wh9) serializable) == wh9.t) {
                        this.x = (byte) 2;
                        bm2 bm2Var = m6fVar.a;
                        objE2 = bm2Var.e(qo6.b, "movies/{id}", new sq3(str, null, (byte) 12), new s69(bm2Var, (byte) 24), this);
                        if (objE2 == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar2 = (pbd) objE2;
                        if (pbdVar2.a()) {
                            ngfVar = (ngf) pbdVar2.d;
                            if (ngfVar != null) {
                                iqfVar = ngfVar.n;
                            }
                            if (iqfVar != null) {
                                dDoubleValue = 0.0d;
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            return new Double(dDoubleValue);
                        }
                        ds.r("Check failed.");
                    } else {
                        this.x = (byte) 3;
                        bm2 bm2Var2 = m6fVar.a;
                        objE = bm2Var2.e(qo6.b, "tv/{id}", new sq3(str, null, (byte) 17), new s69(bm2Var2, (byte) 27), this);
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar3 = (pbd) objE;
                        if (pbdVar3.a()) {
                            dnfVar = (dnf) pbdVar3.d;
                            if (dnfVar != null) {
                                iqfVar = dnfVar.r;
                            }
                            if (iqfVar != null) {
                                dDoubleValue = 0.0d;
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            return new Double(dDoubleValue);
                        }
                        ds.r("Check failed.");
                    }
                } else if (b3 == 1) {
                    d26.N(obj);
                    objA = obj;
                    pbdVar = (pbd) objA;
                    if (pbdVar.a()) {
                        e4fVar = (e4f) pbdVar.d;
                        if (e4fVar != null) {
                            iqfVar = e4fVar.v;
                        }
                        if (iqfVar != null) {
                            dDoubleValue = 0.0d;
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        return new Double(dDoubleValue);
                    }
                    ds.r("Check failed.");
                } else if (b3 == 2) {
                    d26.N(obj);
                    objE2 = obj;
                    pbdVar2 = (pbd) objE2;
                    if (pbdVar2.a()) {
                        ngfVar = (ngf) pbdVar2.d;
                        if (ngfVar != null) {
                            iqfVar = ngfVar.n;
                        }
                        if (iqfVar != null) {
                            dDoubleValue = 0.0d;
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        return new Double(dDoubleValue);
                    }
                    ds.r("Check failed.");
                } else if (b3 == 3) {
                    d26.N(obj);
                    objE = obj;
                    pbdVar3 = (pbd) objE;
                    if (pbdVar3.a()) {
                        dnfVar = (dnf) pbdVar3.d;
                        if (dnfVar != null) {
                            iqfVar = dnfVar.r;
                        }
                        if (iqfVar != null || (wkfVar = iqfVar.a) == null || (d = wkfVar.a) == null) {
                            dDoubleValue = 0.0d;
                        } else {
                            dDoubleValue = d.doubleValue();
                        }
                        return new Double(dDoubleValue);
                    }
                    ds.r("Check failed.");
                } else {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo3(mp3 mp3Var, ap3 ap3Var, boolean z, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = mp3Var;
        this.B = ap3Var;
        this.y = z;
    }
}
