package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yn8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ int v;
    public final /* synthetic */ String w;

    public /* synthetic */ yn8(String str, String str2, int i, String str3, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i;
        this.w = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.w;
        int i = this.v;
        String str2 = this.u;
        String str3 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str3, "username", false);
                kadVar.e(str2, "cursor", false);
                kadVar.e(Integer.valueOf(i), "limit", false);
                kadVar.e(str, "type", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(str3, "username", false);
                kadVar2.e(str2, "cursor", false);
                kadVar2.e(Integer.valueOf(i), "limit", false);
                kadVar2.e(str, "type", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.d("tmdb", "provider", false);
                kadVar3.d(str3, "type", false);
                kadVar3.d(str2, "id", false);
                kadVar3.e(str, "sort", false);
                kadVar3.e(cg5.g(30, kadVar3, "limit", false, i), "offset", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.d(str3, "user_id", false);
                kadVar4.d(str2, "list_id", false);
                kadVar4.d(str, "sort", false);
                kadVar4.e(cg5.g(i, kadVar4, "page", false, 30), "limit", false);
                kadVar4.e("full", "extended", false);
                break;
            case 4:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.d(str3, "id", false);
                kadVar5.d(str2, "sort", false);
                kadVar5.e(cg5.g(i, kadVar5, "page", false, 30), "limit", false);
                kadVar5.e("full", "extended", false);
                kadVar5.e(str, "language", false);
                break;
            default:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.d(str3, "id", false);
                kadVar6.d(str2, "sort", false);
                kadVar6.e(cg5.g(i, kadVar6, "page", false, 30), "limit", false);
                kadVar6.e("full", "extended", false);
                kadVar6.e(str, "language", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yn8(String str, String str2, String str3, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.w = str3;
        this.v = i;
    }
}
