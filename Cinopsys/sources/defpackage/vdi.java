package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vdi(int i, int i2, int i3, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = i3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.v;
        int i = this.u;
        int i2 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i2), "season_id", false);
                kadVar.e(Integer.valueOf(i), "page", false);
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i2), "episode_id", false);
                kadVar.e(Integer.valueOf(i), "page", false);
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
