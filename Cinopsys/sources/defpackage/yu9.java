package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class yu9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ mv9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu9(String str, mv9 mv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = mv9Var;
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
            case 2:
                break;
        }
        return ((yu9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mv9 mv9Var = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                yu9 yu9Var = new yu9(str, mv9Var, ja3Var, (byte) 0);
                yu9Var.x = obj;
                return yu9Var;
            case 1:
                yu9 yu9Var2 = new yu9(str, mv9Var, ja3Var, (byte) 1);
                yu9Var2.x = obj;
                return yu9Var2;
            case 2:
                yu9 yu9Var3 = new yu9(str, mv9Var, ja3Var, (byte) 2);
                yu9Var3.x = obj;
                return yu9Var3;
            default:
                yu9 yu9Var4 = new yu9(str, mv9Var, ja3Var, (byte) 3);
                yu9Var4.x = obj;
                return yu9Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.y;
        n0a n0aVar = null;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE backend_id = ?");
                try {
                    jjdVarF0.A(1, str);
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
                    if (jjdVarF0.Z()) {
                        n0aVar = new n0a(jjdVarF0.getLong(iP), jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3)), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.L(iP6), jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7)), hi2.r(jjdVarF0.L(iP8)), jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9)), jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10)), jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11), jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12), jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13), jjdVarF0.getLong(iP14), jjdVarF0.isNull(iP15) ? null : new Integer((int) jjdVarF0.getLong(iP15)), jjdVarF0.isNull(iP16) ? null : new Double(jjdVarF0.getDouble(iP16)), jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17), jjdVarF0.isNull(iP18) ? null : new Long(jjdVarF0.getLong(iP18)), (int) jjdVarF0.getLong(iP19), ((int) jjdVarF0.getLong(iP20)) != 0, ((int) jjdVarF0.getLong(iP21)) != 0);
                    }
                    return n0aVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT\n            m.backend_id AS backendId, m.tmdb_id AS tmdbId, m.title AS title,\n            m.year AS year, m.imdb_id AS imdbId, m.watch_state AS watchState, m.user_rating AS userRating,\n            m.watched_at AS watchedAt, m.watchlisted_at AS watchlistedAt,\n            m.runtime AS runtime, m.rating AS rating, m.release_date AS releaseDate, m.plays AS plays,\n            mc.title AS cachedTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE((SELECT GROUP_CONCAT(g.genre_name) FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'), mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.release_date AS cachedReleaseDate,\n            (\n    SELECT rd.release_date FROM movie_release_dates rd\n    WHERE rd.tmdb_id = m.tmdb_id AND rd.media_type = 'movie' AND rd.iso_3166_1 = ?\n        AND rd.type IN (1, 2, 3)\n    ORDER BY rd.type DESC, rd.release_date\n    LIMIT 1\n) AS regionalReleaseDate\n        FROM movies m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR' AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHLIST' AND h.backend_id IS NULL\n        ORDER BY m.watchlisted_at DESC\n        LIMIT 50\n        ");
                try {
                    jjdVarF1.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new s0a(jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3)), jjdVarF1.isNull(4) ? null : jjdVarF1.L(4), hi2.r(jjdVarF1.L(5)), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : jjdVarF1.L(7), jjdVarF1.isNull(8) ? null : jjdVarF1.L(8), jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : new Double(jjdVarF1.getDouble(10)), jjdVarF1.isNull(11) ? null : jjdVarF1.L(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.isNull(15) ? null : jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : new Integer((int) jjdVarF1.getLong(20)), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM movies WHERE backend_id = ?");
                try {
                    jjdVarF2.A(1, str);
                    int iP22 = dtk.p(jjdVarF2, "id");
                    int iP23 = dtk.p(jjdVarF2, "backend_id");
                    int iP24 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP25 = dtk.p(jjdVarF2, "imdb_id");
                    int iP26 = dtk.p(jjdVarF2, "slug");
                    int iP27 = dtk.p(jjdVarF2, "title");
                    int iP28 = dtk.p(jjdVarF2, "year");
                    int iP29 = dtk.p(jjdVarF2, "watch_state");
                    int iP30 = dtk.p(jjdVarF2, "user_rating");
                    int iP31 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP32 = dtk.p(jjdVarF2, "watched_at");
                    int iP33 = dtk.p(jjdVarF2, "watchlisted_at");
                    int iP34 = dtk.p(jjdVarF2, "rated_at");
                    int iP35 = dtk.p(jjdVarF2, "updated_at");
                    int iP36 = dtk.p(jjdVarF2, "runtime");
                    int iP37 = dtk.p(jjdVarF2, "rating");
                    int iP38 = dtk.p(jjdVarF2, "release_date");
                    int iP39 = dtk.p(jjdVarF2, "metadata_refreshed_at");
                    int iP40 = dtk.p(jjdVarF2, "plays");
                    int iP41 = dtk.p(jjdVarF2, "watchlist_remote_confirmed");
                    int iP42 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    if (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP22);
                        String strL = jjdVarF2.L(iP23);
                        Integer num = jjdVarF2.isNull(iP24) ? null : new Integer((int) jjdVarF2.getLong(iP24));
                        String strL2 = jjdVarF2.isNull(iP25) ? null : jjdVarF2.L(iP25);
                        String strL3 = jjdVarF2.isNull(iP26) ? null : jjdVarF2.L(iP26);
                        String strL4 = jjdVarF2.L(iP27);
                        Integer num2 = jjdVarF2.isNull(iP28) ? null : new Integer((int) jjdVarF2.getLong(iP28));
                        String strL5 = jjdVarF2.L(iP29);
                        hi2 hi2Var = this.z.c;
                        n0aVar = new n0a(j, strL, num, strL2, strL3, strL4, num2, hi2.r(strL5), jjdVarF2.isNull(iP30) ? null : new Integer((int) jjdVarF2.getLong(iP30)), jjdVarF2.isNull(iP31) ? null : new Double(jjdVarF2.getDouble(iP31)), jjdVarF2.isNull(iP32) ? null : jjdVarF2.L(iP32), jjdVarF2.isNull(iP33) ? null : jjdVarF2.L(iP33), jjdVarF2.isNull(iP34) ? null : jjdVarF2.L(iP34), jjdVarF2.getLong(iP35), jjdVarF2.isNull(iP36) ? null : new Integer((int) jjdVarF2.getLong(iP36)), jjdVarF2.isNull(iP37) ? null : new Double(jjdVarF2.getDouble(iP37)), jjdVarF2.isNull(iP38) ? null : jjdVarF2.L(iP38), jjdVarF2.isNull(iP39) ? null : new Long(jjdVarF2.getLong(iP39)), (int) jjdVarF2.getLong(iP40), ((int) jjdVarF2.getLong(iP41)) != 0, ((int) jjdVarF2.getLong(iP42)) != 0);
                    }
                    return n0aVar;
                } finally {
                    jjdVarF2.close();
                }
            default:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT m.* FROM movies m\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR'\n            AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHLIST'\n        AND m.release_date IS NOT NULL\n        AND m.release_date >= ?\n        AND h.backend_id IS NULL\n        ORDER BY m.release_date ASC\n    ");
                try {
                    jjdVarF3.A(1, str);
                    int iP43 = dtk.p(jjdVarF3, "id");
                    int iP44 = dtk.p(jjdVarF3, "backend_id");
                    int iP45 = dtk.p(jjdVarF3, "tmdb_id");
                    int iP46 = dtk.p(jjdVarF3, "imdb_id");
                    int iP47 = dtk.p(jjdVarF3, "slug");
                    int iP48 = dtk.p(jjdVarF3, "title");
                    int iP49 = dtk.p(jjdVarF3, "year");
                    int iP50 = dtk.p(jjdVarF3, "watch_state");
                    int iP51 = dtk.p(jjdVarF3, "user_rating");
                    int iP52 = dtk.p(jjdVarF3, "user_rating_precise");
                    int iP53 = dtk.p(jjdVarF3, "watched_at");
                    int iP54 = dtk.p(jjdVarF3, "watchlisted_at");
                    int iP55 = dtk.p(jjdVarF3, "rated_at");
                    int iP56 = dtk.p(jjdVarF3, "updated_at");
                    int iP57 = dtk.p(jjdVarF3, "runtime");
                    int iP58 = dtk.p(jjdVarF3, "rating");
                    int iP59 = dtk.p(jjdVarF3, "release_date");
                    int iP60 = dtk.p(jjdVarF3, "metadata_refreshed_at");
                    int iP61 = dtk.p(jjdVarF3, "plays");
                    int iP62 = dtk.p(jjdVarF3, "watchlist_remote_confirmed");
                    int iP63 = dtk.p(jjdVarF3, "rating_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        long j2 = jjdVarF3.getLong(iP43);
                        String strL6 = jjdVarF3.L(iP44);
                        Integer num3 = jjdVarF3.isNull(iP45) ? null : new Integer((int) jjdVarF3.getLong(iP45));
                        String strL7 = jjdVarF3.isNull(iP46) ? null : jjdVarF3.L(iP46);
                        String strL8 = jjdVarF3.isNull(iP47) ? null : jjdVarF3.L(iP47);
                        String strL9 = jjdVarF3.L(iP48);
                        Integer num4 = jjdVarF3.isNull(iP49) ? null : new Integer((int) jjdVarF3.getLong(iP49));
                        String strL10 = jjdVarF3.L(iP50);
                        int i = iP43;
                        hi2 hi2Var2 = this.z.c;
                        d3j d3jVarR = hi2.r(strL10);
                        Integer num5 = jjdVarF3.isNull(iP51) ? null : new Integer((int) jjdVarF3.getLong(iP51));
                        Double d = jjdVarF3.isNull(iP52) ? null : new Double(jjdVarF3.getDouble(iP52));
                        String strL11 = jjdVarF3.isNull(iP53) ? null : jjdVarF3.L(iP53);
                        String strL12 = jjdVarF3.isNull(iP54) ? null : jjdVarF3.L(iP54);
                        String strL13 = jjdVarF3.isNull(iP55) ? null : jjdVarF3.L(iP55);
                        int i2 = iP56;
                        long j3 = jjdVarF3.getLong(i2);
                        int i3 = iP57;
                        Integer num6 = jjdVarF3.isNull(i3) ? null : new Integer((int) jjdVarF3.getLong(i3));
                        iP58 = iP58;
                        Double d2 = jjdVarF3.isNull(iP58) ? null : new Double(jjdVarF3.getDouble(iP58));
                        iP59 = iP59;
                        String strL14 = jjdVarF3.isNull(iP59) ? null : jjdVarF3.L(iP59);
                        int i4 = iP60;
                        Long l = jjdVarF3.isNull(i4) ? null : new Long(jjdVarF3.getLong(i4));
                        int i5 = iP61;
                        int i6 = (int) jjdVarF3.getLong(i5);
                        int i7 = iP62;
                        int i8 = iP63;
                        n0a n0aVar2 = new n0a(j2, strL6, num3, strL7, strL8, strL9, num4, d3jVarR, num5, d, strL11, strL12, strL13, j3, num6, d2, strL14, l, i6, ((int) jjdVarF3.getLong(i7)) != 0, ((int) jjdVarF3.getLong(i8)) != 0);
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(n0aVar2);
                        iP44 = iP44;
                        iP57 = i3;
                        iP56 = i2;
                        iP60 = i4;
                        iP61 = i5;
                        iP62 = i7;
                        iP63 = i8;
                        arrayList2 = arrayList3;
                        iP45 = iP45;
                        iP43 = i;
                        iP46 = iP46;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF3.close();
                }
        }
    }
}
