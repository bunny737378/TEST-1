package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class brj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ nmj u;

    public /* synthetic */ brj(String str, nmj nmjVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = nmjVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        nmj nmjVar = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                nsh.n(kadVar, str);
                kadVar.h = edg.v0(kadVar.a.c(nmj.Companion.serializer(), nmjVar));
                break;
            default:
                kadVar.getClass();
                nsh.n(kadVar, str);
                kadVar.h = edg.v0(kadVar.a.c(nmj.Companion.serializer(), nmjVar));
                break;
        }
        return woiVar;
    }
}
