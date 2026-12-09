package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qm3 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm3(ja3 ja3Var, ut5 ut5Var, tgd tgdVar, boolean z, boolean z2) {
        super(2, ja3Var);
        this.A = tgdVar;
        this.y = z;
        this.z = z2;
        this.B = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((qm3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((qm3) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new qm3(ja3Var, (ut5) obj2, (tgd) this.A, this.y, this.z);
            default:
                boolean z = this.x;
                boolean z2 = this.y;
                qm3 qm3Var = new qm3((String) obj2, z, z2 ? 1 : 0, this.z, ja3Var);
                qm3Var.A = obj;
                return qm3Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                tgd tgdVar = (tgd) this.A;
                boolean z2 = this.z;
                boolean z3 = this.y;
                pm3 pm3Var = new pm3(null, (ut5) obj2, tgdVar, z2, z3);
                this.x = true;
                Object objI = tgdVar.i(z3, pm3Var, this);
                jc3 jc3Var = jc3.q;
                return objI == jc3Var ? jc3Var : objI;
            default:
                String str = (String) obj2;
                bjd bjdVar = (bjd) this.A;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            s.backend_id AS backendId, s.tmdb_id AS tmdbId, s.title AS title,\n            s.year AS year, s.imdb_id AS imdbId, s.rating AS rating, s.user_rating AS userRating,\n            s.runtime AS runtime, s.last_watched_at AS lastWatchedAt, COALESCE(ep.total_plays, 0) AS plays,\n            s.first_aired AS firstAired, s.is_anime AS isAnime, s.anime_type AS animeType,\n            mc.title AS cachedTitle, s.english_title AS englishTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.network AS network,\n            mc.first_aired AS cachedFirstAired,\n            CASE\n                WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n                THEN COALESCE(ep.total_completed, 0)\n                ELSE COALESCE(ep.total_watched_aired, 0)\n            END AS calculatedCompleted,\n            CASE\n                WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n                THEN COALESCE(ep.total_episodes, 0)\n                ELSE COALESCE(ep.total_aired, 0)\n            END AS calculatedAired,\n            COALESCE(ep.total_unaired, 0) AS calculatedUnaired\n        FROM shows s\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 THEN 1 ELSE 0 END) AS total_completed,\n                SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired,\n                COUNT(*) AS total_episodes,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired != '' AND e.first_aired > ? THEN 1 ELSE 0 END) AS total_unaired,\n                SUM(e.plays) AS total_plays\n            FROM episodes e\n            LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n                AND hs.season_number = e.season_number\n                AND hs.section = 'PROGRESS_WATCHED'\n                AND hs.media_type = 'SEASON'\n            WHERE (? = 1 OR e.season_number > 0)\n              AND hs.backend_id IS NULL\n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE h_dropped.backend_id IS NULL\n          AND h_calendar.backend_id IS NULL\n          AND s.is_anime = ?\n          AND (COALESCE(ep.total_completed, 0) > 0\n               OR (? = 1 AND s.is_in_watchlist = 1 AND COALESCE(ep.total_aired, 0) > 0))\n          AND (\n              (COALESCE(ep.total_aired, 0) > 0 AND COALESCE(ep.total_watched_aired, 0) < COALESCE(ep.total_aired, 0))\n              OR\n              (COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n               AND (COALESCE(ep.total_episodes, 0) = 0 OR COALESCE(ep.total_completed, 0) < COALESCE(ep.total_episodes, 0)))\n          )\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n        ");
                try {
                    jjdVarF0.A(1, str);
                    int i = 2;
                    jjdVarF0.A(2, str);
                    jjdVarF0.A(3, str);
                    int i2 = 4;
                    jjdVarF0.e(4, this.x ? 1L : 0L);
                    int i3 = 5;
                    jjdVarF0.e(5, this.y ? 1L : 0L);
                    jjdVarF0.e(6, this.z ? 1L : 0L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new p1f(jjdVarF0.L(0), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.L(i), jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3)), jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2), jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), jjdVarF0.isNull(8) ? null : jjdVarF0.L(8), (int) jjdVarF0.getLong(9), jjdVarF0.isNull(10) ? null : jjdVarF0.L(10), ((int) jjdVarF0.getLong(11)) != 0, jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21)), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22), jjdVarF0.isNull(23) ? null : jjdVarF0.L(23), (int) jjdVarF0.getLong(24), (int) jjdVarF0.getLong(25), jjdVarF0.isNull(26) ? null : new Integer((int) jjdVarF0.getLong(26)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), null));
                        i2 = 4;
                        i = 2;
                        i3 = 5;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qm3(String str, boolean z, int i, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = str;
        this.x = z;
        this.y = i;
        this.z = z2;
    }
}
