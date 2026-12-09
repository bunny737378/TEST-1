package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bwc extends ojg implements ut5 {
    public int A;
    public int B;
    public int C;
    public int D;
    public byte E;
    public /* synthetic */ Object F;
    public final /* synthetic */ lxc G;
    public final /* synthetic */ String H;
    public final /* synthetic */ int I;
    public final /* synthetic */ int J;
    public az3 w;
    public az3 x;
    public az3 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwc(lxc lxcVar, String str, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = lxcVar;
        this.H = str;
        this.I = i;
        this.J = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((bwc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        bwc bwcVar = new bwc(this.G, this.H, this.I, this.J, ja3Var);
        bwcVar.F = obj;
        return bwcVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0127  */
    /* JADX WARN: Code duplicated, block: B:34:0x014e  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object objC;
        az3 az3Var;
        az3 az3Var2;
        az3 az3Var3;
        int i;
        int i2;
        Object objT;
        az3 az3Var4;
        int i3;
        int i4;
        int iIntValue;
        Object objT2;
        int i5;
        int i6;
        int iIntValue2;
        Object objT3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        hc3 hc3Var = (hc3) this.F;
        byte b = this.E;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            lxc lxcVar = this.G;
            wv0 wv0Var = lxcVar.a;
            wv0 wv0Var2 = wv0.x;
            int i12 = this.J;
            int i13 = this.I;
            String str = this.H;
            if (wv0Var == wv0Var2) {
                wvj wvjVar = lxcVar.c;
                this.F = null;
                this.E = (byte) 1;
                Object objW = wvjVar.w(i13, i12, this, str);
                if (objW != jc3Var) {
                    return objW;
                }
            } else {
                String strValueOf = String.valueOf(i13);
                az3 az3VarC = i53.c(hc3Var, null, new awc(lxcVar, str, strValueOf, null, (byte) 1), 3);
                az3 az3VarC2 = i53.c(hc3Var, null, new awc(lxcVar, str, strValueOf, null, (byte) 3), 3);
                az3 az3VarC3 = i53.c(hc3Var, null, new awc(lxcVar, str, strValueOf, null, (byte) 2), 3);
                az3 az3VarC4 = i53.c(hc3Var, null, new awc(lxcVar, str, strValueOf, null, (byte) 0), 3);
                this.F = null;
                this.w = az3VarC2;
                this.x = az3VarC3;
                this.y = az3VarC4;
                this.z = i13;
                this.A = i12;
                this.E = (byte) 2;
                objC = az3VarC.C(this);
                if (objC != jc3Var) {
                    az3Var = az3VarC2;
                    az3Var2 = az3VarC3;
                    az3Var3 = az3VarC4;
                    i = i13;
                    i2 = i12;
                }
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            return obj;
        }
        if (b == 2) {
            int i14 = this.A;
            int i15 = this.z;
            az3 az3Var5 = this.y;
            az3Var2 = this.x;
            az3Var = this.w;
            d26.N(obj);
            i2 = i14;
            i = i15;
            az3Var3 = az3Var5;
            objC = obj;
        } else {
            if (b == 3) {
                i4 = this.B;
                i2 = this.A;
                int i16 = this.z;
                az3Var4 = this.y;
                az3Var2 = this.x;
                d26.N(obj);
                i3 = i16;
                objT = obj;
                iIntValue = ((Number) objT).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = az3Var4;
                this.z = i3;
                this.A = i2;
                this.B = i4;
                this.C = iIntValue;
                this.E = (byte) 4;
                objT2 = az3Var2.T(this);
                if (objT2 != jc3Var) {
                    i5 = i2;
                    i6 = iIntValue;
                    iIntValue2 = ((Number) objT2).intValue();
                    this.F = null;
                    this.w = null;
                    this.x = null;
                    this.y = null;
                    this.z = i3;
                    this.A = i5;
                    this.B = i4;
                    this.C = i6;
                    this.D = iIntValue2;
                    this.E = (byte) 5;
                    objT3 = az3Var4.T(this);
                    if (objT3 != jc3Var) {
                        i7 = iIntValue2;
                        i8 = i6;
                        i9 = i3;
                        i10 = i5;
                        i11 = i4;
                    }
                }
                return jc3Var;
            }
            if (b == 4) {
                int i17 = this.C;
                int i18 = this.B;
                i5 = this.A;
                int i19 = this.z;
                az3Var4 = this.y;
                d26.N(obj);
                i6 = i17;
                i4 = i18;
                i3 = i19;
                objT2 = obj;
                iIntValue2 = ((Number) objT2).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = null;
                this.z = i3;
                this.A = i5;
                this.B = i4;
                this.C = i6;
                this.D = iIntValue2;
                this.E = (byte) 5;
                objT3 = az3Var4.T(this);
                if (objT3 != jc3Var) {
                    i7 = iIntValue2;
                    i8 = i6;
                    i9 = i3;
                    i10 = i5;
                    i11 = i4;
                }
                return jc3Var;
            }
            if (b != 5) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i20 = this.D;
            int i21 = this.C;
            int i22 = this.B;
            int i23 = this.A;
            int i24 = this.z;
            d26.N(obj);
            i11 = i22;
            i10 = i23;
            i7 = i20;
            i8 = i21;
            i9 = i24;
            objT3 = obj;
        }
        return new ltc(i9, i10, i11, i8, i7, ((Number) objT3).intValue(), 192);
        int iIntValue3 = ((Number) objC).intValue();
        this.F = null;
        this.w = null;
        this.x = az3Var2;
        this.y = az3Var3;
        this.z = i;
        this.A = i2;
        this.B = iIntValue3;
        this.E = (byte) 3;
        objT = az3Var.T(this);
        if (objT != jc3Var) {
            az3Var4 = az3Var3;
            i3 = i;
            i4 = iIntValue3;
            iIntValue = ((Number) objT).intValue();
            this.F = null;
            this.w = null;
            this.x = null;
            this.y = az3Var4;
            this.z = i3;
            this.A = i2;
            this.B = i4;
            this.C = iIntValue;
            this.E = (byte) 4;
            objT2 = az3Var2.T(this);
            if (objT2 != jc3Var) {
                i5 = i2;
                i6 = iIntValue;
                iIntValue2 = ((Number) objT2).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = null;
                this.z = i3;
                this.A = i5;
                this.B = i4;
                this.C = i6;
                this.D = iIntValue2;
                this.E = (byte) 5;
                objT3 = az3Var4.T(this);
                if (objT3 != jc3Var) {
                    i7 = iIntValue2;
                    i8 = i6;
                    i9 = i3;
                    i10 = i5;
                    i11 = i4;
                    return new ltc(i9, i10, i11, i8, i7, ((Number) objT3).intValue(), 192);
                }
            }
        }
        return jc3Var;
    }
}
