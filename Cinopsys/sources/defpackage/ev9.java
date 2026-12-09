package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ev9 extends ojg implements ut5 {
    public final /* synthetic */ mv9 A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ev9(String str, String str2, mv9 mv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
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
        return ((ev9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ev9 ev9Var = new ev9(this.y, this.z, this.A, ja3Var, (byte) 0);
                ev9Var.x = obj;
                return ev9Var;
            default:
                ev9 ev9Var2 = new ev9(this.y, this.z, this.A, ja3Var, (byte) 1);
                ev9Var2.x = obj;
                return ev9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = 4;
        int i2 = 3;
        int i3 = 0;
        String str = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            m.backend_id AS backendId, m.tmdb_id AS tmdbId, m.title AS title,\n            m.year AS year, m.imdb_id AS imdbId, m.watch_state AS watchState, m.user_rating AS userRating,\n            m.watched_at AS watchedAt, m.watchlisted_at AS watchlistedAt,\n            m.runtime AS runtime, m.rating AS rating, m.release_date AS releaseDate, m.plays AS plays,\n            mc.title AS cachedTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE((SELECT GROUP_CONCAT(g.genre_name) FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'), mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.release_date AS cachedReleaseDate,\n            (\n    SELECT rd.release_date FROM movie_release_dates rd\n    WHERE rd.tmdb_id = m.tmdb_id AND rd.media_type = 'movie' AND rd.iso_3166_1 = ?\n        AND rd.type IN (1, 2, 3)\n    ORDER BY rd.type DESC, rd.release_date\n    LIMIT 1\n) AS regionalReleaseDate\n        FROM movies m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR' AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHLIST'\n            AND m.release_date IS NOT NULL AND m.release_date >= ?\n            AND h.backend_id IS NULL\n        ORDER BY m.release_date ASC\n        LIMIT 50\n        ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new s0a(jjdVarF0.L(0), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.L(2), jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2)), jjdVarF0.isNull(i) ? null : jjdVarF0.L(i), hi2.r(jjdVarF0.L(5)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : jjdVarF0.L(7), jjdVarF0.isNull(8) ? null : jjdVarF0.L(8), jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9)), jjdVarF0.isNull(10) ? null : new Double(jjdVarF0.getDouble(10)), jjdVarF0.isNull(11) ? null : jjdVarF0.L(11), (int) jjdVarF0.getLong(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : new Integer((int) jjdVarF0.getLong(20)), jjdVarF0.isNull(21) ? null : jjdVarF0.L(21), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22)));
                        i = 4;
                        i2 = 3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT\n            m.backend_id AS backendId, m.tmdb_id AS tmdbId, m.title AS title,\n            m.year AS year, m.imdb_id AS imdbId, m.watch_state AS watchState, m.user_rating AS userRating,\n            m.watched_at AS watchedAt, m.watchlisted_at AS watchlistedAt,\n            m.runtime AS runtime, m.rating AS rating, m.release_date AS releaseDate, m.plays AS plays,\n            mc.title AS cachedTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE((SELECT GROUP_CONCAT(g.genre_name) FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'), mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.release_date AS cachedReleaseDate,\n            (\n    SELECT rd.release_date FROM movie_release_dates rd\n    WHERE rd.tmdb_id = m.tmdb_id AND rd.media_type = 'movie' AND rd.iso_3166_1 = ?\n        AND rd.type IN (1, 2, 3)\n    ORDER BY rd.type DESC, rd.release_date\n    LIMIT 1\n) AS regionalReleaseDate\n        FROM movies m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR' AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHLIST'\n            AND m.release_date IS NOT NULL\n            AND m.release_date >= ?\n            AND h.backend_id IS NULL\n        ORDER BY m.release_date ASC\n        ");
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.A(2, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(i3);
                        Integer num = jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1));
                        String strL2 = jjdVarF1.L(2);
                        Integer num2 = jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3));
                        String strL3 = jjdVarF1.isNull(4) ? null : jjdVarF1.L(4);
                        String strL4 = jjdVarF1.L(5);
                        hi2 hi2Var = this.A.c;
                        arrayList2 = arrayList2;
                        arrayList2.add(new s0a(strL, num, strL2, num2, strL3, hi2.r(strL4), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : jjdVarF1.L(7), jjdVarF1.isNull(8) ? null : jjdVarF1.L(8), jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : new Double(jjdVarF1.getDouble(10)), jjdVarF1.isNull(11) ? null : jjdVarF1.L(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.isNull(15) ? null : jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : new Integer((int) jjdVarF1.getLong(20)), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22)));
                        i3 = 0;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
