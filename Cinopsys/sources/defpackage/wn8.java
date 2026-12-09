package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wn8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wn8(String str, String str2, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.v;
        String str = this.u;
        String str2 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str2, "username", false);
                kadVar.e(str, "cursor", false);
                kadVar.e(Integer.valueOf(b2), "limit", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(str2, "username", false);
                kadVar2.e(str, "cursor", false);
                kadVar2.e(Integer.valueOf(b2), "limit", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.d(str2, "id", false);
                kadVar3.d(str, "type", false);
                kadVar3.d("popular", "sort", false);
                kadVar3.e(cg5.g(1, kadVar3, "page", false, b2), "limit", false);
                kadVar3.e("images", "extended", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.d(str2, "id", false);
                kadVar4.d(str, "type", false);
                kadVar4.d("popular", "sort", false);
                kadVar4.e(cg5.g(1, kadVar4, "page", false, b2), "limit", false);
                kadVar4.e("images", "extended", false);
                break;
            default:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.d(str2, "type", false);
                kadVar5.e(str, "query", false);
                kadVar5.e(cg5.g(1, kadVar5, "page", false, b2), "limit", false);
                kadVar5.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }
}
