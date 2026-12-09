package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xa8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xa8(String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((xa8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        byte b2 = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                xa8 xa8Var = new xa8(str, b2, ja3Var, (byte) 0);
                xa8Var.x = obj;
                return xa8Var;
            case 1:
                xa8 xa8Var2 = new xa8(str, b2, ja3Var, (byte) 1);
                xa8Var2.x = obj;
                return xa8Var2;
            default:
                xa8 xa8Var3 = new xa8(str, b2, ja3Var, (byte) 2);
                xa8Var3.x = obj;
                return xa8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        byte b2 = this.z;
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM local_lists\n        WHERE REPLACE(REPLACE(LOWER(name), ' ', ''), '-', '') LIKE '%' || ? || '%'\n        ORDER BY\n            CASE\n                WHEN REPLACE(REPLACE(LOWER(name), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                ELSE 1\n            END,\n            name COLLATE NOCASE ASC\n        LIMIT ?\n    ");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.A(2, str);
                    jjdVarF0.e(3, b2);
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "local_id");
                    int iP3 = dtk.p(jjdVarF0, "backend_id");
                    int iP4 = dtk.p(jjdVarF0, "slug");
                    int iP5 = dtk.p(jjdVarF0, "name");
                    int iP6 = dtk.p(jjdVarF0, "description");
                    int iP7 = dtk.p(jjdVarF0, "privacy");
                    int iP8 = dtk.p(jjdVarF0, "display_numbers");
                    int iP9 = dtk.p(jjdVarF0, "allow_comments");
                    int iP10 = dtk.p(jjdVarF0, "sort_by");
                    int iP11 = dtk.p(jjdVarF0, "sort_how");
                    int iP12 = dtk.p(jjdVarF0, "share_link");
                    int iP13 = dtk.p(jjdVarF0, "item_count");
                    int iP14 = dtk.p(jjdVarF0, "created_at");
                    int iP15 = dtk.p(jjdVarF0, "updated_at");
                    int iP16 = dtk.p(jjdVarF0, "is_dynamic");
                    int iP17 = dtk.p(jjdVarF0, "has_local_order");
                    int iP18 = dtk.p(jjdVarF0, "list_type");
                    int iP19 = dtk.p(jjdVarF0, "media_type");
                    int iP20 = dtk.p(jjdVarF0, "show_progress");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        String strL2 = jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3);
                        String strL3 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                        String strL4 = jjdVarF0.L(iP5);
                        String strL5 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                        String strL6 = jjdVarF0.L(iP7);
                        int i = iP2;
                        int i2 = iP3;
                        boolean z = ((int) jjdVarF0.getLong(iP8)) != 0;
                        boolean z2 = ((int) jjdVarF0.getLong(iP9)) != 0;
                        String strL7 = jjdVarF0.L(iP10);
                        String strL8 = jjdVarF0.L(iP11);
                        String strL9 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                        int i3 = (int) jjdVarF0.getLong(iP13);
                        String strL10 = jjdVarF0.L(iP14);
                        int i4 = iP15;
                        String strL11 = jjdVarF0.L(i4);
                        int i5 = iP;
                        int i6 = iP16;
                        boolean z3 = ((int) jjdVarF0.getLong(i6)) != 0;
                        int i7 = iP17;
                        int i8 = iP4;
                        int i9 = iP18;
                        int i10 = iP19;
                        int i11 = iP20;
                        arrayList.add(new za8(j, strL, strL2, strL3, strL4, strL5, strL6, z, z2, strL7, strL8, strL9, i3, strL10, strL11, z3, ((int) jjdVarF0.getLong(i7)) != 0, jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9), jjdVarF0.isNull(i10) ? null : jjdVarF0.L(i10), ((int) jjdVarF0.getLong(i11)) != 0));
                        iP = i5;
                        iP15 = i4;
                        iP16 = i6;
                        iP18 = i9;
                        iP20 = i11;
                        iP19 = i10;
                        iP4 = i8;
                        iP17 = i7;
                        iP2 = i;
                        iP3 = i2;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT\n            m.backend_id                  AS backend_id,\n            m.tmdb_id                     AS tmdb_id,\n            COALESCE(mc.title, m.title)   AS title,\n            m.year                        AS year,\n            mc.poster_url                 AS poster_url,\n            mc.overview                   AS overview\n        FROM movies m\n        LEFT JOIN media_cache mc ON mc.backend_id = m.backend_id AND mc.media_type = 'MOVIE'\n        WHERE REPLACE(REPLACE(LOWER(m.title), ' ', ''), '-', '') LIKE '%' || ? || '%'\n           OR REPLACE(REPLACE(LOWER(mc.title), ' ', ''), '-', '') LIKE '%' || ? || '%'\n        ORDER BY\n            CASE\n                WHEN REPLACE(REPLACE(LOWER(m.title), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                WHEN REPLACE(REPLACE(LOWER(mc.title), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                ELSE 1\n            END,\n            m.title COLLATE NOCASE ASC\n        LIMIT ?\n    ");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.A(2, str);
                    jjdVarF1.A(3, str);
                    jjdVarF1.A(4, str);
                    jjdVarF1.e(5, b2);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new w0a(jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3)), jjdVarF1.L(0), jjdVarF1.L(2), jjdVarF1.isNull(4) ? null : jjdVarF1.L(4), jjdVarF1.isNull(5) ? null : jjdVarF1.L(5)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT\n            s.backend_id                  AS backend_id,\n            s.tmdb_id                     AS tmdb_id,\n            COALESCE(mc.title, s.title)   AS title,\n            s.english_title               AS englishTitle,\n            s.year                        AS year,\n            mc.poster_url                 AS poster_url,\n            mc.network                    AS network,\n            mc.overview                   AS overview,\n            s.is_anime                    AS is_anime,\n            s.anime_type                  AS anime_type,\n            s.aired_episodes              AS aired_episodes\n        FROM shows s\n        LEFT JOIN media_cache mc ON mc.backend_id = s.backend_id AND mc.media_type = 'SHOW'\n        WHERE REPLACE(REPLACE(LOWER(s.title), ' ', ''), '-', '') LIKE '%' || ? || '%'\n           OR REPLACE(REPLACE(LOWER(mc.title), ' ', ''), '-', '') LIKE '%' || ? || '%'\n           OR REPLACE(REPLACE(LOWER(s.english_title), ' ', ''), '-', '') LIKE '%' || ? || '%'\n        ORDER BY\n            CASE\n                WHEN REPLACE(REPLACE(LOWER(s.title), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                WHEN REPLACE(REPLACE(LOWER(mc.title), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                WHEN REPLACE(REPLACE(LOWER(s.english_title), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                ELSE 1\n            END,\n            s.title COLLATE NOCASE ASC\n        LIMIT ?\n    ");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.A(2, str);
                    jjdVarF2.A(3, str);
                    jjdVarF2.A(4, str);
                    jjdVarF2.A(5, str);
                    jjdVarF2.A(6, str);
                    jjdVarF2.e(7, b2);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList3.add(new a1f(jjdVarF2.L(0), jjdVarF2.isNull(1) ? null : new Integer((int) jjdVarF2.getLong(1)), jjdVarF2.L(2), jjdVarF2.isNull(3) ? null : jjdVarF2.L(3), jjdVarF2.isNull(4) ? null : new Integer((int) jjdVarF2.getLong(4)), jjdVarF2.isNull(5) ? null : jjdVarF2.L(5), jjdVarF2.isNull(6) ? null : jjdVarF2.L(6), jjdVarF2.isNull(7) ? null : jjdVarF2.L(7), ((int) jjdVarF2.getLong(8)) != 0, jjdVarF2.isNull(9) ? null : jjdVarF2.L(9), jjdVarF2.isNull(10) ? null : new Integer((int) jjdVarF2.getLong(10))));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
