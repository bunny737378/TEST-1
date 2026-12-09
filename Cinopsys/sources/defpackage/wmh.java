package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wmh implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ String w;

    public /* synthetic */ wmh(byte b, int i, int i2, int i3, String str) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = i3;
        this.w = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.w;
        int i = this.v;
        int i2 = this.u;
        int i3 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i3), "tv_id", false);
                kadVar.d(Integer.valueOf(i2), "season_number", false);
                kadVar.d(Integer.valueOf(i), "episode_number", false);
                kadVar.e(str, "language", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i3), "tv_id", false);
                kadVar.d(Integer.valueOf(i2), "season_number", false);
                kadVar.d(Integer.valueOf(i), "episode_number", false);
                kadVar.e(str, "language", false);
                break;
        }
        return woiVar;
    }
}
