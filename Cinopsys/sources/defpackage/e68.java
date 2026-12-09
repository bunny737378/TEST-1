package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e68 extends ojg implements vt5 {
    public final /* synthetic */ u68 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e68(u68 u68Var, String str, String str2, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = u68Var;
        this.B = str;
        this.C = str2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                e68 e68Var = new e68(this.A, this.B, this.C, ja3Var, (byte) 0);
                e68Var.y = iIntValue;
                e68Var.z = iIntValue2;
                return e68Var.x(woiVar);
            default:
                e68 e68Var2 = new e68(this.A, this.B, this.C, ja3Var, (byte) 1);
                e68Var2.y = iIntValue;
                e68Var2.z = iIntValue2;
                return e68Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        u68 u68Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                int i2 = this.z;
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
                ydi ydiVar = u68Var.h;
                this.y = i;
                this.z = i2;
                this.x = true;
                Object objD = ydi.d(ydiVar, this.B, this.C, i, i2, this);
                return objD == jc3Var ? jc3Var : objD;
            default:
                int i3 = this.y;
                int i4 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar2 = u68Var.h;
                this.y = i3;
                this.z = i4;
                this.x = true;
                Object objD2 = ydi.d(ydiVar2, this.B, this.C, i3, i4, this);
                return objD2 == jc3Var ? jc3Var : objD2;
        }
    }
}
