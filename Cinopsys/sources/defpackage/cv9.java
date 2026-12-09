package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class cv9 extends ojg implements ut5 {
    public final /* synthetic */ mv9 A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv9(long j, long j2, mv9 mv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = j2;
        this.A = mv9Var;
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
        }
        return ((cv9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                cv9 cv9Var = new cv9(this.y, this.z, this.A, ja3Var, (byte) 0);
                cv9Var.x = obj;
                return cv9Var;
            default:
                cv9 cv9Var2 = new cv9(this.y, this.z, this.A, ja3Var, (byte) 1);
                cv9Var2.x = obj;
                return cv9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.z;
        long j2 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM movies\n        WHERE (\n           metadata_refreshed_at IS NULL\n           OR (\n               (release_date IS NULL OR release_date = '' OR release_date > date('now', '-90 days'))\n               AND metadata_refreshed_at < ?\n           )\n           OR metadata_refreshed_at < ?\n        ) AND (\n    movies.watch_state != 'DEFAULT' OR movies.user_rating IS NOT NULL OR COALESCE(movies.plays, 0) > 0\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = movies.backend_id AND h.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = movies.backend_id AND f.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = movies.backend_id AND c.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = movies.backend_id AND n.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = movies.backend_id AND l.media_type = 'MOVIE')\n)\n        ORDER BY\n            CASE\n                WHEN COALESCE(plays, 0) > 0 OR watch_state = 'WATCHED' THEN 0\n                WHEN user_rating IS NOT NULL THEN 1\n                ELSE 2\n            END,\n            metadata_refreshed_at IS NOT NULL,\n            COALESCE(metadata_refreshed_at, 0),\n            backend_id\n        LIMIT ?\n        ");
                try {
                    jjdVarF0.e(1, j2);
                    jjdVarF0.e(2, j);
                    jjdVarF0.e(3, 200L);
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_id");
                    int iP3 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF0, "imdb_id");
                    int iP5 = dtk.p(jjdVarF0, "slug");
                    int iP6 = dtk.p(jjdVarF0, "title");
                    int iP7 = dtk.p(jjdVarF0, "year");
                    int iP8 = dtk.p(jjdVarF0, "watch_state");
                    int iP9 = dtk.p(jjdVarF0, "user_rating");
                    int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
                    int iP11 = dtk.p(jjdVarF0, "watched_at");
                    int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
                    int iP13 = dtk.p(jjdVarF0, "rated_at");
                    int iP14 = dtk.p(jjdVarF0, "updated_at");
                    int iP15 = dtk.p(jjdVarF0, "runtime");
                    int iP16 = dtk.p(jjdVarF0, "rating");
                    int iP17 = dtk.p(jjdVarF0, "release_date");
                    int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
                    int iP19 = dtk.p(jjdVarF0, "plays");
                    int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
                    int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j3 = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                        String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                        String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                        String strL4 = jjdVarF0.L(iP6);
                        Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                        d3j d3jVarR = hi2.r(jjdVarF0.L(iP8));
                        Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                        Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                        String strL5 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        String strL6 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                        String strL7 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                        long j4 = jjdVarF0.getLong(iP14);
                        int i = iP15;
                        Integer num4 = jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i));
                        iP16 = iP16;
                        Double d2 = jjdVarF0.isNull(iP16) ? null : new Double(jjdVarF0.getDouble(iP16));
                        iP17 = iP17;
                        String strL8 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        int i2 = iP18;
                        Long l = jjdVarF0.isNull(i2) ? null : new Long(jjdVarF0.getLong(i2));
                        iP18 = i2;
                        int i3 = iP19;
                        int i4 = (int) jjdVarF0.getLong(i3);
                        iP19 = i3;
                        int i5 = iP20;
                        iP20 = i5;
                        int i6 = iP21;
                        arrayList.add(new n0a(j3, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL5, strL6, strL7, j4, num4, d2, strL8, l, i4, ((int) jjdVarF0.getLong(i5)) != 0, ((int) jjdVarF0.getLong(i6)) != 0));
                        iP4 = iP4;
                        iP21 = i6;
                        iP = iP;
                        iP2 = iP2;
                        iP3 = iP3;
                        iP15 = i;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM movies WHERE (\n    metadata_refreshed_at IS NULL\n    OR metadata_refreshed_at < ?\n    OR ((release_date IS NULL OR release_date = '' OR release_date > date('now'))\n        AND metadata_refreshed_at < ?)\n) AND (\n    movies.watch_state != 'DEFAULT' OR movies.user_rating IS NOT NULL OR COALESCE(movies.plays, 0) > 0\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = movies.backend_id AND h.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = movies.backend_id AND f.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = movies.backend_id AND c.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = movies.backend_id AND n.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = movies.backend_id AND l.media_type = 'MOVIE')\n)");
                try {
                    jjdVarF1.e(1, j2);
                    jjdVarF1.e(2, j);
                    int iP22 = dtk.p(jjdVarF1, "id");
                    int iP23 = dtk.p(jjdVarF1, "backend_id");
                    int iP24 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP25 = dtk.p(jjdVarF1, "imdb_id");
                    int iP26 = dtk.p(jjdVarF1, "slug");
                    int iP27 = dtk.p(jjdVarF1, "title");
                    int iP28 = dtk.p(jjdVarF1, "year");
                    int iP29 = dtk.p(jjdVarF1, "watch_state");
                    int iP30 = dtk.p(jjdVarF1, "user_rating");
                    int iP31 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP32 = dtk.p(jjdVarF1, "watched_at");
                    int iP33 = dtk.p(jjdVarF1, "watchlisted_at");
                    int iP34 = dtk.p(jjdVarF1, "rated_at");
                    int iP35 = dtk.p(jjdVarF1, "updated_at");
                    int iP36 = dtk.p(jjdVarF1, "runtime");
                    int iP37 = dtk.p(jjdVarF1, "rating");
                    int iP38 = dtk.p(jjdVarF1, "release_date");
                    int iP39 = dtk.p(jjdVarF1, "metadata_refreshed_at");
                    int iP40 = dtk.p(jjdVarF1, "plays");
                    int iP41 = dtk.p(jjdVarF1, "watchlist_remote_confirmed");
                    int iP42 = dtk.p(jjdVarF1, "rating_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j5 = jjdVarF1.getLong(iP22);
                        String strL9 = jjdVarF1.L(iP23);
                        Integer num5 = jjdVarF1.isNull(iP24) ? null : new Integer((int) jjdVarF1.getLong(iP24));
                        String strL10 = jjdVarF1.isNull(iP25) ? null : jjdVarF1.L(iP25);
                        String strL11 = jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26);
                        String strL12 = jjdVarF1.L(iP27);
                        Integer num6 = jjdVarF1.isNull(iP28) ? null : new Integer((int) jjdVarF1.getLong(iP28));
                        String strL13 = jjdVarF1.L(iP29);
                        hi2 hi2Var = this.A.c;
                        d3j d3jVarR2 = hi2.r(strL13);
                        Integer num7 = jjdVarF1.isNull(iP30) ? null : new Integer((int) jjdVarF1.getLong(iP30));
                        Double d3 = jjdVarF1.isNull(iP31) ? null : new Double(jjdVarF1.getDouble(iP31));
                        String strL14 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        String strL15 = jjdVarF1.isNull(iP33) ? null : jjdVarF1.L(iP33);
                        String strL16 = jjdVarF1.isNull(iP34) ? null : jjdVarF1.L(iP34);
                        long j6 = jjdVarF1.getLong(iP35);
                        int i7 = iP36;
                        Integer num8 = jjdVarF1.isNull(i7) ? null : new Integer((int) jjdVarF1.getLong(i7));
                        int i8 = iP37;
                        Double d4 = jjdVarF1.isNull(i8) ? null : new Double(jjdVarF1.getDouble(i8));
                        iP38 = iP38;
                        String strL17 = jjdVarF1.isNull(iP38) ? null : jjdVarF1.L(iP38);
                        iP39 = iP39;
                        Long l2 = jjdVarF1.isNull(iP39) ? null : new Long(jjdVarF1.getLong(iP39));
                        int i9 = iP40;
                        int i10 = (int) jjdVarF1.getLong(i9);
                        iP40 = i9;
                        int i11 = iP41;
                        iP41 = i11;
                        int i12 = iP42;
                        arrayList2.add(new n0a(j5, strL9, num5, strL10, strL11, strL12, num6, d3jVarR2, num7, d3, strL14, strL15, strL16, j6, num8, d4, strL17, l2, i10, ((int) jjdVarF1.getLong(i11)) != 0, ((int) jjdVarF1.getLong(i12)) != 0));
                        iP25 = iP25;
                        iP36 = i7;
                        iP37 = i8;
                        iP42 = i12;
                        iP22 = iP22;
                        iP23 = iP23;
                        iP24 = iP24;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
