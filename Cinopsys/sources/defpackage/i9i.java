package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ i9i(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str, "id", false);
                break;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(str, "id", false);
                kadVar2.e("all", "extended", false);
                break;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.d(str, "id", false);
                break;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.d(str, "id", false);
                kadVar4.e("full", "extended", false);
                break;
            case 4:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.d(str, "id", false);
                kadVar5.e("full,images", "extended", true);
                break;
            case 5:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.d(str, "id", false);
                kadVar6.e("full,images", "extended", true);
                break;
            case 6:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.d(str, "id", false);
                break;
            case 7:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.d(str, "id", false);
                break;
            case 8:
                kad kadVar9 = (kad) obj;
                kadVar9.getClass();
                kadVar9.d(str, "id", false);
                kadVar9.e("full,images", "extended", true);
                break;
            case 9:
                kad kadVar10 = (kad) obj;
                kadVar10.getClass();
                kadVar10.d(str, "id", false);
                break;
            case 10:
                kad kadVar11 = (kad) obj;
                kadVar11.getClass();
                kadVar11.d(str, "id", false);
                break;
            case 11:
                kad kadVar12 = (kad) obj;
                kadVar12.getClass();
                kadVar12.d(str, "id", false);
                kadVar12.e("full,vip", "extended", false);
                break;
            case 12:
                kad kadVar13 = (kad) obj;
                kadVar13.getClass();
                kadVar13.d(str, "id", false);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar14 = (kad) obj;
                kadVar14.getClass();
                kadVar14.d(str, "id", false);
                break;
            case 14:
                kad kadVar15 = (kad) obj;
                kadVar15.getClass();
                kadVar15.d(str, "id", false);
                kadVar15.e("featured", "extended", false);
                break;
            case 15:
                kad kadVar16 = (kad) obj;
                kadVar16.getClass();
                kadVar16.d(str, "id", false);
                break;
            case 16:
                kad kadVar17 = (kad) obj;
                kadVar17.getClass();
                kadVar17.d(str, "type", false);
                break;
            case 17:
                kad kadVar18 = (kad) obj;
                kadVar18.getClass();
                kadVar18.d(str, "id", false);
                kadVar18.e("images", "extended", false);
                break;
            case 18:
                kad kadVar19 = (kad) obj;
                kadVar19.getClass();
                kadVar19.d(str, "id", false);
                kadVar19.e("full,vip", "extended", false);
                break;
            case 19:
                kad kadVar20 = (kad) obj;
                kadVar20.getClass();
                kadVar20.d(str, "id", false);
                kadVar20.e("all", "extended", false);
                break;
            case 20:
                kad kadVar21 = (kad) obj;
                kadVar21.getClass();
                kadVar21.d("me", "id", false);
                kadVar21.d(str, "list_id", false);
                break;
            case 21:
                kad kadVar22 = (kad) obj;
                kadVar22.getClass();
                kadVar22.d(str, "list_id", false);
                break;
            case 22:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                break;
            case 23:
                kad kadVar23 = (kad) obj;
                kadVar23.getClass();
                kadVar23.c("Authorization", "Bearer " + str);
                break;
            case 24:
                kad kadVar24 = (kad) obj;
                kadVar24.getClass();
                kadVar24.h = edg.v0(kadVar24.a.c(cyj.Companion.serializer(), new cyj(str)));
                break;
            case 25:
                kad kadVar25 = (kad) obj;
                kadVar25.getClass();
                kadVar25.e("person", "filter_type", false);
                kadVar25.e(str, "q", false);
                kadVar25.e(20, "limit", false);
                break;
            case 26:
                kad kadVar26 = (kad) obj;
                kadVar26.getClass();
                kadVar26.e(str, "type", false);
                break;
            case 27:
                kad kadVar27 = (kad) obj;
                kadVar27.getClass();
                kadVar27.e("list", "filter_type", false);
                kadVar27.e(str, "q", false);
                kadVar27.e(20, "limit", false);
                break;
            case 28:
                kad kadVar28 = (kad) obj;
                kadVar28.getClass();
                kadVar28.e(str, "lang", false);
                break;
            default:
                kad kadVar29 = (kad) obj;
                kadVar29.getClass();
                nsh.n(kadVar29, str);
                break;
        }
        return woiVar;
    }
}
