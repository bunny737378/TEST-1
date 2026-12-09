package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class udj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ uej t;

    public /* synthetic */ udj(uej uejVar, byte b) {
        this.q = b;
        this.t = uejVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        uej uejVar = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(uej.Companion.serializer(), uejVar));
                break;
            default:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(uej.Companion.serializer(), uejVar));
                break;
        }
        return woiVar;
    }
}
