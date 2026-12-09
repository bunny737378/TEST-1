package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eya extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qza y;
    public final /* synthetic */ ne6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eya(qza qzaVar, ne6 ne6Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = qzaVar;
        this.z = ne6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((eya) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        ne6 ne6Var = this.z;
        qza qzaVar = this.y;
        switch (b) {
            case 0:
                return new eya(qzaVar, ne6Var, ja3Var, (byte) 0);
            default:
                return new eya(qzaVar, ne6Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ne6 ne6Var = this.z;
        qza qzaVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w6j w6jVar = qzaVar.s;
                String str = ne6Var.a;
                String str2 = ne6Var.d;
                String str3 = ne6Var.e;
                String str4 = ne6Var.i;
                Integer num = ne6Var.m;
                Integer num2 = ne6Var.n;
                String str5 = ne6Var.b;
                this.x = true;
                return w6jVar.H(str, str2, str3, str4, num, num2, str5, true, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lxc lxcVar = qzaVar.m;
                String str6 = ne6Var.d;
                String str7 = ne6Var.e;
                String str8 = ne6Var.i;
                Integer num3 = ne6Var.m;
                Integer num4 = ne6Var.n;
                this.x = true;
                return lxcVar.A(this, num3, num4, str6, str7, str8) == jc3Var ? jc3Var : woiVar;
        }
    }
}
