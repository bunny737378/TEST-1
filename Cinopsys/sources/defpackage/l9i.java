package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l9i implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ String w;
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;

    public /* synthetic */ l9i(String str, int i, int i2, String str2, int i3, String str3) {
        this.t = str;
        this.u = i;
        this.v = i2;
        this.w = str2;
        this.x = i3;
        this.y = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.y;
        int i = this.x;
        String str2 = this.w;
        int i2 = this.v;
        int i3 = this.u;
        String str3 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.d(ee6.h(kadVar, "id", str3, false, i3), "season", false);
                kadVar.d(str2, "sort", false);
                kadVar.e(cg5.g(i2, kadVar, "page", false, i), "limit", false);
                kadVar.e("full", "extended", false);
                kadVar.e(str, "language", false);
                break;
            default:
                kad kadVar2 = (kad) obj;
                kadVar2.d(ee6.h(kadVar2, "id", str3, false, i3), "season", false);
                kadVar2.d(Integer.valueOf(i2), "episode", false);
                kadVar2.d(str2, "sort", false);
                kadVar2.e(cg5.g(i, kadVar2, "page", false, 30), "limit", false);
                kadVar2.e("full", "extended", false);
                kadVar2.e(str, "language", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ l9i(String str, int i, String str2, int i2, int i3, String str3) {
        this.t = str;
        this.u = i;
        this.w = str2;
        this.v = i2;
        this.x = i3;
        this.y = str3;
    }
}
