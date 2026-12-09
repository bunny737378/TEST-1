package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o7c implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l76 t;
    public final /* synthetic */ i1f u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ o7c(l76 l76Var, i1f i1fVar, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = l76Var;
        this.u = i1fVar;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean zContains = false;
        e4a e4aVar = this.w;
        e4a e4aVar2 = this.v;
        i1f i1fVar = this.u;
        l76 l76Var = this.t;
        m0f m0fVar = (m0f) obj;
        switch (b) {
            case 0:
                m0fVar.getClass();
                String str = m0fVar.a;
                l76Var.a(0);
                int iOrdinal = i1fVar.ordinal();
                if (iOrdinal == 1) {
                    zContains = ((lcc) e4aVar2.getValue()).W0.contains(str);
                } else if (iOrdinal == 2) {
                    zContains = ((lcc) e4aVar2.getValue()).X0.contains(str);
                }
                e4aVar.setValue(n7b.j0(m0fVar, zContains));
                break;
            default:
                m0fVar.getClass();
                String str2 = m0fVar.a;
                l76Var.a(0);
                int iOrdinal2 = i1fVar.ordinal();
                if (iOrdinal2 == 1) {
                    zContains = ((lcc) e4aVar2.getValue()).Z0.contains(str2);
                } else if (iOrdinal2 == 2) {
                    zContains = ((lcc) e4aVar2.getValue()).a1.contains(str2);
                }
                e4aVar.setValue(n7b.j0(m0fVar, zContains));
                break;
        }
        return woiVar;
    }
}
