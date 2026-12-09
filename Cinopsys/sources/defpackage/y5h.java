package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y5h extends ojg implements ut5 {
    public final /* synthetic */ b1d A;
    public final /* synthetic */ float B;
    public final /* synthetic */ boolean C;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ lqd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5h(yz yzVar, lqd lqdVar, b1d b1dVar, float f, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = yzVar;
        this.z = lqdVar;
        this.A = b1dVar;
        this.B = f;
        this.C = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((y5h) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        y5h y5hVar = new y5h(this.y, this.z, this.A, this.B, this.C, ja3Var);
        y5hVar.x = obj;
        return y5hVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[RETURN] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Float fValueOf;
        hc3 hc3Var = (hc3) this.x;
        byte b = this.w;
        woi woiVar = woi.a;
        if (b != 0) {
            if (b == 1 || b == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        yz yzVar = this.y;
        boolean zI = e77.i(yzVar.d(), b1d.e);
        b1d b1dVar = this.A;
        i53.A(hc3Var, null, null, new lb1(zI, (Object) yzVar, (Object) b1dVar, (ja3) null, (byte) 16), 3);
        lqd lqdVar = this.z;
        if (lqdVar != null) {
            c4b c4bVar = lqdVar.b;
            float f = b1dVar.a;
            float f2 = b1dVar.c;
            float fH = c4bVar.h() + lqdVar.f.h();
            int iH = c4bVar.h();
            int iH2 = lqdVar.a.h();
            if (this.C) {
                float f3 = fH - f2;
                f2 = fH - f;
                f = f3;
            }
            float f4 = this.B;
            float f5 = f - f4;
            if (f5 < iH2) {
                fValueOf = Float.valueOf(f5);
            } else {
                float f6 = f2 + f4;
                fValueOf = f6 > ((float) (iH2 + iH)) ? Float.valueOf(f6 - iH) : null;
            }
            Integer numValueOf = fValueOf != null ? Integer.valueOf((int) fValueOf.floatValue()) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                jc3 jc3Var = jc3.q;
                this.x = null;
                if (zI) {
                    this.w = (byte) 1;
                    if (vbb.L0(lqdVar, iIntValue - lqdVar.a.h(), this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    this.w = (byte) 2;
                    if (lqdVar.f(iIntValue, new x3g(7, null), this) == jc3Var) {
                        return jc3Var;
                    }
                }
            }
        }
        return woiVar;
    }
}
