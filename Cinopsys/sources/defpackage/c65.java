package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c65 extends ojg implements vt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public boolean w;
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public final /* synthetic */ k65 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c65(k65 k65Var, String str, String str2, String str3, String str4, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = k65Var;
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.D = str4;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = this.C;
        String str2 = this.D;
        c65 c65Var = new c65(this.z, this.A, this.B, str, str2, (ja3) obj3);
        c65Var.x = iIntValue;
        c65Var.y = iIntValue2;
        return c65Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i = this.x;
        int i2 = this.y;
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        x9i x9iVar = this.z.g;
        this.x = i;
        this.y = i2;
        this.w = true;
        bm2 bm2Var = x9iVar.a;
        Object objE = bm2Var.e(qo6.b, "users/{id}/favorites/{type}/{sort_by}/{sort_how}", new nf(i, i2, this.A, this.B, this.C, this.D), new v9i(bm2Var, (byte) 4), this);
        jc3 jc3Var = jc3.q;
        return objE == jc3Var ? jc3Var : objE;
    }
}
