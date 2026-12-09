package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ yd6 u;

    public /* synthetic */ qdi(String str, yd6 yd6Var, byte b) {
        this.q = b;
        this.t = str;
        this.u = yd6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        yd6 yd6Var = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(str, "section", false);
                kadVar.h = edg.v0(kadVar.a.c(yd6.Companion.serializer(), yd6Var));
                break;
            default:
                kadVar.getClass();
                kadVar.d(str, "section", false);
                kadVar.h = edg.v0(kadVar.a.c(yd6.Companion.serializer(), yd6Var));
                break;
        }
        return woiVar;
    }
}
