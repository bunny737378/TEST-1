package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kgh extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ qgh y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kgh(qgh qghVar, String str, String str2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = qghVar;
        this.z = str;
        this.A = str2;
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
        return ((kgh) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new kgh(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new kgh(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.A;
        String str2 = this.z;
        jc3 jc3Var = jc3.q;
        qgh qghVar = this.y;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    mv9 mv9Var = qghVar.e;
                    this.x = (byte) 1;
                    obj = leg.M0(this, new kb8(str2, ja3Var, (byte) 11), mv9Var.a, true, false);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p0a p0aVar = (p0a) obj;
                if (p0aVar == null || (num = p0aVar.a) == null) {
                    return woiVar;
                }
                int iIntValue = num.intValue();
                jhh jhhVar = qghVar.a;
                this.x = (byte) 2;
                if (jhhVar.i(iIntValue, this, str) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    ate ateVar = qghVar.d;
                    this.x = (byte) 1;
                    obj = ateVar.p(str2, this);
                    if (obj != jc3Var) {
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
                d26.N(obj);
                Integer num2 = (Integer) obj;
                if (num2 == null) {
                    return woiVar;
                }
                int iIntValue2 = num2.intValue();
                jhh jhhVar2 = qghVar.a;
                this.x = (byte) 2;
                if (jhhVar2.j(iIntValue2, this, str) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
