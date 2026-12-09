package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y8c implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ yec u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ y8c(mx6 mx6Var, yec yecVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = yecVar;
        this.v = e4aVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        yec yecVar = this.u;
        e4a e4aVar = this.v;
        mx6 mx6Var = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                a1a a1aVar = (a1a) ql2.N0(((Number) obj).intValue(), mx6Var);
                if (a1aVar != null) {
                    float f = h9c.a;
                    if (a1aVar != ((lcc) e4aVar.getValue()).o0) {
                        yecVar.B(new qzb(a1aVar));
                    }
                }
                break;
            case 1:
                i1f i1fVar = (i1f) ql2.N0(((Number) obj).intValue(), mx6Var);
                if (i1fVar != null) {
                    float f2 = h9c.a;
                    if (i1fVar != ((lcc) e4aVar.getValue()).p0) {
                        yecVar.B(new vzb(i1fVar));
                    }
                }
                break;
            default:
                i1f i1fVar2 = (i1f) ql2.N0(((Number) obj).intValue(), mx6Var);
                if (i1fVar2 != null) {
                    float f3 = h9c.a;
                    if (i1fVar2 != ((lcc) e4aVar.getValue()).q0) {
                        yecVar.B(new hzb(i1fVar2));
                    }
                }
                break;
        }
        return woiVar;
    }
}
