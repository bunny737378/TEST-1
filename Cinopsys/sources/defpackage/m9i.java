package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m9i(byte b, int i, int i2, int i3, String str) {
        this.q = b;
        this.t = str;
        this.u = i;
        this.v = i2;
        this.w = i3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        int i = this.v;
        int i2 = this.u;
        String str = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.d(ee6.h(kadVar, "id", str, false, i2), "season_id", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 1:
                kadVar.d(ee6.h(kadVar, "id", str, false, i2), "movie_id", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 2:
                kadVar.d(ee6.h(kadVar, "id", str, false, i2), "episode_id", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.d(ee6.h(kadVar, "id", str, false, i2), "show_id", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
