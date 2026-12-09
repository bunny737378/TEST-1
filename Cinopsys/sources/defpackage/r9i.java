package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ byte u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r9i(int i, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        int i = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.e(Integer.valueOf(i), "page", false);
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 1:
                kadVar.e(cg5.h(kadVar, i, "page", false, b2), "limit", false);
                break;
            default:
                kadVar.e(cg5.h(kadVar, i, "page", false, b2), "limit", false);
                kadVar.e("preview", "extended", false);
                break;
        }
        return woiVar;
    }
}
