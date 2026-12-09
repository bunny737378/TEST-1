package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f2j extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2j(Object obj, String str, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.B;
        Object obj4 = this.A;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                f2j f2jVar = new f2j((v2j) obj4, str, ja3Var, (byte) 0);
                f2jVar.y = iIntValue;
                f2jVar.z = iIntValue2;
                return f2jVar.x(woiVar);
            case 1:
                f2j f2jVar2 = new f2j((v2j) obj4, str, ja3Var, (byte) 1);
                f2jVar2.y = iIntValue;
                f2jVar2.z = iIntValue2;
                return f2jVar2.x(woiVar);
            default:
                f2j f2jVar3 = new f2j((u68) obj4, str, ja3Var, (byte) 2);
                f2jVar3.y = iIntValue;
                f2jVar3.z = iIntValue2;
                return f2jVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.B;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                int i2 = this.z;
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
                ydi ydiVar = ((v2j) obj2).b;
                int iC0 = ul8.c0(str);
                this.y = i;
                this.z = i2;
                this.x = true;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.b, "sync/history/movies/{movie_id}", new tdi(iC0, i, i2, (byte) 1), new wdi(bm2Var, (byte) 11), this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                int i3 = this.y;
                int i4 = this.z;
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
                ydi ydiVar2 = ((v2j) obj2).b;
                int iC1 = ul8.c0(str);
                this.y = i3;
                this.z = i4;
                this.x = true;
                bm2 bm2Var2 = ydiVar2.a;
                Object objE2 = bm2Var2.e(qo6.b, "sync/history/shows/{show_id}", new tdi(iC1, i3, i4, (byte) 0), new wdi(bm2Var2, (byte) 13), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            default:
                int i5 = this.y;
                int i6 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar3 = ((u68) obj2).h;
                this.y = i5;
                this.z = i6;
                this.x = true;
                bm2 bm2Var3 = ydiVar3.a;
                Object objE3 = bm2Var3.e(qo6.b, "users/{id}/lists", new vmh(str, i5, i6, (byte) 8), new wdi(bm2Var3, (byte) 15), this);
                return objE3 == jc3Var ? jc3Var : objE3;
        }
    }
}
