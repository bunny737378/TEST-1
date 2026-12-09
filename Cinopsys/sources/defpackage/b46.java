package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b46 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b46(Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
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
            case 2:
                break;
        }
        return ((b46) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.y;
        switch (b) {
            case 0:
                return new b46((c46) obj, ja3Var, (byte) 0);
            case 1:
                return new b46((hp3) obj, ja3Var, (byte) 1);
            case 2:
                return new b46((r92) obj, ja3Var, (byte) 2);
            default:
                return new b46((hdd) obj, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    Object objA = ((c46) obj2).a(this);
                    return objA == jc3Var ? jc3Var : objA;
                }
                if (z) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (((hp3) obj2).j(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    Object objC = ((r92) obj2).c(this);
                    return objC == jc3Var ? jc3Var : objC;
                }
                if (z3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                odd oddVar = ((hdd) obj2).a;
                this.x = true;
                Object objA2 = oddVar.a(this);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
