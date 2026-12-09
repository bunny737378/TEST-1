package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ i48 v;

    public /* synthetic */ sdi(String str, String str2, i48 i48Var, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i48Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        i48 i48Var = this.v;
        String str = this.u;
        String str2 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "list_id", false);
                kadVar.h = edg.v0(kadVar.a.c(i48.Companion.serializer(), i48Var));
                break;
            default:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "list_id", false);
                kadVar.h = edg.v0(kadVar.a.c(i48.Companion.serializer(), i48Var));
                break;
        }
        return woiVar;
    }
}
