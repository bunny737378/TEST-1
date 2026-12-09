package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class use extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ use(byte b, int i, ja3 ja3Var, String str, boolean z) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = z;
        this.A = i;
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
        return ((use) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.A;
                use useVar = new use((byte) 0, z ? 1 : 0, ja3Var, this.y, this.z);
                useVar.x = obj;
                return useVar;
            default:
                boolean z2 = this.A;
                use useVar2 = new use((byte) 1, z2 ? 1 : 0, ja3Var, this.y, this.z);
                useVar2.x = obj;
                return useVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        boolean z = this.A;
        String str = this.y;
        int i = 1;
        int i2 = 2;
        boolean z2 = this.z;
        int i3 = 3;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            s.backend_id AS backendId, s.tmdb_id AS tmdbId, s.title AS title,\n            s.year AS year, s.imdb_id AS imdbId, s.rating AS rating, s.user_rating AS userRating,\n            s.runtime AS runtime, s.last_watched_at AS lastWatchedAt, COALESCE(ep.total_plays, 0) AS plays,\n            s.first_aired AS firstAired, s.is_anime AS isAnime, s.anime_type AS animeType,\n            mc.title AS cachedTitle, s.english_title AS englishTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.network AS network,\n            mc.first_aired AS cachedFirstAired,\n            COALESCE(ep.total_watched_aired, 0) AS calculatedCompleted,\n            COALESCE(ep.total_aired, 0) AS calculatedAired,\n            NULL AS calculatedUnaired,\n            s.status AS status\n        FROM shows s\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 AND ((e.first_aired IS NOT NULL AND e.first_aired <= ?) OR (e.is_watched = 1 AND e.show_backend_id IN (SELECT backend_id FROM shows WHERE anime_type = 'movie' AND COALESCE(aired_episodes, 1) = 1))) THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN ((e.first_aired IS NOT NULL AND e.first_aired <= ?) OR (e.is_watched = 1 AND e.show_backend_id IN (SELECT backend_id FROM shows WHERE anime_type = 'movie' AND COALESCE(aired_episodes, 1) = 1))) THEN 1 ELSE 0 END) AS total_aired,\n                SUM(e.plays) AS total_plays\n            FROM episodes e\n            LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n                AND hs.season_number = e.season_number\n                AND hs.section = 'PROGRESS_WATCHED'\n                AND hs.media_type = 'SEASON'\n            WHERE (? = 1 OR e.season_number > 0)\n              AND hs.backend_id IS NULL\n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE h_dropped.backend_id IS NULL\n          AND h_calendar.backend_id IS NULL\n          AND s.is_anime = ?\n          AND COALESCE(ep.total_aired, 0) > 0\n          AND COALESCE(ep.total_watched_aired, 0) >= COALESCE(ep.total_aired, 0)\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n        ");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.A(2, str);
                    jjdVarF0.e(3, z2 ? 1L : 0L);
                    jjdVarF0.e(4, z ? 1L : 0L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new p1f(jjdVarF0.L(0), jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i)), jjdVarF0.L(i2), jjdVarF0.isNull(i3) ? null : new Integer((int) jjdVarF0.getLong(i3)), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4), jjdVarF0.isNull(5) ? null : new Double(jjdVarF0.getDouble(5)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), jjdVarF0.isNull(8) ? null : jjdVarF0.L(8), (int) jjdVarF0.getLong(9), jjdVarF0.isNull(10) ? null : jjdVarF0.L(10), ((int) jjdVarF0.getLong(11)) != 0, jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21)), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22), jjdVarF0.isNull(23) ? null : jjdVarF0.L(23), (int) jjdVarF0.getLong(24), (int) jjdVarF0.getLong(25), jjdVarF0.isNull(26) ? null : new Integer((int) jjdVarF0.getLong(26)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(27) ? null : jjdVarF0.L(27)));
                        i = 1;
                        i2 = 2;
                        i3 = 3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT\n            s.backend_id AS backendId, s.tmdb_id AS tmdbId, s.title AS title,\n            s.year AS year, s.imdb_id AS imdbId, s.rating AS rating, s.user_rating AS userRating,\n            s.runtime AS runtime, s.last_watched_at AS lastWatchedAt, s.plays AS plays,\n            s.watchlisted_at AS watchlistedAt, s.first_aired AS firstAired,\n            s.completed_episodes AS completedEpisodes, s.aired_episodes AS airedEpisodes,\n            s.specials_completed AS specialsCompleted, s.is_anime AS isAnime, s.anime_type AS animeType,\n            mc.title AS cachedTitle, s.english_title AS englishTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.network AS network,\n            mc.first_aired AS cachedFirstAired,\n            CASE WHEN COALESCE(ep.total_dated, 0) > 0 THEN COALESCE(ep.total_aired, 0) END AS airedSoFar\n        FROM shows s\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired != '' THEN 1 ELSE 0 END) AS total_dated,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired != '' AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired\n            FROM episodes e\n            LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n                AND hs.season_number = e.season_number\n                AND hs.section = 'PROGRESS_WATCHED'\n                AND hs.media_type = 'SEASON'\n            WHERE (? = 1 OR e.season_number > 0)\n              AND hs.backend_id IS NULL\n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE s.is_in_watchlist = 1\n          AND h_dropped.backend_id IS NULL\n          AND h_calendar.backend_id IS NULL\n          AND s.is_anime = ?\n          AND NOT EXISTS (\n              SELECT 1 FROM episodes e\n              WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1\n                AND (? = 1 OR e.season_number > 0)\n          )\n        ORDER BY s.watchlisted_at DESC\n        ");
                try {
                    jjdVarF1.A(1, str);
                    long j = z2 ? 1L : 0L;
                    jjdVarF1.e(2, j);
                    jjdVarF1.e(3, z ? 1L : 0L);
                    jjdVarF1.e(4, j);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(0);
                        Integer num = jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1));
                        String strL2 = jjdVarF1.L(2);
                        Integer num2 = jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3));
                        String strL3 = jjdVarF1.isNull(4) ? null : jjdVarF1.L(4);
                        Double d = jjdVarF1.isNull(5) ? null : new Double(jjdVarF1.getDouble(5));
                        Integer num3 = jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6));
                        Integer num4 = jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7));
                        String strL4 = jjdVarF1.isNull(8) ? null : jjdVarF1.L(8);
                        int i4 = (int) jjdVarF1.getLong(9);
                        String strL5 = jjdVarF1.isNull(10) ? null : jjdVarF1.L(10);
                        String strL6 = jjdVarF1.isNull(11) ? null : jjdVarF1.L(11);
                        Integer num5 = jjdVarF1.isNull(12) ? null : new Integer((int) jjdVarF1.getLong(12));
                        Integer num6 = jjdVarF1.isNull(13) ? null : new Integer((int) jjdVarF1.getLong(13));
                        Integer num7 = jjdVarF1.isNull(14) ? null : new Integer((int) jjdVarF1.getLong(14));
                        boolean z3 = ((int) jjdVarF1.getLong(15)) != 0;
                        String strL7 = jjdVarF1.isNull(16) ? null : jjdVarF1.L(16);
                        String strL8 = jjdVarF1.isNull(17) ? null : jjdVarF1.L(17);
                        String strL9 = jjdVarF1.isNull(18) ? null : jjdVarF1.L(18);
                        arrayList2.add(new o0f(strL, num, strL2, num2, strL3, d, num3, num4, strL4, i4, strL5, strL6, num5, num6, jjdVarF1.isNull(28) ? null : new Integer((int) jjdVarF1.getLong(28)), num7, z3, strL7, strL8, jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22), jjdVarF1.isNull(23) ? null : jjdVarF1.L(23), jjdVarF1.isNull(24) ? null : jjdVarF1.L(24), jjdVarF1.isNull(25) ? null : new Integer((int) jjdVarF1.getLong(25)), jjdVarF1.isNull(26) ? null : jjdVarF1.L(26), jjdVarF1.isNull(27) ? null : jjdVarF1.L(27), strL9));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
