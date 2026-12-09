package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tr1 extends ojg implements ut5 {
    public final /* synthetic */ yz A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public float x;
    public byte y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr1(yz yzVar, float f, boolean z, Object obj, s57 s57Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = yzVar;
        this.x = f;
        this.z = z;
        this.B = obj;
        this.C = s57Var;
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
        return ((tr1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                return new tr1(this.A, this.x, this.z, (ur1) obj3, (s57) obj2, ja3Var, (byte) 0);
            case 1:
                return new tr1(this.z, this.A, (yz) obj3, (e4a) obj2, ja3Var);
            default:
                return new tr1(this.A, this.x, this.z, (goh) obj3, (s57) obj2, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        float f;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.C;
        boolean z = this.z;
        jc3 jc3Var = jc3.q;
        yz yzVar = this.A;
        s57 mj5Var = null;
        switch (b) {
            case 0:
                float f2 = this.x;
                byte b2 = this.y;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (cf4.c(((cf4) yzVar.f.getValue()).q, f2)) {
                    return woiVar;
                }
                if (z) {
                    float f3 = ((cf4) yzVar.f.getValue()).q;
                    if (cf4.c(f3, 0.0f)) {
                        mj5Var = new oqb(0L);
                    } else if (cf4.c(f3, 1.0f)) {
                        mj5Var = new jl6();
                    } else if (cf4.c(f3, 0.0f)) {
                        mj5Var = new mj5();
                    }
                    this.y = (byte) 2;
                    if (mn4.a(yzVar, f2, mj5Var, (s57) obj2, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    cf4 cf4Var = new cf4(f2);
                    this.y = (byte) 1;
                    if (yzVar.f(this, cf4Var) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 1:
                byte b3 = this.y;
                Object obj3 = this.B;
                if (b3 == 0) {
                    d26.N(obj);
                    float f4 = z ? 1.0f : 0.0f;
                    if (((Number) yzVar.d()).floatValue() == f4) {
                        return woiVar;
                    }
                    b26 b26Var = new b26(yzVar, f4, (yz) obj3, (ja3) null);
                    this.x = f4;
                    this.y = (byte) 1;
                    if (bv3.q(this, b26Var) != jc3Var) {
                        f = f4;
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f = this.x;
                d26.N(obj);
                if (((Boolean) ((e4a) obj2).getValue()).booleanValue()) {
                    return woiVar;
                }
                yz yzVar2 = (yz) obj3;
                Float f5 = new Float(0.0f);
                x3g x3gVarE0 = ayc.e0(0.6f, 250.0f, null, 4);
                this.x = f;
                this.y = (byte) 2;
                if (yz.a(yzVar2, f5, x3gVarE0, null, null, this, 12) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                float f6 = this.x;
                byte b4 = this.y;
                if (b4 != 0) {
                    if (b4 == 1 || b4 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (cf4.c(((cf4) yzVar.f.getValue()).q, f6)) {
                    return woiVar;
                }
                if (z) {
                    float f7 = ((cf4) yzVar.f.getValue()).q;
                    if (cf4.c(f7, 0.0f)) {
                        mj5Var = new oqb(0L);
                    } else if (cf4.c(f7, 1.0f)) {
                        mj5Var = new jl6();
                    } else if (cf4.c(f7, 0.0f)) {
                        mj5Var = new mj5();
                    }
                    this.y = (byte) 2;
                    if (mn4.a(yzVar, f6, mj5Var, (s57) obj2, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    cf4 cf4Var2 = new cf4(f6);
                    this.y = (byte) 1;
                    if (yzVar.f(this, cf4Var2) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(boolean z, yz yzVar, yz yzVar2, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = z;
        this.A = yzVar;
        this.B = yzVar2;
        this.C = e4aVar;
    }
}
