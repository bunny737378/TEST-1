package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ulb implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;

    public /* synthetic */ ulb(String str, String str2, String str3, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        String str2 = this.u;
        String str3 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.c("Accept", "application/json");
                kadVar.e(str3, "query", false);
                kadVar.e(str2, "searchProviders", false);
                kadVar.e(str, "searchTypes", false);
                break;
            case 1:
                kadVar.getClass();
                kadVar.e(str2, str3, false);
                kadVar.e(str, "type", false);
                break;
            default:
                kadVar.getClass();
                kadVar.d(str3, "type", false);
                kadVar.e(str2, "date_from", false);
                kadVar.e("full", "extended", false);
                kadVar.e("yes", "episode_watched_at", false);
                kadVar.e("yes", "include_all_episodes", false);
                kadVar.e("yes", "memos", false);
                kadVar.e(str, "allow_rewatch", false);
                break;
        }
        return woiVar;
    }
}
