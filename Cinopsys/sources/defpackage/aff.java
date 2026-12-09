package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aff implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ jcf u;

    public /* synthetic */ aff(long j, jcf jcfVar, byte b) {
        this.q = b;
        this.t = j;
        this.u = jcfVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        jcf jcfVar = this.u;
        kad kadVar = (kad) obj;
        ee6.p(kadVar, this.t, "listId", false);
        switch (b) {
            case 0:
                kadVar.h = edg.v0(kadVar.a.c(jcf.Companion.serializer(), jcfVar));
                break;
            default:
                kadVar.h = edg.v0(kadVar.a.c(jcf.Companion.serializer(), jcfVar));
                break;
        }
        return woiVar;
    }
}
