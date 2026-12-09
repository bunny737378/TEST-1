package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w6c extends ojg implements vt5 {
    public final /* synthetic */ boolean A;
    public boolean w;
    public /* synthetic */ sg5 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ z6c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6c(ja3 ja3Var, z6c z6cVar, boolean z) {
        super(3, ja3Var);
        this.z = z6cVar;
        this.A = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        w6c w6cVar = new w6c((ja3) obj3, this.z, this.A);
        w6cVar.x = (sg5) obj;
        w6cVar.y = obj2;
        return w6cVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        sg5 sg5Var = this.x;
        Object obj2 = this.y;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            k3b k3bVar = (k3b) obj2;
            boolean zBooleanValue = ((Boolean) k3bVar.q).booleanValue();
            boolean zBooleanValue2 = ((Boolean) k3bVar.t).booleanValue();
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            ate ateVar = this.z.c;
            ateVar.getClass();
            c83 c83VarD = jn4.D(ateVar.a, new String[]{"shows", "show_genre_concat", "media_cache", "hidden_items", "episodes"}, new qm3(strB, zBooleanValue, this.A ? 1 : 0, zBooleanValue2, (ja3) null));
            this.x = null;
            this.y = null;
            this.w = true;
            Object objY = ual.y(sg5Var, c83VarD, this);
            jc3 jc3Var = jc3.q;
            if (objY == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
