package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ int w;
    public final /* synthetic */ byte x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n9i(String str, String str2, String str3, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = str3;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.x;
        int i = this.w;
        String str = this.v;
        String str2 = this.u;
        String str3 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.d(str3, "id", false);
                kadVar.d(str2, "comment_type", false);
                kadVar.d(str, "type", false);
                kadVar.e("full,images", "extended", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                break;
            case 1:
                kadVar.getClass();
                kadVar.d(str3, "id", false);
                kadVar.d(str2, "sort_by", false);
                kadVar.d(str, "sort_how", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(str3, "id", false);
                kadVar.d(str2, "sort_by", false);
                kadVar.d(str, "sort_how", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
