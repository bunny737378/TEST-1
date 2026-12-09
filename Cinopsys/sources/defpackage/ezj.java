package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ezj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ azj u;

    public /* synthetic */ ezj(String str, azj azjVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = azjVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        azj azjVar = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.c("Idempotency-Key", str);
                if (azjVar != null) {
                    kadVar.h = edg.v0(kadVar.a.c(azj.Companion.serializer(), azjVar));
                }
                break;
            default:
                kadVar.getClass();
                kadVar.c("Idempotency-Key", str);
                kadVar.h = edg.v0(kadVar.a.c(azj.Companion.serializer(), azjVar));
                break;
        }
        return woiVar;
    }
}
