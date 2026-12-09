package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j7 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j7(int i, ja3 ja3Var, String str, String str2) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = str;
        this.z = str2;
        this.A = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((j7) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((j7) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                ((j7) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                ((j7) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.A;
        String str = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                j7 j7Var = new j7(str2, z, str, ja3Var);
                j7Var.x = obj;
                return j7Var;
            case 1:
                j7 j7Var2 = new j7(z ? 1 : 0, ja3Var, str2, str);
                j7Var2.x = obj;
                return j7Var2;
            case 2:
                j7 j7Var3 = new j7(this.A, this.y, this.z, ja3Var, (byte) 2);
                j7Var3.x = obj;
                return j7Var3;
            default:
                j7 j7Var4 = new j7(this.A, this.y, this.z, ja3Var, (byte) 3);
                j7Var4.x = obj;
                return j7Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        boolean z;
        boolean z2;
        byte b = this.w;
        int i = 5;
        int i2 = 0;
        woi woiVar = woi.a;
        String str = this.z;
        String str2 = this.y;
        boolean z3 = this.A;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT EXISTS (SELECT 1\n        \n        FROM shows s\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n    \n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 THEN 1 ELSE 0 END) AS total_completed,\n                SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired,\n                COUNT(*) AS total_episodes\n            FROM episodes e\n            WHERE (? = 1 OR e.season_number > 0)\n    \n            AND e.show_backend_id = ?\n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE s.backend_id = ? AND COALESCE(s.anime_type, '') != 'movie' AND CASE\n            WHEN (h_dropped.backend_id IS NOT NULL OR h_calendar.backend_id IS NOT NULL)\n                 AND (COALESCE(ep.total_completed, 0) > 0 OR s.is_in_watchlist = 1) THEN 'on_hold'\n            WHEN COALESCE(ep.total_completed, 0) = 0 THEN CASE WHEN s.is_in_watchlist = 1 THEN 'watchlist' END\n            WHEN COALESCE(ep.total_aired, 0) > 0 AND COALESCE(ep.total_watched_aired, 0) < COALESCE(ep.total_aired, 0) THEN 'watching'\n            WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) < COALESCE(ep.total_episodes, 0) THEN 'watching'\n            WHEN LOWER(COALESCE(s.status, '')) IN ('ended', 'canceled', 'cancelled') THEN 'finished'\n            ELSE 'caught_up'\n        END = 'finished')\n    ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, str2);
                    jjdVarF0.e(3, z3 ? 1L : 0L);
                    jjdVarF0.A(4, str);
                    jjdVarF0.A(5, str);
                    if (jjdVarF0.Z()) {
                        z = false;
                        if (((int) jjdVarF0.getLong(0)) != 0) {
                            z2 = true;
                        }
                        jjdVarF0.close();
                        return Boolean.valueOf(z2);
                    }
                    z = false;
                    z2 = z;
                    jjdVarF0.close();
                    return Boolean.valueOf(z2);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT\n            s.backend_id AS showBackendId, s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle, s.year AS showYear,\n            s.rating AS showRating, s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime, s.is_in_watchlist AS isInWatchlist,\n            COALESCE(s.completed_episodes, 0) AS completedEpisodes,\n            COALESCE(s.aired_episodes, 0) AS airedEpisodes,\n            e.season_number AS seasonNumber, e.episode_number AS episodeNumber,\n            e.title AS episodeTitle, e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl, mc.poster_colors AS posterColors,\n            mc.overview AS overview, mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres, mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE ((COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL AND e.first_aired < ? AND e.first_aired >= ?\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        ORDER BY e.first_aired DESC\n        LIMIT 50\n        ");
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.A(2, str);
                    long j = z3 ? 1L : 0L;
                    jjdVarF1.e(3, j);
                    jjdVarF1.e(4, j);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new jv1(jjdVarF1.L(i2), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(4) ? null : new Integer((int) jjdVarF1.getLong(4)), jjdVarF1.isNull(i) ? null : new Double(jjdVarF1.getDouble(i)), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)), ((int) jjdVarF1.getLong(8)) != 0, jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : new Integer((int) jjdVarF1.getLong(10)), (int) jjdVarF1.getLong(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22), jjdVarF1.isNull(23) ? null : jjdVarF1.L(23), jjdVarF1.isNull(24) ? null : jjdVarF1.L(24), jjdVarF1.isNull(3) ? null : jjdVarF1.L(3), ((int) jjdVarF1.getLong(25)) != 0));
                        i = 5;
                        i2 = 0;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        UPDATE shows SET\n            is_anime = ?,\n            anime_type = CASE WHEN ? THEN COALESCE(?, anime_type) ELSE NULL END\n        WHERE backend_id = ?\n    ");
                long j2 = z3 ? 1L : 0L;
                try {
                    jjdVarF2.e(1, j2);
                    jjdVarF2.e(2, j2);
                    if (str2 == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str2);
                    }
                    jjdVarF2.A(4, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("UPDATE shows SET is_in_watchlist = ?, watchlisted_at = ?, watchlist_remote_confirmed = ? WHERE backend_id = ?");
                try {
                    jjdVarF3.e(1, z3 ? 1L : 0L);
                    if (str2 == null) {
                        jjdVarF3.j(2);
                    } else {
                        jjdVarF3.A(2, str2);
                    }
                    jjdVarF3.e(3, 0L);
                    jjdVarF3.A(4, str);
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(String str, boolean z, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = str;
        this.A = z;
        this.z = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(boolean z, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = z;
        this.y = str;
        this.z = str2;
    }
}
