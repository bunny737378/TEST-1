package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sof implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ uaf t;

    public /* synthetic */ sof(uaf uafVar, byte b) {
        this.q = b;
        this.t = uafVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        uaf uafVar = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(uaf.Companion.serializer(), uafVar));
                break;
            default:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(uaf.Companion.serializer(), uafVar));
                break;
        }
        return woiVar;
    }
}
