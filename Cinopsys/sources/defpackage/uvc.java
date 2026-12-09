package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uvc extends ojg implements ut5 {
    public int A;
    public int B;
    public int C;
    public int D;
    public byte E;
    public /* synthetic */ Object F;
    public final /* synthetic */ int G;
    public final /* synthetic */ int H;
    public final /* synthetic */ lxc I;
    public az3 w;
    public az3 x;
    public az3 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uvc(int i, int i2, lxc lxcVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = i;
        this.H = i2;
        this.I = lxcVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((uvc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        uvc uvcVar = new uvc(this.G, this.H, this.I, ja3Var);
        uvcVar.F = obj;
        return uvcVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:26:0x0117  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        int i;
        az3 az3VarC;
        Object objC;
        az3 az3Var;
        int i2;
        az3 az3Var2;
        Object objT;
        int i3;
        int i4;
        int iIntValue;
        Object objT2;
        az3 az3Var3;
        int i5;
        int i6;
        int i7;
        int iIntValue2;
        Object objT3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        hc3 hc3Var = (hc3) this.F;
        byte b = this.E;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            lxc lxcVar = this.I;
            i = this.G;
            az3 az3VarC2 = i53.c(hc3Var, null, new tvc(lxcVar, i, null, (byte) 1), 3);
            az3VarC = i53.c(hc3Var, null, new tvc(lxcVar, i, null, (byte) 3), 3);
            az3 az3VarC3 = i53.c(hc3Var, null, new tvc(lxcVar, i, null, (byte) 2), 3);
            az3 az3VarC4 = i53.c(hc3Var, null, new tvc(lxcVar, i, null, (byte) 0), 3);
            this.F = null;
            this.w = az3VarC;
            this.x = az3VarC3;
            this.y = az3VarC4;
            this.z = i;
            int i13 = this.H;
            this.A = i13;
            this.E = (byte) 1;
            objC = az3VarC2.C(this);
            if (objC != jc3Var) {
                az3Var = az3VarC4;
                i2 = i13;
                az3Var2 = az3VarC3;
            }
            return jc3Var;
        }
        if (b == 1) {
            i2 = this.A;
            int i14 = this.z;
            az3Var = this.y;
            az3Var2 = this.x;
            az3 az3Var4 = this.w;
            d26.N(obj);
            az3VarC = az3Var4;
            i = i14;
            objC = obj;
        } else {
            if (b == 2) {
                i4 = this.B;
                i3 = this.A;
                int i15 = this.z;
                az3Var = this.y;
                az3Var2 = this.x;
                d26.N(obj);
                i = i15;
                objT = obj;
                iIntValue = ((Number) objT).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = az3Var;
                this.z = i;
                this.A = i3;
                this.B = i4;
                this.C = iIntValue;
                this.E = (byte) 3;
                objT2 = az3Var2.T(this);
                if (objT2 != jc3Var) {
                    az3Var3 = az3Var;
                    i5 = i3;
                    i6 = iIntValue;
                    i7 = i;
                    iIntValue2 = ((Number) objT2).intValue();
                    this.F = null;
                    this.w = null;
                    this.x = null;
                    this.y = null;
                    this.z = i7;
                    this.A = i5;
                    this.B = i4;
                    this.C = i6;
                    this.D = iIntValue2;
                    this.E = (byte) 4;
                    objT3 = az3Var3.T(this);
                    if (objT3 != jc3Var) {
                        int i16 = i7;
                        i8 = i6;
                        i9 = i16;
                        i10 = i5;
                        i11 = iIntValue2;
                        i12 = i4;
                    }
                }
                return jc3Var;
            }
            if (b == 3) {
                int i17 = this.C;
                int i18 = this.B;
                int i19 = this.A;
                i7 = this.z;
                az3 az3Var5 = this.y;
                d26.N(obj);
                i6 = i17;
                i4 = i18;
                az3Var3 = az3Var5;
                i5 = i19;
                objT2 = obj;
                iIntValue2 = ((Number) objT2).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = null;
                this.z = i7;
                this.A = i5;
                this.B = i4;
                this.C = i6;
                this.D = iIntValue2;
                this.E = (byte) 4;
                objT3 = az3Var3.T(this);
                if (objT3 != jc3Var) {
                    int i110 = i7;
                    i8 = i6;
                    i9 = i110;
                    i10 = i5;
                    i11 = iIntValue2;
                    i12 = i4;
                }
                return jc3Var;
            }
            if (b != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i20 = this.D;
            int i21 = this.C;
            int i22 = this.B;
            int i23 = this.A;
            int i24 = this.z;
            d26.N(obj);
            i12 = i22;
            i10 = i23;
            i11 = i20;
            i8 = i21;
            i9 = i24;
            objT3 = obj;
        }
        return new ltc(i9, i10, i12, i8, i11, ((Number) objT3).intValue(), 192);
        int iIntValue3 = ((Number) objC).intValue();
        this.F = null;
        this.w = null;
        this.x = az3Var2;
        this.y = az3Var;
        this.z = i;
        this.A = i2;
        this.B = iIntValue3;
        this.E = (byte) 2;
        objT = az3VarC.T(this);
        if (objT != jc3Var) {
            i3 = i2;
            i4 = iIntValue3;
            iIntValue = ((Number) objT).intValue();
            this.F = null;
            this.w = null;
            this.x = null;
            this.y = az3Var;
            this.z = i;
            this.A = i3;
            this.B = i4;
            this.C = iIntValue;
            this.E = (byte) 3;
            objT2 = az3Var2.T(this);
            if (objT2 != jc3Var) {
                az3Var3 = az3Var;
                i5 = i3;
                i6 = iIntValue;
                i7 = i;
                iIntValue2 = ((Number) objT2).intValue();
                this.F = null;
                this.w = null;
                this.x = null;
                this.y = null;
                this.z = i7;
                this.A = i5;
                this.B = i4;
                this.C = i6;
                this.D = iIntValue2;
                this.E = (byte) 4;
                objT3 = az3Var3.T(this);
                if (objT3 != jc3Var) {
                    int i111 = i7;
                    i8 = i6;
                    i9 = i111;
                    i10 = i5;
                    i11 = iIntValue2;
                    i12 = i4;
                    return new ltc(i9, i10, i12, i8, i11, ((Number) objT3).intValue(), 192);
                }
            }
        }
        return jc3Var;
    }
}
