package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zmc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Integer G;
    public final /* synthetic */ Double H;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zmc(qnc qncVar, String str, String str2, Integer num, String str3, Integer num2, Integer num3, String str4, Integer num4, Double d, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
        this.z = str;
        this.A = str2;
        this.B = num;
        this.C = str3;
        this.D = num2;
        this.E = num3;
        this.F = str4;
        this.G = num4;
        this.H = d;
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
        return ((zmc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new zmc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var, (byte) 0);
            default:
                return new zmc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = woi.a;
        jc3 jc3Var = jc3.q;
        qnc qncVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        ll2 ll2Var = qncVar.e;
                        String str = this.z;
                        String str2 = this.A;
                        Integer num = this.B;
                        String str3 = this.C;
                        Integer num2 = this.D;
                        Integer num3 = this.E;
                        String str4 = this.F;
                        Integer num4 = this.G;
                        Double d = this.H;
                        this.x = true;
                        if (ll2.d(ll2Var, str, str2, num, str3, num2, num3, str4, num4, d, this, 512) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused) {
                    qncVar.A(dni.a);
                    return obj2;
                }
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        k65 k65Var = qncVar.d;
                        String str5 = this.z;
                        String str6 = this.A;
                        Integer num5 = this.B;
                        String str7 = this.C;
                        Integer num6 = this.D;
                        Integer num7 = this.E;
                        String str8 = this.F;
                        Integer num8 = this.G;
                        Double d2 = this.H;
                        this.x = true;
                        if (k65.f(k65Var, str5, str6, num5, str7, num6, num7, str8, num8, d2, this, 512) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused2) {
                    qncVar.A(eni.a);
                    return obj2;
                }
        }
    }
}
