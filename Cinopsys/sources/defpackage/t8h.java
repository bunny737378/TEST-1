package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t8h extends ojg implements vt5 {
    public boolean w;
    public /* synthetic */ sg5 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8h(long j, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = j;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        t8h t8hVar = new t8h(this.z, (ja3) obj3);
        t8hVar.x = (sg5) obj;
        t8hVar.y = obj2;
        return t8hVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        sg5 sg5Var = this.x;
        Object obj2 = this.y;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            if (((Boolean) obj2).booleanValue()) {
                int i = v8h.b;
                ba0Var = new ba0(new u8h(this.z, null), (byte) 11);
            } else {
                ba0Var = jp4.q;
            }
            this.x = null;
            this.y = null;
            this.w = true;
            Object objY = ual.y(sg5Var, ba0Var, this);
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
