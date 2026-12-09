package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e59 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ i59 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e59(i59 i59Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = i59Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = (String) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((e59) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                e59 e59Var = new e59(this.z, this.A, ja3Var, (byte) 0);
                e59Var.y = obj;
                return e59Var;
            default:
                e59 e59Var2 = new e59(this.z, this.A, ja3Var, (byte) 1);
                e59Var2.y = obj;
                return e59Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.A;
        i59 i59Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str2 = (String) this.y;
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
                ao8 ao8Var = i59Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var = ao8Var.a;
                Object objE = bm2Var.e(qo6.b, "users/{username}/followers", new wn8(str, str2, 50, (byte) 1), new df7(bm2Var, (byte) 17), this);
                return objE == jc3Var ? jc3Var : objE;
            default:
                String str3 = (String) this.y;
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
                ao8 ao8Var2 = i59Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var2 = ao8Var2.a;
                Object objE2 = bm2Var2.e(qo6.b, "users/{username}/following", new wn8(str, str3, 50, (byte) 0), new df7(bm2Var2, (byte) 18), this);
                return objE2 == jc3Var ? jc3Var : objE2;
        }
    }
}
