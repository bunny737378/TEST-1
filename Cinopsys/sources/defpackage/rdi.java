package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rdi implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;

    public /* synthetic */ rdi(String str, String str2, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        String str2 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(str2, "user_id", false);
                kadVar.d(str, "list_id", false);
                break;
            case 1:
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.d(str2, "id", false);
                kadVar.e(str, "extended", false);
                break;
            case 2:
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.d(str2, "id", false);
                kadVar.e(str, "extended", false);
                break;
            case 3:
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.d(str2, "id", false);
                kadVar.e(str, "extended", false);
                break;
            case 4:
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(e3k.Companion.serializer(), new e3k(str2, str)));
                break;
            case 5:
                kadVar.getClass();
                kadVar.c("Authorization", "Bearer " + str2);
                kadVar.h = edg.v0(kadVar.a.c(wrj.Companion.serializer(), new wrj(str)));
                break;
            case 6:
                kadVar.getClass();
                kadVar.e(100, "limit", false);
                kadVar.e(str2, "sort_by", false);
                kadVar.e(str, "sort_dir", false);
                break;
            case 7:
                kadVar.getClass();
                kadVar.e(str2, "filter_type", false);
                kadVar.e(str, "q", false);
                kadVar.e(20, "limit", false);
                break;
            default:
                kadVar.getClass();
                kadVar.e(Boolean.TRUE, "compact", false);
                kadVar.e(5000, "limit", false);
                kadVar.e(str2, "after", false);
                kadVar.e(str, "from_date", false);
                break;
        }
        return woiVar;
    }
}
