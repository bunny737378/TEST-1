package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class knc extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ snc y;
    public final /* synthetic */ qnc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ knc(snc sncVar, qnc qncVar, String str, Integer num, Integer num2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = sncVar;
        this.z = qncVar;
        this.A = str;
        this.B = num;
        this.C = num2;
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
        return ((knc) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new knc(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
            default:
                return new knc(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Integer num = this.C;
        Integer num2 = this.B;
        jc3 jc3Var = jc3.q;
        snc sncVar = this.y;
        qnc qncVar = this.z;
        switch (b) {
            case 0:
                w6j w6jVar = qncVar.g;
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2 || b2 == 3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean zF = sncVar.F();
                String str = sncVar.a;
                if (zF) {
                    this.x = (byte) 1;
                    if (w6jVar.J(this, str, true) != jc3Var) {
                        return woiVar;
                    }
                } else if (sncVar.C()) {
                    num2.getClass();
                    int iIntValue = num2.intValue();
                    num.getClass();
                    int iIntValue2 = num.intValue();
                    this.x = (byte) 2;
                    if (w6jVar.G(this.A, iIntValue, iIntValue2, true, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.x = (byte) 3;
                    if (w6jVar.V(this, str, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            default:
                lxc lxcVar = qncVar.f;
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2 || b3 == 3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean zF2 = sncVar.F();
                String str2 = sncVar.a;
                if (zF2) {
                    this.x = (byte) 1;
                    if (lxcVar.z(this, str2, true) != jc3Var) {
                        return woiVar;
                    }
                } else if (sncVar.C()) {
                    num2.getClass();
                    int iIntValue3 = num2.intValue();
                    num.getClass();
                    int iIntValue4 = num.intValue();
                    this.x = (byte) 2;
                    if (lxcVar.y(this.A, iIntValue3, iIntValue4, true, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.x = (byte) 3;
                    if (lxcVar.C(this, str2, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
        }
    }
}
