package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    public /* synthetic */ tdi(int i, int i2, int i3, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = i3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        int i2 = this.u;
        int i3 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i3), "show_id", false);
                kadVar.e(Integer.valueOf(i2), "page", false);
                kadVar.e(Integer.valueOf(i), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i3), "movie_id", false);
                kadVar.e(Integer.valueOf(i2), "page", false);
                kadVar.e(Integer.valueOf(i), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
