package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dnc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ Double E;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dnc(qnc qncVar, String str, String str2, Integer num, Integer num2, String str3, Double d, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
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
        return ((dnc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new dnc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 0);
            default:
                return new dnc(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 1);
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
                        vd6 vd6Var = qncVar.k;
                        String str = this.z;
                        String str2 = this.A;
                        Integer num = this.B;
                        Integer num2 = this.C;
                        String str3 = this.D;
                        Double d = this.E;
                        this.x = true;
                        if (vd6Var.f(str, str2, num, num2, str3, (32 & 32) != 0 ? null : d, (32 & 64) != 0, this) == jc3Var) {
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
                    qncVar.A(hni.a);
                    return obj2;
                }
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        vd6 vd6Var2 = qncVar.k;
                        String str4 = this.z;
                        String str5 = this.A;
                        Integer num3 = this.B;
                        Integer num4 = this.C;
                        String str6 = this.D;
                        Double d2 = this.E;
                        this.x = true;
                        if (vd6.e(vd6Var2, str4, str5, num3, num4, str6, d2, this, 64) == jc3Var) {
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
                    qncVar.A(jni.a);
                    return obj2;
                }
        }
    }
}
