package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u6c extends ojg implements vt5 {
    public final /* synthetic */ z6c A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u6c(ja3 ja3Var, z6c z6cVar, String str, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = z6cVar;
        this.B = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.B;
        z6c z6cVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                u6c u6cVar = new u6c(ja3Var, z6cVar, str, (byte) 0);
                u6cVar.y = sg5Var;
                u6cVar.z = obj2;
                return u6cVar.x(woiVar);
            default:
                u6c u6cVar2 = new u6c(ja3Var, z6cVar, str, (byte) 1);
                u6cVar2.y = sg5Var;
                u6cVar2.z = obj2;
                return u6cVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        z6c z6cVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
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
                gu3 gu3Var = gu3.a;
                String strM = gu3.M();
                String string = tl8.A(gu3.N(), new zq3(1, 0, 0, 6)).toString();
                mv9 mv9Var = z6cVar.b;
                mv9Var.getClass();
                c83 c83VarD = jn4.D(mv9Var.a, new String[]{"genres", "movie_release_dates", "movies", "media_cache", "hidden_items"}, new bv9(this.B, strM, string, mv9Var, null, (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                gu3 gu3Var2 = gu3.a;
                String strM2 = gu3.M();
                mv9 mv9Var2 = z6cVar.b;
                mv9Var2.getClass();
                c83 c83VarD2 = jn4.D(mv9Var2.a, new String[]{"genres", "movie_release_dates", "movies", "media_cache", "hidden_items"}, new ev9(this.B, strM2, mv9Var2, null, (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
