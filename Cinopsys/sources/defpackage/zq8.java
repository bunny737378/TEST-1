package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zq8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ String u;

    public /* synthetic */ zq8(byte b, long j, String str) {
        this.q = b;
        this.t = j;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        long j = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(Long.valueOf(j), "id", false);
                kadVar.h = edg.v0(kadVar.a.c(v39.Companion.serializer(), new v39(str)));
                break;
            case 1:
                kadVar.getClass();
                kadVar.d(Long.valueOf(j), "id", false);
                kadVar.h = edg.v0(kadVar.a.c(v39.Companion.serializer(), new v39(str)));
                break;
            case 2:
                ee6.p(kadVar, j, "id", false);
                kadVar.e(str, "cursor", false);
                kadVar.e(1000, "limit", false);
                kadVar.e("poster", "append_to_response", false);
                break;
            case 3:
                ee6.p(kadVar, j, "id", false);
                kadVar.d(str, "reaction_type", false);
                break;
            default:
                ee6.p(kadVar, j, "id", false);
                kadVar.d(str, "reaction_type", false);
                break;
        }
        return woiVar;
    }
}
