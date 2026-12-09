package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ou4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou4(int i, String str, int i2, int i3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = i;
        this.y = str;
        this.A = i2;
        this.B = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((ou4) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((ou4) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                ((ou4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 3:
                ((ou4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 4:
                ((ou4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((ou4) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ou4 ou4Var = new ou4(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                ou4Var.x = obj;
                return ou4Var;
            case 1:
                ou4 ou4Var2 = new ou4(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                ou4Var2.x = obj;
                return ou4Var2;
            case 2:
                ou4 ou4Var3 = new ou4(this.z, this.y, this.A, this.B, ja3Var, (byte) 2);
                ou4Var3.x = obj;
                return ou4Var3;
            case 3:
                ou4 ou4Var4 = new ou4(this.z, this.y, this.A, this.B, ja3Var, (byte) 3);
                ou4Var4.x = obj;
                return ou4Var4;
            case 4:
                ou4 ou4Var5 = new ou4(this.z, this.y, this.A, this.B, ja3Var, (byte) 4);
                ou4Var5.x = obj;
                return ou4Var5;
            default:
                ou4 ou4Var6 = new ou4(this.y, this.z, this.A, this.B, ja3Var, (byte) 5);
                ou4Var6.x = obj;
                return ou4Var6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = 9;
        int i2 = 8;
        int i3 = this.B;
        int i4 = this.A;
        int i5 = this.z;
        String str = this.y;
        int i6 = 1;
        int i7 = 2;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle,\n            s.year AS showYear,\n            s.rating AS showRating,\n            s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime,\n            s.is_in_watchlist AS isInWatchlist,\n            (COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) AS completedEpisodes,\n            (COALESCE(s.aired_episodes, 0) + COALESCE((\n                SELECT COUNT(*)\n                FROM episodes e2\n                WHERE e2.show_backend_id = s.backend_id\n                  AND e2.season_number = 0\n                  AND e2.first_aired IS NOT NULL\n                  AND e2.first_aired <= ?\n            ), 0)) AS airedEpisodes,\n            e.season_number AS seasonNumber,\n            e.episode_number AS episodeNumber,\n            e.title AS episodeTitle,\n            e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl,\n            mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors,\n            mc.overview AS overview,\n            mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE ((COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired >= ?\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        AND (? = 0 OR (\n            e.season_number > 0 AND (\n                (? = 1 AND e.episode_number = 1)\n                OR (? = 2 AND e.episode_type IN ('mid_season_finale', 'season_finale', 'series_finale'))\n            )\n        ))\n        ORDER BY e.first_aired ASC\n        LIMIT ?\n    ");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.A(2, str);
                    long j = i5;
                    jjdVarF0.e(3, j);
                    jjdVarF0.e(4, j);
                    long j2 = i4;
                    jjdVarF0.e(5, j2);
                    jjdVarF0.e(6, j2);
                    jjdVarF0.e(7, j2);
                    jjdVarF0.e(8, i3);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new jv1(jjdVarF0.L(0), jjdVarF0.isNull(i6) ? null : new Integer((int) jjdVarF0.getLong(i6)), jjdVarF0.L(i7), jjdVarF0.isNull(4) ? null : new Integer((int) jjdVarF0.getLong(4)), jjdVarF0.isNull(5) ? null : new Double(jjdVarF0.getDouble(5)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), ((int) jjdVarF0.getLong(8)) != 0 ? i6 : 0, jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9)), jjdVarF0.isNull(10) ? null : new Integer((int) jjdVarF0.getLong(10)), (int) jjdVarF0.getLong(11), (int) jjdVarF0.getLong(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : jjdVarF0.L(21), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22), jjdVarF0.isNull(23) ? null : jjdVarF0.L(23), jjdVarF0.isNull(24) ? null : jjdVarF0.L(24), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), ((int) jjdVarF0.getLong(25)) != 0));
                        i6 = 1;
                        i7 = 2;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle,\n            s.year AS showYear,\n            s.rating AS showRating,\n            s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime,\n            s.is_in_watchlist AS isInWatchlist,\n            COALESCE(s.completed_episodes, 0) AS completedEpisodes,\n            s.aired_episodes AS airedEpisodes,\n            e.season_number AS seasonNumber,\n            e.episode_number AS episodeNumber,\n            e.title AS episodeTitle,\n            e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl,\n            mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors,\n            mc.overview AS overview,\n            mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE (COALESCE(s.completed_episodes, 0) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired >= ?\n        AND e.season_number > 0\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        AND (? = 0 OR (\n            e.season_number > 0 AND (\n                (? = 1 AND e.episode_number = 1)\n                OR (? = 2 AND e.episode_type IN ('mid_season_finale', 'season_finale', 'series_finale'))\n            )\n        ))\n        ORDER BY e.first_aired ASC\n        LIMIT ?\n    ");
                try {
                    jjdVarF1.A(1, str);
                    long j3 = i5;
                    jjdVarF1.e(2, j3);
                    jjdVarF1.e(3, j3);
                    long j4 = i4;
                    jjdVarF1.e(4, j4);
                    jjdVarF1.e(5, j4);
                    jjdVarF1.e(6, j4);
                    jjdVarF1.e(7, i3);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new jv1(jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(4) ? null : new Integer((int) jjdVarF1.getLong(4)), jjdVarF1.isNull(5) ? null : new Double(jjdVarF1.getDouble(5)), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)), ((int) jjdVarF1.getLong(i2)) != 0, jjdVarF1.isNull(i) ? null : new Integer((int) jjdVarF1.getLong(i)), jjdVarF1.isNull(10) ? null : new Integer((int) jjdVarF1.getLong(10)), (int) jjdVarF1.getLong(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22), jjdVarF1.isNull(23) ? null : jjdVarF1.L(23), jjdVarF1.isNull(24) ? null : jjdVarF1.L(24), jjdVarF1.isNull(3) ? null : jjdVarF1.L(3), ((int) jjdVarF1.getLong(25)) != 0));
                        i = 9;
                        i2 = 8;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("UPDATE episodes SET plays = ? WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?");
                try {
                    jjdVarF2.e(1, i5);
                    jjdVarF2.A(2, str);
                    jjdVarF2.e(3, i4);
                    jjdVarF2.e(4, i3);
                    jjdVarF2.Z();
                    return woi.a;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("UPDATE episodes SET plays = MAX(plays, ?) WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?");
                try {
                    jjdVarF3.e(1, i5);
                    jjdVarF3.A(2, str);
                    jjdVarF3.e(3, i4);
                    jjdVarF3.e(4, i3);
                    jjdVarF3.Z();
                    return woi.a;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                d26.N(obj);
                jjd jjdVarF4 = bjdVar.f0("\n        UPDATE episodes SET runtime = ?\n        WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?\n    ");
                try {
                    jjdVarF4.e(1, i5);
                    jjdVarF4.A(2, str);
                    jjdVarF4.e(3, i4);
                    jjdVarF4.e(4, i3);
                    jjdVarF4.Z();
                    return woi.a;
                } finally {
                    jjdVarF4.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF5 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            wh.media_tmdb_id AS mediaTmdbId,\n            wh.media_title AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            mc_s.poster_url AS posterUrl,\n            mc_s.fanart_url AS fanartUrl,\n            ep_r.rating AS rating,\n            COALESCE(s.is_anime, 0) AS isAnime,\n            s.english_title AS englishTitle,\n            s.anime_type AS animeType,\n            s.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n                AND wh.show_backend_id = ?\n                AND wh.season_number = ?\n                AND wh.episode_number = ?\n            ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        LEFT JOIN media_cache mc_s ON wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n        ");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.e(2, i5);
                    jjdVarF5.e(3, i4);
                    jjdVarF5.e(4, i3);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList3.add(new ne6(jjdVarF5.L(0), jjdVarF5.L(1), jjdVarF5.L(2), jjdVarF5.L(3), jjdVarF5.L(4), jjdVarF5.isNull(11) ? null : new Integer((int) jjdVarF5.getLong(11)), jjdVarF5.isNull(12) ? null : jjdVarF5.L(12), jjdVarF5.isNull(5) ? null : new Integer((int) jjdVarF5.getLong(5)), jjdVarF5.isNull(6) ? null : jjdVarF5.L(6), jjdVarF5.isNull(13) ? null : new Integer((int) jjdVarF5.getLong(13)), jjdVarF5.isNull(14) ? null : jjdVarF5.L(14), jjdVarF5.isNull(19) ? null : jjdVarF5.L(19), jjdVarF5.isNull(7) ? null : new Integer((int) jjdVarF5.getLong(7)), jjdVarF5.isNull(8) ? null : new Integer((int) jjdVarF5.getLong(8)), jjdVarF5.isNull(9) ? null : new Integer((int) jjdVarF5.getLong(9)), jjdVarF5.isNull(10) ? null : jjdVarF5.L(10), jjdVarF5.isNull(15) ? null : jjdVarF5.L(15), jjdVarF5.isNull(16) ? null : jjdVarF5.L(16), jjdVarF5.isNull(17) ? null : new Double(jjdVarF5.getDouble(17)), ((int) jjdVarF5.getLong(18)) != 0, jjdVarF5.isNull(20) ? null : jjdVarF5.L(20), jjdVarF5.isNull(21) ? null : new Integer((int) jjdVarF5.getLong(21))));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF5.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou4(String str, int i, int i2, int i3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = i3;
    }
}
