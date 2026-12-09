package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m6f {
    public final bm2 a;

    public m6f(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object b(m6f m6fVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, final String str8, String str9, Integer num, la3 la3Var, int i) {
        final String str10 = (i & 2) != 0 ? null : str;
        final String str11 = (i & 4) != 0 ? null : str2;
        final String str12 = (i & 8) != 0 ? null : str3;
        final String str13 = (i & 16) != 0 ? null : str4;
        final String str14 = (i & 32) != 0 ? null : str5;
        final String str15 = (i & 64) != 0 ? null : str6;
        final String str16 = (i & 128) != 0 ? null : str7;
        final String str17 = (i & 512) != 0 ? null : str9;
        final Integer num2 = (i & 1024) != 0 ? null : num;
        bm2 bm2Var = m6fVar.a;
        return bm2Var.e(qo6.b, "search/id", new gt5() { // from class: l6f
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("27f7338b20ff8ac1b24fe8a737217d707f5365d4a731bde4bf457a9b68c1563c", "client_id", false);
                kadVar.e(str10, "simkl", false);
                kadVar.e(str11, "tmdb", false);
                kadVar.e(str12, "tvdb", false);
                kadVar.e(str13, "imdb", false);
                kadVar.e(str14, "mal", false);
                kadVar.e(str15, "anidb", false);
                kadVar.e(str16, "anilist", false);
                kadVar.e(str8, "type", false);
                kadVar.e(str17, "title", false);
                kadVar.e(num2, "year", false);
                return woi.a;
            }
        }, new s69(bm2Var, (byte) 25), la3Var);
    }

    public static Object c(m6f m6fVar, String str, String str2, la3 la3Var) {
        bm2 bm2Var = m6fVar.a;
        return bm2Var.e(qo6.b, "search/{type}", new sq3(str, str2, (byte) 14), new s69(bm2Var, (byte) 26), la3Var);
    }

    public final Object a(String str, String str2, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        sq3 sq3Var = new sq3(str, str2, (byte) 16);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "anime/{id}", sq3Var, new s69(bm2Var, (byte) 22), la3Var);
    }
}
