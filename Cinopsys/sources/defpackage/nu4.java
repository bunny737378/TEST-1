package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nu4 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nu4(String str, String str2, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = i;
        this.B = i2;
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
        return ((nu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                nu4 nu4Var = new nu4(this.y, this.z, this.A ? 1 : 0, this.B, ja3Var, (byte) 0);
                nu4Var.x = obj;
                return nu4Var;
            default:
                nu4 nu4Var2 = new nu4(this.y, this.z, this.A ? 1 : 0, this.B, ja3Var, (byte) 1);
                nu4Var2.x = obj;
                return nu4Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.z;
        String str2 = this.y;
        int i = this.B;
        int i2 = 2;
        int i3 = 3;
        boolean z = this.A;
        int i4 = 4;
        int i5 = 5;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle,\n            s.year AS showYear,\n            s.rating AS showRating,\n            s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime,\n            s.is_in_watchlist AS isInWatchlist,\n            (COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) AS completedEpisodes,\n            (COALESCE(s.aired_episodes, 0) + COALESCE((\n                SELECT COUNT(*)\n                FROM episodes e2\n                WHERE e2.show_backend_id = s.backend_id\n                  AND e2.season_number = 0\n                  AND e2.first_aired IS NOT NULL\n                  AND e2.first_aired < ?\n            ), 0)) AS airedEpisodes,\n            e.season_number AS seasonNumber,\n            e.episode_number AS episodeNumber,\n            e.title AS episodeTitle,\n            e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl,\n            mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors,\n            mc.overview AS overview,\n            mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE ((COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired < ?\n        AND e.first_aired >= ?\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        AND (? = 0 OR (\n            e.season_number > 0 AND (\n                (? = 1 AND e.episode_number = 1)\n                OR (? = 2 AND e.episode_type IN ('mid_season_finale', 'season_finale', 'series_finale'))\n            )\n        ))\n        ORDER BY e.first_aired DESC\n        LIMIT ?\n    ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, str2);
                    jjdVarF0.A(3, str);
                    long j = z ? 1L : 0L;
                    jjdVarF0.e(4, j);
                    jjdVarF0.e(5, j);
                    long j2 = i;
                    jjdVarF0.e(6, j2);
                    jjdVarF0.e(7, j2);
                    jjdVarF0.e(8, j2);
                    jjdVarF0.e(9, 500L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new jv1(jjdVarF0.L(0), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.L(i2), jjdVarF0.isNull(i4) ? null : new Integer((int) jjdVarF0.getLong(i4)), jjdVarF0.isNull(i5) ? null : new Double(jjdVarF0.getDouble(i5)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), ((int) jjdVarF0.getLong(8)) != 0, jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9)), jjdVarF0.isNull(10) ? null : new Integer((int) jjdVarF0.getLong(10)), (int) jjdVarF0.getLong(11), (int) jjdVarF0.getLong(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : jjdVarF0.L(21), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22), jjdVarF0.isNull(23) ? null : jjdVarF0.L(23), jjdVarF0.isNull(24) ? null : jjdVarF0.L(24), jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3), ((int) jjdVarF0.getLong(25)) != 0));
                        i2 = 2;
                        i3 = 3;
                        i4 = 4;
                        i5 = 5;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle,\n            s.year AS showYear,\n            s.rating AS showRating,\n            s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime,\n            s.is_in_watchlist AS isInWatchlist,\n            COALESCE(s.completed_episodes, 0) AS completedEpisodes,\n            s.aired_episodes AS airedEpisodes,\n            e.season_number AS seasonNumber,\n            e.episode_number AS episodeNumber,\n            e.title AS episodeTitle,\n            e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl,\n            mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors,\n            mc.overview AS overview,\n            mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE (COALESCE(s.completed_episodes, 0) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired < ?\n        AND e.first_aired >= ?\n        AND e.season_number > 0\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        AND (? = 0 OR (\n            e.season_number > 0 AND (\n                (? = 1 AND e.episode_number = 1)\n                OR (? = 2 AND e.episode_type IN ('mid_season_finale', 'season_finale', 'series_finale'))\n            )\n        ))\n        ORDER BY e.first_aired DESC\n        LIMIT ?\n    ");
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.A(2, str);
                    long j3 = z ? 1L : 0L;
                    jjdVarF1.e(3, j3);
                    jjdVarF1.e(4, j3);
                    long j4 = i;
                    jjdVarF1.e(5, j4);
                    jjdVarF1.e(6, j4);
                    jjdVarF1.e(7, j4);
                    jjdVarF1.e(8, 500L);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new jv1(jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(4) ? null : new Integer((int) jjdVarF1.getLong(4)), jjdVarF1.isNull(5) ? null : new Double(jjdVarF1.getDouble(5)), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)), ((int) jjdVarF1.getLong(8)) != 0, jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : new Integer((int) jjdVarF1.getLong(10)), (int) jjdVarF1.getLong(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22), jjdVarF1.isNull(23) ? null : jjdVarF1.L(23), jjdVarF1.isNull(24) ? null : jjdVarF1.L(24), jjdVarF1.isNull(3) ? null : jjdVarF1.L(3), ((int) jjdVarF1.getLong(25)) != 0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
