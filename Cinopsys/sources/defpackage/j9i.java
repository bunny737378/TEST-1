package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j9i(byte b, int i, int i2, String str, String str2) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        int i = this.v;
        String str = this.u;
        String str2 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "rating", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 1:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "rating", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 2:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "rating", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 3:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "rating", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(str2, "id", false);
                kadVar.d(str, "type", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
