package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d8 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ dd3 C;
    public final /* synthetic */ byte w;
    public int x;
    public boolean y;
    public final /* synthetic */ t8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d8(t8 t8Var, int i, Object obj, dd3 dd3Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = t8Var;
        this.A = i;
        this.B = obj;
        this.C = dd3Var;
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
        return ((d8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new d8(this.z, this.A, (z8) this.B, this.C, ja3Var, (byte) 0);
            case 1:
                return new d8(this.z, this.A, (z8) this.B, this.C, ja3Var, (byte) 1);
            default:
                return new d8(this.z, this.A, (String) this.B, this.C, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        int i2;
        int i3;
        byte b = this.w;
        Object obj2 = this.B;
        int i4 = this.A;
        t8 t8Var = this.z;
        dd3 dd3Var = this.C;
        jc3 jc3Var = jc3.q;
        byte b2 = 0;
        byte b3 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    int iB = m8.B(dd3Var, s6.G);
                    k7 k7Var = t8Var.e;
                    String str = ((x8) ((z8) obj2)).e;
                    this.x = iB;
                    this.y = true;
                    Object objM0 = leg.M0(this, new c7(i4, str, ja3Var, b3), k7Var.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    obj = objM0;
                    i = iB;
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.x;
                    d26.N(obj);
                }
                return new Integer(i - ((List) obj).size());
            case 1:
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    int iB2 = m8.B(dd3Var, s6.H);
                    k7 k7Var2 = t8Var.e;
                    String str2 = ((w8) ((z8) obj2)).f;
                    this.x = iB2;
                    this.y = true;
                    Object objM1 = leg.M0(this, new c7(i4, str2, ja3Var, b2), k7Var2.a, true, false);
                    if (objM1 == jc3Var) {
                        return jc3Var;
                    }
                    obj = objM1;
                    i2 = iB2;
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = this.x;
                    d26.N(obj);
                }
                return new Integer(i2 - ((Number) obj).intValue());
            default:
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    int iB3 = m8.B(dd3Var, s6.F);
                    k7 k7Var3 = t8Var.e;
                    this.x = iB3;
                    this.y = true;
                    Object objM2 = leg.M0(this, new c7(i4, (String) obj2, ja3Var, (byte) 7), k7Var3.a, true, false);
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                    obj = objM2;
                    i3 = iB3;
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i3 = this.x;
                    d26.N(obj);
                }
                return new Integer(i3 - ((Number) obj).intValue());
        }
    }
}
