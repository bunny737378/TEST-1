package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gah implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ go t;

    public /* synthetic */ gah(go goVar, byte b) {
        this.q = b;
        this.t = goVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        go goVar = this.t;
        switch (b) {
            case 0:
                if (((gk5) obj).a() && goVar != null) {
                    goVar.o(false);
                }
                break;
            case 1:
                if (((gk5) obj).a() && goVar != null) {
                    goVar.o(false);
                }
                break;
            case 2:
                vj5 vj5Var = (vj5) obj;
                if (goVar != null && ((Boolean) goVar.v.getValue()).booleanValue()) {
                    vj5Var.h(goVar.w);
                }
                break;
            default:
                if (((gk5) obj).a()) {
                    goVar.o(false);
                }
                break;
        }
        return woiVar;
    }
}
