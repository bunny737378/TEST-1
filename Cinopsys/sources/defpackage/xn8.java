package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xn8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ String u;

    public /* synthetic */ xn8(int i, String str, byte b) {
        this.q = b;
        this.t = i;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        String str = this.u;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.d(ee6.h(kadVar, "mediatype", str, false, i), "tmdb_id", false);
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                bvc.u(kadVar2, i, "movie_id", false);
                kadVar2.e(str, "language", false);
                return woiVar;
            case 2:
                kad kadVar3 = (kad) obj;
                bvc.u(kadVar3, i, "tv_id", false);
                kadVar3.e(str, "language", false);
                return woiVar;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.c("Cache-Control", "no-store");
                kadVar4.d(Integer.valueOf(i), "tv_id", false);
                kadVar4.e(str, "append_to_response", false);
                return woiVar;
            case 4:
                kad kadVar5 = (kad) obj;
                bvc.u(kadVar5, i, "tv_id", false);
                kadVar5.e(str, "include_image_language", false);
                return woiVar;
            case 5:
                kad kadVar6 = (kad) obj;
                bvc.u(kadVar6, i, "movie_id", false);
                kadVar6.e(str, "include_image_language", false);
                return woiVar;
            case 6:
                kad kadVar7 = (kad) obj;
                bvc.u(kadVar7, i, "tv_id", false);
                kadVar7.e(str, "include_video_language", false);
                return woiVar;
            case 7:
                kad kadVar8 = (kad) obj;
                bvc.u(kadVar8, i, "movie_id", false);
                kadVar8.e(str, "include_video_language", false);
                return woiVar;
            case 8:
                kad kadVar9 = (kad) obj;
                bvc.u(kadVar9, i, "tv_id", false);
                kadVar9.e(str, "language", false);
                return woiVar;
            case 9:
                kad kadVar10 = (kad) obj;
                bvc.u(kadVar10, i, "movie_id", false);
                kadVar10.e(str, "language", false);
                kadVar10.e(1, "page", false);
                return woiVar;
            case 10:
                kad kadVar11 = (kad) obj;
                bvc.u(kadVar11, i, "tv_id", false);
                kadVar11.e(str, "language", false);
                kadVar11.e(1, "page", false);
                return woiVar;
            case 11:
                kad kadVar12 = (kad) obj;
                bvc.u(kadVar12, i, "person_id", false);
                kadVar12.e(str, "language", false);
                return woiVar;
            case 12:
                kad kadVar13 = (kad) obj;
                kadVar13.d(ee6.h(kadVar13, "id", str, false, i), "season", false);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar14 = (kad) obj;
                kadVar14.d(ee6.h(kadVar14, "id", str, false, i), "season", false);
                kadVar14.e("full", "extended", false);
                return woiVar;
            case 14:
                kad kadVar15 = (kad) obj;
                kadVar15.e(cg5.h(kadVar15, i, "page", false, 30), "limit", false);
                kadVar15.e("images", "extended", false);
                kadVar15.c("Cache-Control", str);
                return woiVar;
            case 15:
                kad kadVar16 = (kad) obj;
                kadVar16.d(ee6.h(kadVar16, "id", str, false, i), "season", false);
                kadVar16.e("full", "extended", true);
                return woiVar;
            case 16:
                kad kadVar17 = (kad) obj;
                kadVar17.getClass();
                kadVar17.e(str, "sort", false);
                kadVar17.e(Integer.valueOf(i), "page", false);
                kadVar17.e(50, "limit", false);
                return woiVar;
            case 17:
                kad kadVar18 = (kad) obj;
                kadVar18.e(cg5.h(kadVar18, i, "page", false, 60), "limit", false);
                kadVar18.e(e77.i(str, "movies") ? "movie_level_1,movie_level_2" : "show_level_1,show_level_2", "extended", false);
                return woiVar;
            case 18:
                kad kadVar19 = (kad) obj;
                kadVar19.getClass();
                kadVar19.e(str, "from_date", false);
                kadVar19.e(Integer.valueOf(i), "page", false);
                kadVar19.e(1000, "limit", false);
                return woiVar;
            case 19:
                kad kadVar20 = (kad) obj;
                kadVar20.e(cg5.h(kadVar20, i, "page", false, 100), "limit", false);
                kadVar20.e(str, "from_date", false);
                return woiVar;
            default:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.e(2, i);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
        }
    }

    public /* synthetic */ xn8(String str, int i, byte b) {
        this.q = b;
        this.u = str;
        this.t = i;
    }
}
