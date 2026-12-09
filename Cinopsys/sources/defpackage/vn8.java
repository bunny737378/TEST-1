package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vn8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;

    public /* synthetic */ vn8(int i, String str, String str2, byte b) {
        this.q = b;
        this.t = i;
        this.u = str;
        this.v = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        String str2 = this.u;
        int i = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str2, "slug", false);
                kadVar.e(str, "cursor", false);
                kadVar.e(Integer.valueOf(i), "limit", false);
                kadVar.e("poster", "append_to_response", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                bvc.u(kadVar2, i, "year", false);
                kadVar2.d(str2, "month", false);
                kadVar2.d(str, "type", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                bvc.u(kadVar3, i, "tv_id", false);
                kadVar3.e(str2, "language", false);
                kadVar3.e(str, "append_to_response", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                bvc.u(kadVar4, i, "person_id", false);
                kadVar4.e(str2, "language", false);
                kadVar4.e(str, "append_to_response", false);
                break;
            case 4:
                kad kadVar5 = (kad) obj;
                bvc.u(kadVar5, i, "movie_id", false);
                kadVar5.e(str2, "language", false);
                kadVar5.e(str, "append_to_response", false);
                break;
            case 5:
                kad kadVar6 = (kad) obj;
                kadVar6.e(ee6.h(kadVar6, "time_window", str2, false, i), "page", false);
                kadVar6.c("Cache-Control", str);
                break;
            case 6:
                kad kadVar7 = (kad) obj;
                kadVar7.e(ee6.h(kadVar7, "time_window", str2, false, i), "page", false);
                kadVar7.c("Cache-Control", str);
                break;
            case 7:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.d(str2, "list_id", false);
                kadVar8.d(str, "sort", false);
                kadVar8.e(cg5.g(i, kadVar8, "page", false, 30), "limit", false);
                kadVar8.e("full", "extended", false);
                break;
            case 8:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.d(str2, "id", false);
                kadVar9.d(str, "type", false);
                kadVar9.e(cg5.g(i, kadVar9, "page", false, 100), "limit", false);
                kadVar9.e("full,images", "extended", true);
                break;
            case 9:
                kad kadVar10 = (kad) obj;
                kadVar10.getClass();
                kadVar10.d(str2, "type", false);
                kadVar10.e(str, "query", false);
                kadVar10.e(cg5.g(i, kadVar10, "page", false, 30), "limit", false);
                kadVar10.e("full,images", "extended", false);
                break;
            case 10:
                kad kadVar11 = (kad) obj;
                kadVar11.e(ee6.h(kadVar11, "type", str2, false, i), "page", false);
                kadVar11.e(30, "limit", false);
                kadVar11.e("images", "extended", false);
                kadVar11.c("Cache-Control", str);
                break;
            case 11:
                kad kadVar12 = (kad) obj;
                kadVar12.e(ee6.h(kadVar12, "type", str2, false, i), "page", false);
                kadVar12.e(30, "limit", false);
                kadVar12.e("images", "extended", false);
                kadVar12.c("Cache-Control", str);
                break;
            case 12:
                kad kadVar13 = (kad) obj;
                kadVar13.e(cg5.h(kadVar13, i, "page", false, 100), "limit", false);
                kadVar13.e(str2, "sort_by", false);
                kadVar13.e(str, "sort_dir", false);
                break;
            default:
                kad kadVar14 = (kad) obj;
                kadVar14.e(cg5.h(kadVar14, i, "page", false, 100), "limit", false);
                kadVar14.e(str2, "sort_by", false);
                kadVar14.e(str, "sort_dir", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vn8(String str, int i, String str2, byte b) {
        this.q = b;
        this.u = str;
        this.t = i;
        this.v = str2;
    }

    public /* synthetic */ vn8(String str, String str2, int i, byte b) {
        this.q = b;
        this.u = str;
        this.v = str2;
        this.t = i;
    }
}
