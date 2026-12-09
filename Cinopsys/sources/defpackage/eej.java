package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class eej extends ojg implements gt5 {
    public final /* synthetic */ oej A;
    public final /* synthetic */ mr2 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public rti w;
    public boolean x;
    public byte y;
    public final /* synthetic */ ddj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eej(ddj ddjVar, oej oejVar, mr2 mr2Var, String str, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = ddjVar;
        this.A = oejVar;
        this.B = mr2Var;
        this.C = str;
        this.D = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((eej) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new eej(this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rti rtiVarW;
        boolean z;
        oej oejVar;
        boolean z2;
        rti rtiVar;
        yth ythVarT;
        Object objB;
        rti rtiVar2;
        Object objM0;
        String str;
        Integer num;
        Integer num2;
        String str2;
        String str3;
        Long l;
        Integer num3;
        Integer num4;
        byte b = this.y;
        woi woiVar = woi.a;
        oej oejVar2 = this.A;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                boolean z3 = this.x;
                rtiVar2 = this.w;
                d26.N(obj);
                z = z3;
                oejVar = oejVar2;
                objB = obj;
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            return woiVar;
        }
        d26.N(obj);
        ddj ddjVar = this.z;
        rtiVarW = ddjVar != null ? qqh.w(ddjVar) : null;
        z = (rtiVarW == null || rtiVarW.n == null || rtiVarW.o == null || rtiVarW.x == null) ? false : true;
        if (z) {
            oejVar = oejVar2;
            if (rtiVarW != null) {
                pti ptiVarS = oejVar.v.S();
                this.w = null;
                this.x = z;
                this.y = (byte) 2;
                objM0 = leg.M0(this, new ttg((byte) 10, (ja3) null, ptiVarS, rtiVarW), ptiVarS.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 == jc3Var) {
                }
            }
            return woiVar;
        }
        if (ddjVar == null || (ythVarT = qqh.t(ddjVar, null)) == null) {
            oejVar = oejVar2;
            z2 = z;
            rtiVar = rtiVarW;
            rtiVarW = null;
            if (rtiVar != null) {
                if (rtiVarW != null) {
                    Map map = oej.D;
                    str = rtiVar.n;
                    if (str == null) {
                        str = rtiVarW.n;
                    }
                    String str4 = str;
                    num = rtiVar.o;
                    if (num == null) {
                        num = rtiVarW.o;
                    }
                    Integer num5 = num;
                    num2 = rtiVar.p;
                    if (num2 == null) {
                        num2 = rtiVarW.p;
                    }
                    Integer num6 = num2;
                    str2 = rtiVar.x;
                    if (str2 == null) {
                        str2 = rtiVarW.x;
                    }
                    String str5 = str2;
                    str3 = rtiVar.r;
                    if (str3 == null) {
                        str3 = rtiVarW.r;
                    }
                    String str6 = str3;
                    l = rtiVar.q;
                    if (l == null) {
                        l = rtiVarW.q;
                    }
                    Long l2 = l;
                    num3 = rtiVar.s;
                    if (num3 == null) {
                        num3 = rtiVarW.s;
                    }
                    Integer num7 = num3;
                    num4 = rtiVar.t;
                    if (num4 == null) {
                        num4 = rtiVarW.t;
                    }
                    rtiVarW = rti.a(rtiVar, null, 0L, str4, num5, num6, l2, str6, num7, num4, null, null, null, str5, 124788735);
                } else {
                    rtiVarW = rtiVar;
                }
            }
            z = z2;
            if (rtiVarW != null) {
                pti ptiVarS2 = oejVar.v.S();
                this.w = null;
                this.x = z;
                this.y = (byte) 2;
                objM0 = leg.M0(this, new ttg((byte) 10, (ja3) null, ptiVarS2, rtiVarW), ptiVarS2.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 == jc3Var) {
                }
            }
            return woiVar;
        }
        this.w = rtiVarW;
        this.x = z;
        this.y = (byte) 1;
        Map map2 = oej.D;
        oejVar = oejVar2;
        objB = oejVar.b(ythVarT, this.B, this.C, this.D, this);
        if (objB != jc3Var) {
            rtiVar2 = rtiVarW;
        }
        return jc3Var;
        rtiVarW = (rti) objB;
        z2 = z;
        rtiVar = rtiVar2;
        if (rtiVar != null) {
            if (rtiVarW != null) {
                Map map3 = oej.D;
                str = rtiVar.n;
                if (str == null) {
                    str = rtiVarW.n;
                }
                String str7 = str;
                num = rtiVar.o;
                if (num == null) {
                    num = rtiVarW.o;
                }
                Integer num8 = num;
                num2 = rtiVar.p;
                if (num2 == null) {
                    num2 = rtiVarW.p;
                }
                Integer num9 = num2;
                str2 = rtiVar.x;
                if (str2 == null) {
                    str2 = rtiVarW.x;
                }
                String str8 = str2;
                str3 = rtiVar.r;
                if (str3 == null) {
                    str3 = rtiVarW.r;
                }
                String str9 = str3;
                l = rtiVar.q;
                if (l == null) {
                    l = rtiVarW.q;
                }
                Long l3 = l;
                num3 = rtiVar.s;
                if (num3 == null) {
                    num3 = rtiVarW.s;
                }
                Integer num10 = num3;
                num4 = rtiVar.t;
                if (num4 == null) {
                    num4 = rtiVarW.t;
                }
                rtiVarW = rti.a(rtiVar, null, 0L, str7, num8, num9, l3, str9, num10, num4, null, null, null, str8, 124788735);
            } else {
                rtiVarW = rtiVar;
            }
        }
        z = z2;
        if (rtiVarW != null) {
            pti ptiVarS3 = oejVar.v.S();
            this.w = null;
            this.x = z;
            this.y = (byte) 2;
            objM0 = leg.M0(this, new ttg((byte) 10, (ja3) null, ptiVarS3, rtiVarW), ptiVarS3.a, false, true);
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
