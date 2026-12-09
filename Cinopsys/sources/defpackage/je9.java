package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class je9 extends ojg implements vt5 {
    public final /* synthetic */ ff9 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je9(ja3 ja3Var, ff9 ff9Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = ff9Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        ff9 ff9Var = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                je9 je9Var = new je9(ja3Var, ff9Var, (byte) 0);
                je9Var.y = sg5Var;
                je9Var.z = obj2;
                return je9Var.x(woiVar);
            default:
                je9 je9Var2 = new je9(ja3Var, ff9Var, (byte) 1);
                je9Var2.y = sg5Var;
                je9Var2.z = obj2;
                return je9Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 2;
        ff9 ff9Var = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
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
                p28 p28Var = new p28(jn4.D(ff9Var.b.a, new String[]{"movies", "collected_items", "local_list_items"}, new va8(i, ja3Var, (byte) 27)), (byte) 3);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, p28Var, this) == jc3Var ? jc3Var : woiVar;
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
                p28 p28Var2 = new p28(jn4.D(ff9Var.c.a, new String[]{"shows", "episodes", "collected_items", "favourite_items", "seasons", "local_list_items"}, new pse(i, ja3Var, (byte) 11)), (byte) 4);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, p28Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
