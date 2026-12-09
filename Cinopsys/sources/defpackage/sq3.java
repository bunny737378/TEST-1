package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sq3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;

    public /* synthetic */ sq3(String str, String str2, byte b) {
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
        switch (b) {
            case 0:
                j8e.j((l8e) obj, str2 + ", " + str);
                break;
            case 1:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str2, "key", false);
                kadVar.e(str, "locale", false);
                break;
            case 2:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.b("code", str2);
                kadVar2.b("client_id", "3VvyGbulEvaQjDKX9L3gPm9Fdz4DtlPSirhdxlNL");
                kadVar2.b("code_verifier", str);
                kadVar2.b("redirect_uri", "https://cinopsysapp.com/auth/mdblist");
                kadVar2.b("grant_type", "authorization_code");
                break;
            case 3:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.d(str2, "mediatype", false);
                kadVar3.d(str, "id", false);
                kadVar3.d("tmdb", "provider", false);
                break;
            case 4:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.e(str2, "since", false);
                kadVar4.e(str, "cursor", false);
                kadVar4.e(1000, "limit", false);
                break;
            case 5:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                j8e.j(l8eVar, str2 + ". " + str);
                break;
            case 6:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.d(l8eVar2);
                j8e.j(l8eVar2, str2 + ". " + str);
                break;
            case 7:
                l8e l8eVar3 = (l8e) obj;
                l8eVar3.getClass();
                j8e.j(l8eVar3, str2);
                j8e.u(l8eVar3, str);
                break;
            case 8:
                l8e l8eVar4 = (l8e) obj;
                l8eVar4.getClass();
                j8e.j(l8eVar4, str2);
                j8e.u(l8eVar4, str);
                break;
            case 9:
                l8e l8eVar5 = (l8e) obj;
                l8eVar5.getClass();
                j8e.j(l8eVar5, str2);
                j8e.u(l8eVar5, str);
                break;
            case 10:
                l8e l8eVar6 = (l8e) obj;
                l8eVar6.getClass();
                j8e.j(l8eVar6, str2 + " " + str);
                break;
            case 11:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.d(str2, "type", false);
                kadVar5.d(str, "window", false);
                break;
            case 12:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.d(str2, "id", false);
                kadVar6.c("Cache-Control", str);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.d(str2, "id", false);
                kadVar7.c("Cache-Control", str);
                break;
            case 14:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.d(str2, "type", false);
                kadVar8.e(str, "q", false);
                kadVar8.e("full", "extended", false);
                kadVar8.e(cg5.g(1, kadVar8, "page", false, 50), "limit", false);
                break;
            case 15:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.d(str2, "id", false);
                kadVar9.c("Cache-Control", str);
                break;
            case 16:
                kad kadVar10 = (kad) obj;
                kadVar10.getClass();
                kadVar10.d(str2, "id", false);
                kadVar10.c("Cache-Control", str);
                break;
            case 17:
                kad kadVar11 = (kad) obj;
                kadVar11.getClass();
                kadVar11.d(str2, "id", false);
                kadVar11.c("Cache-Control", str);
                break;
            case 18:
                kad kadVar12 = (kad) obj;
                kadVar12.getClass();
                kadVar12.d(str2, "type", false);
                kadVar12.e("full", "extended", false);
                kadVar12.e(str, "date_from", false);
                break;
            case 19:
                kad kadVar13 = (kad) obj;
                kadVar13.getClass();
                kadVar13.e(str2, "date_from", false);
                kadVar13.e("full", "extended", false);
                kadVar13.e("yes", "episode_watched_at", false);
                kadVar13.e("yes", "include_all_episodes", false);
                kadVar13.e("yes", "memos", false);
                kadVar13.e(str, "allow_rewatch", false);
                break;
            case 20:
                kad kadVar14 = (kad) obj;
                kadVar14.getClass();
                kadVar14.e(str2, "query", false);
                kadVar14.e(1, "page", false);
                kadVar14.e(str, "language", false);
                break;
            case 21:
                kad kadVar15 = (kad) obj;
                kadVar15.getClass();
                kadVar15.e(str2, "query", false);
                kadVar15.e(1, "page", false);
                kadVar15.e(str, "language", false);
                break;
            case 22:
                kad kadVar16 = (kad) obj;
                kadVar16.getClass();
                kadVar16.d(str2, "external_id", false);
                kadVar16.e(str, "external_source", false);
                break;
            case 23:
                kad kadVar17 = (kad) obj;
                kadVar17.getClass();
                kadVar17.e(str2, "query", false);
                kadVar17.e(str, "language", false);
                kadVar17.e(1, "page", false);
                break;
            case 24:
                kad kadVar18 = (kad) obj;
                kadVar18.getClass();
                kadVar18.d(str2, "id", false);
                kadVar18.e("full", "extended", false);
                kadVar18.c("Cache-Control", str);
                break;
            case 25:
                kad kadVar19 = (kad) obj;
                kadVar19.getClass();
                kadVar19.d(str2, "id", false);
                kadVar19.d(str, "list_id", false);
                break;
            case 26:
                kad kadVar20 = (kad) obj;
                kadVar20.getClass();
                kadVar20.d(str2, "id", false);
                kadVar20.e("full", "extended", false);
                kadVar20.c("Cache-Control", str);
                break;
            case 27:
                kad kadVar21 = (kad) obj;
                kadVar21.getClass();
                kadVar21.d(str2, "type", false);
                kadVar21.e(str, "query", false);
                kadVar21.e(30, "limit", false);
                kadVar21.e("full,images", "extended", false);
                break;
            case 28:
                kad kadVar22 = (kad) obj;
                kadVar22.getClass();
                kadVar22.d(str2, "id", false);
                kadVar22.e("full,markdown", "extended", false);
                kadVar22.e(str, "language", false);
                break;
            default:
                kad kadVar23 = (kad) obj;
                kadVar23.getClass();
                kadVar23.c("Cache-Control", "no-cache");
                kadVar23.d(str2, "id", false);
                kadVar23.e(str, "extended", false);
                break;
        }
        return woiVar;
    }
}
