package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cd6 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ Double E;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ vd6 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cd6(vd6 vd6Var, String str, String str2, Integer num, Integer num2, String str3, Double d, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vd6Var;
        this.z = str;
        this.A = str2;
        this.B = num;
        this.C = num2;
        this.D = str3;
        this.E = d;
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
        }
        return ((cd6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new cd6(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 0);
            default:
                return new cd6(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return this.y.i(de6.v, this.z, this.A, this.B, this.C, this.D, this.E, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return this.y.i(de6.t, this.z, this.A, this.B, this.C, this.D, this.E, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
