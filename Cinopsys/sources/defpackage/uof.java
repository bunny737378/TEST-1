package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uof implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ilf t;

    public /* synthetic */ uof(ilf ilfVar, byte b) {
        this.q = b;
        this.t = ilfVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ilf ilfVar = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(ilf.Companion.serializer(), ilfVar));
                break;
            default:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(ilf.Companion.serializer(), ilfVar));
                break;
        }
        return woiVar;
    }
}
