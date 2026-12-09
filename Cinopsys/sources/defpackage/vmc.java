package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vmc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ Double F;
    public final /* synthetic */ String G;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vmc(qnc qncVar, String str, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, String str4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
        this.z = str;
        this.A = str2;
        this.B = num;
        this.C = num2;
        this.D = str3;
        this.E = num3;
        this.F = d;
        this.G = str4;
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
        return ((vmc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new vmc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var, (byte) 0);
            default:
                return new vmc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var, (byte) 1);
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
                        Integer num2 = this.C;
                        String str3 = this.D;
                        Integer num3 = this.E;
                        Double d = this.F;
                        String str4 = this.G;
                        this.x = true;
                        if (ll2.b(ll2Var, str, str2, num, num2, str3, num3, d, str4, this, 256) == jc3Var) {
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
                        Integer num4 = this.B;
                        Integer num5 = this.C;
                        String str7 = this.D;
                        Integer num6 = this.E;
                        Double d2 = this.F;
                        String str8 = this.G;
                        this.x = true;
                        if (k65.c(k65Var, str5, str6, num4, num5, str7, num6, d2, str8, this, 256) == jc3Var) {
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
