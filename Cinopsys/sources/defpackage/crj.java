package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class crj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ o6k u;

    public /* synthetic */ crj(String str, o6k o6kVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = o6kVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        o6k o6kVar = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                nsh.n(kadVar, str);
                kadVar.h = edg.v0(kadVar.a.c(o6k.Companion.serializer(), o6kVar));
                break;
            default:
                kadVar.getClass();
                nsh.n(kadVar, str);
                kadVar.h = edg.v0(kadVar.a.c(o6k.Companion.serializer(), o6kVar));
                break;
        }
        return woiVar;
    }
}
