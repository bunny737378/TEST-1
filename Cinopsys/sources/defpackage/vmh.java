package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vmh implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ String v;

    public /* synthetic */ vmh(int i, int i2, String str, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        int i2 = this.t;
        String str = this.v;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(Integer.valueOf(i2), "tv_id", false);
                kadVar.d(Integer.valueOf(i), "season_number", false);
                kadVar.e(str, "language", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(Integer.valueOf(i2), "tv_id", false);
                kadVar2.d(Integer.valueOf(i), "season_number", false);
                kadVar2.e(str, "language", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.e(ee6.h(kadVar3, "id", str, false, i2), "page", false);
                kadVar3.e(Integer.valueOf(i), "limit", false);
                kadVar3.e("full,images", "extended", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.d(ee6.h(kadVar4, "id", str, false, i2), "season", false);
                kadVar4.d(Integer.valueOf(i), "episode", false);
                kadVar4.e("full", "extended", false);
                break;
            case 4:
                kad kadVar5 = (kad) obj;
                kadVar5.d(ee6.h(kadVar5, "id", str, false, i2), "season", false);
                kadVar5.d(Integer.valueOf(i), "episode", false);
                break;
            case 5:
                kad kadVar6 = (kad) obj;
                kadVar6.e(ee6.h(kadVar6, "id", str, false, i2), "page", false);
                kadVar6.e(Integer.valueOf(i), "limit", false);
                kadVar6.e("full,vip", "extended", false);
                break;
            case 6:
                kad kadVar7 = (kad) obj;
                kadVar7.e(ee6.h(kadVar7, "id", str, false, i2), "page", false);
                kadVar7.e(Integer.valueOf(i), "limit", false);
                kadVar7.e("full,images", "extended", false);
                break;
            case 7:
                kad kadVar8 = (kad) obj;
                kadVar8.e(ee6.h(kadVar8, "id", str, false, i2), "page", false);
                kadVar8.e(Integer.valueOf(i), "limit", false);
                kadVar8.e("full,vip", "extended", false);
                break;
            default:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.c("Cache-Control", "no-cache");
                kadVar9.d(str, "id", false);
                kadVar9.e(cg5.g(i2, kadVar9, "page", false, i), "limit", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vmh(String str, int i, int i2, byte b) {
        this.q = b;
        this.v = str;
        this.t = i;
        this.u = i2;
    }
}
