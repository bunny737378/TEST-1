package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k9i(byte b, int i, int i2, Object obj) {
        this.q = b;
        this.u = i;
        this.v = i2;
        this.t = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        byte b2 = this.v;
        int i = this.u;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.e(ee6.h(kadVar, "id", (String) obj2, false, i), "page", false);
                kadVar.e(Integer.valueOf(b2), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.e(ee6.h(kadVar2, "id", (String) obj2, false, i), "page", false);
                kadVar2.e(Integer.valueOf(b2), "limit", false);
                kadVar2.e("full,images", "extended", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.e(ee6.h(kadVar3, "id", (String) obj2, false, i), "page", false);
                kadVar3.e(Integer.valueOf(b2), "limit", false);
                kadVar3.e("full,images", "extended", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.e(ee6.h(kadVar4, "id", (String) obj2, false, i), "page", false);
                kadVar4.e(Integer.valueOf(b2), "limit", false);
                kadVar4.e("full,images", "extended", false);
                break;
            case 4:
                kad kadVar5 = (kad) obj;
                kadVar5.e(ee6.h(kadVar5, "id", (String) obj2, false, i), "page", false);
                kadVar5.e(Integer.valueOf(b2), "limit", false);
                kadVar5.e("images", "extended", false);
                break;
            case 5:
                kad kadVar6 = (kad) obj;
                kadVar6.e(ee6.h(kadVar6, "id", (String) obj2, false, i), "page", false);
                kadVar6.e(Integer.valueOf(b2), "limit", false);
                kadVar6.e("images", "extended", false);
                break;
            case 6:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.d((String) obj2, "id", false);
                kadVar7.e("added", "sort_by", false);
                kadVar7.e("desc", "sort_how", false);
                kadVar7.e(cg5.g(i, kadVar7, "page", false, b2), "limit", false);
                kadVar7.e("full,images,metadata", "extended", false);
                break;
            case 7:
                kad kadVar8 = (kad) obj;
                kadVar8.e(ee6.h(kadVar8, "id", (String) obj2, false, i), "page", false);
                kadVar8.e(Integer.valueOf(b2), "limit", false);
                kadVar8.e("full,images", "extended", false);
                break;
            case 8:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.d((String) obj2, "id", false);
                kadVar9.e("added", "sort_by", false);
                kadVar9.e("desc", "sort_how", false);
                kadVar9.e(cg5.g(i, kadVar9, "page", false, b2), "limit", false);
                kadVar9.e("full,images", "extended", false);
                break;
            case 9:
                kad kadVar10 = (kad) obj;
                kadVar10.e(ee6.h(kadVar10, "id", (String) obj2, false, i), "page", false);
                kadVar10.e(Integer.valueOf(b2), "limit", false);
                kadVar10.e("full,images", "extended", false);
                break;
            case 10:
                kad kadVar11 = (kad) obj;
                kadVar11.e(ee6.h(kadVar11, "id", (String) obj2, false, i), "page", false);
                kadVar11.e(Integer.valueOf(b2), "limit", false);
                kadVar11.e("full,vip", "extended", false);
                break;
            case 11:
                kad kadVar12 = (kad) obj;
                kadVar12.getClass();
                kadVar12.c("Cache-Control", "no-cache");
                kadVar12.d((String) obj2, "list_id", false);
                kadVar12.e(cg5.g(i, kadVar12, "page", false, b2), "limit", false);
                kadVar12.e("full,images", "extended", false);
                break;
            case 12:
                String str = (String) obj2;
                kad kadVar13 = (kad) obj;
                kadVar13.e(cg5.h(kadVar13, i, "page", false, b2), "limit", false);
                kadVar13.e("my_last_watched", "sort_by", false);
                kadVar13.e(str.equals("movies") ? "movie_level_1" : str.equals("episodes") ? "show_level_1,episode_level_1" : "movie_level_1,show_level_1,episode_level_1", "extended", false);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar14 = (kad) obj;
                kadVar14.e(cg5.h(kadVar14, i, "page", false, b2), "limit", false);
                kadVar14.e(e77.i((String) obj2, "movies") ? "movie_level_1,movie_level_2" : "show_level_1,show_level_2", "extended", false);
                break;
            default:
                Boolean bool = (Boolean) obj2;
                kad kadVar15 = (kad) obj;
                kadVar15.e(cg5.h(kadVar15, i, "page", false, b2), "limit", false);
                if (bool != null) {
                    kadVar15.e(bool, "is_long", false);
                }
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k9i(String str, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = i;
        this.v = i2;
    }
}
