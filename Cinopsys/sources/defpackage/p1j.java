package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class p1j extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1j(String str, String str2, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object A(Object obj) throws Exception {
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.media_backend_id AS backendId, COALESCE(mc.tmdb_id, mcs.tmdb_id) AS tmdbId, wh.media_title AS title,\n               COALESCE(mc.fanart_url, mcs.fanart_url) AS fanartUrl,\n               COALESCE(mc.poster_url, mcs.poster_url) AS posterUrl,\n               COUNT(*) AS plays,\n               SUM(COALESCE(wh.runtime, s_af.runtime, 0)) AS totalRuntime,\n               s_af.anime_type AS animeType, s_af.aired_episodes AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc ON wh.media_backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON wh.media_backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        LEFT JOIN shows s_af ON wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        WHERE wh.media_type = 'movie'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        GROUP BY wh.media_backend_id\n        ORDER BY plays DESC, totalRuntime DESC\n        LIMIT 1\n        ");
        try {
            jjdVarF0.A(1, str);
            jjdVarF0.A(2, str);
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(3, str2);
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            Object us9Var = null;
            if (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                us9Var = new us9((int) jjdVarF0.getLong(5), (int) jjdVarF0.getLong(6), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), strL, jjdVarF0.isNull(2) ? null : jjdVarF0.L(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4), jjdVarF0.isNull(7) ? null : jjdVarF0.L(7));
            }
            return us9Var;
        } finally {
            jjdVarF0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object B(Object obj) throws Exception {
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.show_backend_id AS backendId, mc.tmdb_id AS tmdbId, wh.show_title AS title,\n               mc.fanart_url AS fanartUrl, mc.poster_url AS posterUrl,\n               COUNT(*) AS plays,\n               SUM(COALESCE(wh.runtime, s.runtime, 0)) AS totalRuntime,\n               s.anime_type AS animeType, s.aired_episodes AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc ON wh.show_backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        WHERE wh.media_type = 'episode'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY wh.show_backend_id\n        ORDER BY plays DESC, totalRuntime DESC\n        LIMIT 1\n        ");
        try {
            jjdVarF0.A(1, str);
            jjdVarF0.A(2, str);
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(3, str2);
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            Object us9Var = null;
            if (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                us9Var = new us9((int) jjdVarF0.getLong(5), (int) jjdVarF0.getLong(6), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), strL, jjdVarF0.isNull(2) ? null : jjdVarF0.L(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4), jjdVarF0.isNull(7) ? null : jjdVarF0.L(7));
            }
            return us9Var;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.media_backend_id AS backendId, COALESCE(mc.tmdb_id, mcs.tmdb_id) AS tmdbId, wh.media_title AS title,\n               COALESCE(mc.poster_url, mcs.poster_url) AS posterUrl,\n               COALESCE(mc.fanart_url, mcs.fanart_url) AS fanartUrl, COUNT(*) AS plays,\n               SUM(COALESCE(wh.runtime, s_af.runtime, 0)) AS totalRuntime,\n               s_af.anime_type AS animeType, s_af.aired_episodes AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc ON wh.media_backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON wh.media_backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        LEFT JOIN shows s_af ON wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        WHERE wh.media_type = 'movie'\n        AND wh.watched_at >= ? AND wh.watched_at < ?\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        GROUP BY wh.media_backend_id HAVING plays > 1\n        ORDER BY plays DESC LIMIT ?\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            int i2 = 4;
            jjdVarF0.e(4, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                Integer num = jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i));
                String strL2 = jjdVarF0.isNull(2) ? null : jjdVarF0.L(2);
                String strL3 = jjdVarF0.isNull(3) ? null : jjdVarF0.L(3);
                arrayList.add(new us9((int) jjdVarF0.getLong(5), (int) jjdVarF0.getLong(6), num, jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), strL, strL2, jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2), strL3, jjdVarF0.isNull(7) ? null : jjdVarF0.L(7)));
                i2 = 4;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.show_backend_id AS backendId,\n               mc.tmdb_id AS tmdbId,\n               wh.show_title AS title,\n               mc.poster_url AS posterUrl,\n               mc.fanart_url AS fanartUrl,\n               COUNT(*) AS plays,\n               SUM(COALESCE(wh.runtime, s.runtime, 0)) AS totalRuntime,\n               s.anime_type AS animeType, s.aired_episodes AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc ON wh.show_backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        WHERE wh.media_type = 'episode'\n        AND wh.watched_at >= ? AND wh.watched_at < ?\n        AND (? = 0 OR wh.show_backend_id NOT IN (\n            SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')\n        ))\n        GROUP BY wh.show_backend_id\n        ORDER BY plays DESC LIMIT ?\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            int i2 = 4;
            jjdVarF0.e(4, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                Integer num = jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i));
                String strL2 = jjdVarF0.isNull(2) ? null : jjdVarF0.L(2);
                String strL3 = jjdVarF0.isNull(3) ? null : jjdVarF0.L(3);
                arrayList.add(new us9((int) jjdVarF0.getLong(5), (int) jjdVarF0.getLong(6), num, jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), strL, strL2, jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2), strL3, jjdVarF0.isNull(7) ? null : jjdVarF0.L(7)));
                i2 = 4;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COALESCE(SUM(play_count), 0) AS plays,\n               COALESCE(SUM(play_count - CASE WHEN has_prior THEN 0 ELSE 1 END), 0) AS rewatches FROM (\n            SELECT wh.media_backend_id, COUNT(*) AS play_count,\n                   -- A play is a rewatch when the title was played before it, in this range or earlier: a\n                   -- 2022 movie watched again in March is one March rewatch, not none.\n                   (? IS NOT NULL AND EXISTS (\n                       SELECT 1 FROM watch_history p\n                       WHERE p.media_type = 'movie' AND p.media_backend_id = wh.media_backend_id\n                       AND p.watched_at < ?\n                   )) AS has_prior\n            FROM watch_history wh\n            WHERE wh.media_type = 'movie'\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n            -- Movies are identified by media_backend_id; show_backend_id/season_number/\n            -- episode_number are NULL on every movie row, so grouping by those collapses the\n            -- whole range into one bucket and returns (total plays - 1) instead of the sum of\n            -- per-movie rewatches. Measured on a real library: 453 vs the correct 153.\n            GROUP BY wh.media_backend_id\n        )\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            if (str == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str);
            }
            if (str == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str2);
            }
            jjdVarF0.e(7, this.A);
            if (!jjdVarF0.Z()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.cinopsys.movieshows.core.database.dao.PlayTally'.");
            }
            skb skbVar = new skb((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1));
            jjdVarF0.close();
            return skbVar;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COALESCE(SUM(COALESCE(wh.runtime, (SELECT s.runtime FROM shows s WHERE s.backend_id = wh.media_backend_id AND s.anime_type = 'movie'), 0)), 0) FROM watch_history wh\n        WHERE wh.media_type = 'movie'\n        AND wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object H(Object obj) throws Exception {
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT r.user_rating AS rating, COUNT(*) AS count FROM (\n          SELECT m.user_rating FROM (\n              SELECT backend_id, user_rating FROM movies\n              UNION ALL\n              SELECT backend_id, user_rating FROM shows WHERE anime_type = 'movie'\n          ) m\n          INNER JOIN (SELECT DISTINCT media_backend_id FROM watch_history\n                      WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?) wh\n            ON m.backend_id = wh.media_backend_id\n          WHERE m.user_rating IS NOT NULL AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n          UNION ALL\n          SELECT s.user_rating FROM shows s\n          INNER JOIN (SELECT DISTINCT show_backend_id FROM watch_history\n                      WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?) wh\n            ON s.backend_id = wh.show_backend_id\n          WHERE s.user_rating IS NOT NULL AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ) r\n        GROUP BY r.user_rating\n        ");
        try {
            jjdVarF0.A(1, str2);
            jjdVarF0.A(2, str);
            long j = i;
            jjdVarF0.e(3, j);
            jjdVarF0.A(4, str2);
            jjdVarF0.A(5, str);
            jjdVarF0.e(6, j);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new rtc((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object I(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM (\n            SELECT wh.show_backend_id AS backendId,\n                   COALESCE(mc_s.title, MAX(wh.show_title)) AS title,\n                   0 AS isMovie,\n                   MAX(wh.media_title) AS episodeTitle, mc_s.poster_url AS posterUrl,\n                   wh.season_number AS seasonNumber, wh.episode_number AS episodeNumber,\n                   COUNT(*) AS plays,\n                   COUNT(*) - CASE WHEN (? IS NOT NULL AND EXISTS (\n                       SELECT 1 FROM watch_history p\n                       INDEXED BY index_watch_history_show_backend_id_season_number_episode_number\n                       WHERE p.media_type = 'episode' AND p.show_backend_id = wh.show_backend_id\n                       AND p.season_number = wh.season_number AND p.episode_number = wh.episode_number\n                       AND p.watched_at < ?\n                   )) THEN 0 ELSE 1 END AS rewatches,\n                   GROUP_CONCAT(wh.watched_at, '|') AS playDates\n            FROM watch_history wh\n            LEFT JOIN media_cache mc_s ON wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n            WHERE wh.media_type = 'episode'\n            AND wh.show_backend_id IS NOT NULL\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY wh.show_backend_id, wh.season_number, wh.episode_number\n        ) WHERE rewatches > 0\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            if (str == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str);
            }
            if (str == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str2);
            }
            jjdVarF0.e(7, this.A);
            int iP = dtk.p(jjdVarF0, "backendId");
            int iP2 = dtk.p(jjdVarF0, "title");
            int iP3 = dtk.p(jjdVarF0, "isMovie");
            int iP4 = dtk.p(jjdVarF0, "episodeTitle");
            int iP5 = dtk.p(jjdVarF0, "posterUrl");
            int iP6 = dtk.p(jjdVarF0, "seasonNumber");
            int iP7 = dtk.p(jjdVarF0, "episodeNumber");
            int iP8 = dtk.p(jjdVarF0, "plays");
            int iP9 = dtk.p(jjdVarF0, "rewatches");
            int iP10 = dtk.p(jjdVarF0, "playDates");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i = iP2;
                arrayList.add(new fed(jjdVarF0.L(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), ((int) jjdVarF0.getLong(iP3)) != 0, jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6)), jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7)), (int) jjdVarF0.getLong(iP8), (int) jjdVarF0.getLong(iP9), jjdVarF0.L(iP10)));
                iP2 = i;
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object J(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM (\n            SELECT wh.media_backend_id AS backendId,\n                   COALESCE(mc_m.title, mc_ms.title, MAX(wh.media_title)) AS title,\n                   1 AS isMovie,\n                   NULL AS episodeTitle, COALESCE(mc_m.poster_url, mc_ms.poster_url) AS posterUrl,\n                   NULL AS seasonNumber, NULL AS episodeNumber,\n                   COUNT(*) AS plays,\n                   COUNT(*) - CASE WHEN (? IS NOT NULL AND EXISTS (\n                       SELECT 1 FROM watch_history p\n                       WHERE p.media_type = 'movie' AND p.media_backend_id = wh.media_backend_id\n                       AND p.watched_at < ?\n                   )) THEN 0 ELSE 1 END AS rewatches,\n                   GROUP_CONCAT(wh.watched_at, '|') AS playDates\n            FROM watch_history wh\n            LEFT JOIN media_cache mc_m ON wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n            LEFT JOIN media_cache mc_ms ON wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n            WHERE wh.media_type = 'movie'\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n            GROUP BY wh.media_backend_id\n        ) WHERE rewatches > 0\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            if (str == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str);
            }
            if (str == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str2);
            }
            jjdVarF0.e(7, this.A);
            int iP = dtk.p(jjdVarF0, "backendId");
            int iP2 = dtk.p(jjdVarF0, "title");
            int iP3 = dtk.p(jjdVarF0, "isMovie");
            int iP4 = dtk.p(jjdVarF0, "episodeTitle");
            int iP5 = dtk.p(jjdVarF0, "posterUrl");
            int iP6 = dtk.p(jjdVarF0, "seasonNumber");
            int iP7 = dtk.p(jjdVarF0, "episodeNumber");
            int iP8 = dtk.p(jjdVarF0, "plays");
            int iP9 = dtk.p(jjdVarF0, "rewatches");
            int iP10 = dtk.p(jjdVarF0, "playDates");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i = iP2;
                arrayList.add(new fed(jjdVarF0.L(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), ((int) jjdVarF0.getLong(iP3)) != 0, jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6)), jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7)), (int) jjdVarF0.getLong(iP8), (int) jjdVarF0.getLong(iP9), jjdVarF0.L(iP10)));
                iP2 = i;
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object K(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM shows s\n        INNER JOIN (\n            SELECT DISTINCT show_backend_id FROM watch_history\n            WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n        ) wh ON s.backend_id = wh.show_backend_id\n        WHERE s.user_rating IS NOT NULL\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object L(Object obj) throws Exception {
        int i = this.A;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM (\n            SELECT wh.media_backend_id AS backendId, 1 AS isMovie,\n                   COALESCE(mc.title, mcs.title, wh.media_title) AS title,\n                   COALESCE(mc.poster_url, mcs.poster_url) AS posterUrl,\n                   0 AS episodes, COUNT(*) AS plays,\n                   SUM(COALESCE(wh.runtime, m.runtime, s_af.runtime, 0)) AS minutes\n            FROM watch_history wh\n            LEFT JOIN media_cache mc ON wh.media_backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n            LEFT JOIN media_cache mcs ON wh.media_backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n            LEFT JOIN movies m ON wh.media_backend_id = m.backend_id\n            LEFT JOIN shows s_af ON wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n            WHERE wh.media_type = 'movie'\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n            GROUP BY wh.media_backend_id\n            UNION ALL\n            SELECT wh.show_backend_id AS backendId, 0 AS isMovie,\n                   COALESCE(mc.title, wh.show_title) AS title, mc.poster_url AS posterUrl,\n                   COUNT(*) AS episodes, COUNT(*) AS plays,\n                   SUM(COALESCE(wh.runtime, s.runtime, 0)) AS minutes\n            FROM watch_history wh\n            LEFT JOIN media_cache mc ON wh.show_backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n            LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n            WHERE wh.media_type = 'episode' AND wh.show_backend_id IS NOT NULL\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY wh.show_backend_id\n        )\n        ORDER BY minutes DESC, plays DESC\n        ");
        boolean z = true;
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str2);
            }
            long j = i;
            jjdVarF0.e(5, j);
            if (str == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str);
            }
            if (str == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str);
            }
            if (str2 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.A(9, str2);
            }
            jjdVarF0.e(10, j);
            int iP = dtk.p(jjdVarF0, "backendId");
            int iP2 = dtk.p(jjdVarF0, "isMovie");
            int iP3 = dtk.p(jjdVarF0, "title");
            int iP4 = dtk.p(jjdVarF0, "posterUrl");
            int iP5 = dtk.p(jjdVarF0, "episodes");
            int iP6 = dtk.p(jjdVarF0, "plays");
            int iP7 = dtk.p(jjdVarF0, "minutes");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(iP);
                boolean z2 = ((int) jjdVarF0.getLong(iP2)) != 0 ? z : false;
                String strL2 = jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3);
                int i2 = iP3;
                int i3 = iP;
                int i4 = iP2;
                arrayList.add(new beh(strL, z2, strL2, jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), (int) jjdVarF0.getLong(iP5), (int) jjdVarF0.getLong(iP6), (int) jjdVarF0.getLong(iP7)));
                z = true;
                iP = i3;
                iP2 = i4;
                iP3 = i2;
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object M(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM (\n            SELECT backend_id, year, runtime, user_rating FROM movies\n            UNION ALL\n            SELECT backend_id, year, runtime, user_rating FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        WHERE m.user_rating IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT m.year FROM (\n            SELECT backend_id, (CASE WHEN release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(release_date, 1, 4) AS INTEGER) ELSE year END) AS year, runtime, user_rating FROM movies\n            UNION ALL\n            SELECT backend_id, year, runtime, user_rating FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        WHERE m.year IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new Integer((int) jjdVarF0.getLong(0)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT m.title, m.runtime FROM (\n            SELECT backend_id, title, year, runtime, user_rating FROM movies\n            UNION ALL\n            SELECT backend_id, title, year, runtime, user_rating FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        WHERE m.runtime IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ORDER BY m.runtime DESC LIMIT 1\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            return jjdVarF0.Z() ? new cu9(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)) : null;
        } finally {
            jjdVarF0.close();
        }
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
        }
        return ((p1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                p1j p1jVar = new p1j(this.y, this.z, this.A, ja3Var, (byte) 0);
                p1jVar.x = obj;
                return p1jVar;
            case 1:
                p1j p1jVar2 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 1);
                p1jVar2.x = obj;
                return p1jVar2;
            case 2:
                p1j p1jVar3 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 2);
                p1jVar3.x = obj;
                return p1jVar3;
            case 3:
                p1j p1jVar4 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 3);
                p1jVar4.x = obj;
                return p1jVar4;
            case 4:
                p1j p1jVar5 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 4);
                p1jVar5.x = obj;
                return p1jVar5;
            case 5:
                p1j p1jVar6 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 5);
                p1jVar6.x = obj;
                return p1jVar6;
            case 6:
                p1j p1jVar7 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 6);
                p1jVar7.x = obj;
                return p1jVar7;
            case 7:
                p1j p1jVar8 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 7);
                p1jVar8.x = obj;
                return p1jVar8;
            case 8:
                p1j p1jVar9 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 8);
                p1jVar9.x = obj;
                return p1jVar9;
            case 9:
                p1j p1jVar10 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 9);
                p1jVar10.x = obj;
                return p1jVar10;
            case 10:
                p1j p1jVar11 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 10);
                p1jVar11.x = obj;
                return p1jVar11;
            case 11:
                p1j p1jVar12 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 11);
                p1jVar12.x = obj;
                return p1jVar12;
            case 12:
                p1j p1jVar13 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 12);
                p1jVar13.x = obj;
                return p1jVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                p1j p1jVar14 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 13);
                p1jVar14.x = obj;
                return p1jVar14;
            case 14:
                p1j p1jVar15 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 14);
                p1jVar15.x = obj;
                return p1jVar15;
            case 15:
                p1j p1jVar16 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 15);
                p1jVar16.x = obj;
                return p1jVar16;
            case 16:
                p1j p1jVar17 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 16);
                p1jVar17.x = obj;
                return p1jVar17;
            case 17:
                p1j p1jVar18 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 17);
                p1jVar18.x = obj;
                return p1jVar18;
            case 18:
                p1j p1jVar19 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 18);
                p1jVar19.x = obj;
                return p1jVar19;
            case 19:
                p1j p1jVar20 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 19);
                p1jVar20.x = obj;
                return p1jVar20;
            case 20:
                p1j p1jVar21 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 20);
                p1jVar21.x = obj;
                return p1jVar21;
            case 21:
                p1j p1jVar22 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 21);
                p1jVar22.x = obj;
                return p1jVar22;
            case 22:
                p1j p1jVar23 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 22);
                p1jVar23.x = obj;
                return p1jVar23;
            case 23:
                p1j p1jVar24 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 23);
                p1jVar24.x = obj;
                return p1jVar24;
            case 24:
                p1j p1jVar25 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 24);
                p1jVar25.x = obj;
                return p1jVar25;
            case 25:
                p1j p1jVar26 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 25);
                p1jVar26.x = obj;
                return p1jVar26;
            case 26:
                p1j p1jVar27 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 26);
                p1jVar27.x = obj;
                return p1jVar27;
            default:
                p1j p1jVar28 = new p1j(this.y, this.z, this.A, ja3Var, (byte) 27);
                p1jVar28.x = obj;
                return p1jVar28;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        String strL;
        ff5 ff5Var;
        ff5 ff5Var2;
        String strL2;
        byte b = this.w;
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM (\n            SELECT DISTINCT wh.show_backend_id, wh.season_number, wh.episode_number\n            FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        )\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.A(4, str);
                    }
                    jjdVarF0.e(5, i);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT COUNT(DISTINCT wh.media_backend_id) FROM watch_history wh\n        WHERE wh.media_type = 'movie'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str);
                    }
                    jjdVarF1.e(5, i);
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT COUNT(DISTINCT wh.show_backend_id) FROM watch_history wh\n        WHERE wh.media_type = 'episode'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF2.j(1);
                    } else {
                        jjdVarF2.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF2.j(4);
                    } else {
                        jjdVarF2.A(4, str);
                    }
                    jjdVarF2.e(5, i);
                    return lra.l(jjdVarF2, jjdVarF2.Z() ? (int) jjdVarF2.getLong(0) : 0);
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT MIN(wh.watched_at) FROM watch_history wh\n        WHERE wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF3.j(1);
                    } else {
                        jjdVarF3.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF3.j(2);
                    } else {
                        jjdVarF3.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF3.j(3);
                    } else {
                        jjdVarF3.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF3.j(4);
                    } else {
                        jjdVarF3.A(4, str);
                    }
                    jjdVarF3.e(5, i);
                    if (jjdVarF3.Z() && !jjdVarF3.isNull(0)) {
                        strL = jjdVarF3.L(0);
                        break;
                    } else {
                        strL = null;
                    }
                    jjdVarF3.close();
                    return strL;
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT COALESCE(SUM(play_count), 0) AS plays,\n               COALESCE(SUM(play_count - CASE WHEN has_prior THEN 0 ELSE 1 END), 0) AS rewatches FROM (\n            SELECT COUNT(*) AS play_count,\n                   -- As [getMovieRewatchCount]: an earlier play of the episode, before the range, counts too.\n                   (? IS NOT NULL AND EXISTS (\n                       SELECT 1 FROM watch_history p\n                       INDEXED BY index_watch_history_show_backend_id_season_number_episode_number\n                       WHERE p.media_type = 'episode' AND p.show_backend_id = wh.show_backend_id\n                       AND p.season_number = wh.season_number AND p.episode_number = wh.episode_number\n                       AND p.watched_at < ?\n                   )) AS has_prior\n            FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND (? IS NULL OR wh.watched_at >= ?)\n            AND (? IS NULL OR wh.watched_at < ?)\n            AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            -- Coordinates, for the reason [getDistinctEpisodeCount] documents: `media_backend_id`\n            -- has two spellings for one MDBList episode (the pull writes the synthetic\n            -- `show:season:episode`, an in-app watch writes `episodes.backend_id`), so grouping\n            -- over it splits an episode's plays into two groups of one and counts no rewatch.\n            -- Measured on a real library: 1 reported against a true 2. Trakt writes one spelling,\n            -- so it is unaffected either way (26 both ways on the same library).\n            GROUP BY wh.show_backend_id, wh.season_number, wh.episode_number\n        )\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF4.j(1);
                    } else {
                        jjdVarF4.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF4.j(2);
                    } else {
                        jjdVarF4.A(2, str2);
                    }
                    if (str2 == null) {
                        jjdVarF4.j(3);
                    } else {
                        jjdVarF4.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF4.j(4);
                    } else {
                        jjdVarF4.A(4, str2);
                    }
                    if (str == null) {
                        jjdVarF4.j(5);
                    } else {
                        jjdVarF4.A(5, str);
                    }
                    if (str == null) {
                        jjdVarF4.j(6);
                    } else {
                        jjdVarF4.A(6, str);
                    }
                    jjdVarF4.e(7, i);
                    if (!jjdVarF4.Z()) {
                        throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.cinopsys.movieshows.core.database.dao.PlayTally'.");
                    }
                    skb skbVar = new skb((int) jjdVarF4.getLong(0), (int) jjdVarF4.getLong(1));
                    jjdVarF4.close();
                    return skbVar;
                } catch (Throwable th5) {
                    jjdVarF4.close();
                    throw th5;
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        SELECT COALESCE(SUM(COALESCE(wh.runtime, sh.runtime, 45)), 0) FROM watch_history wh\n        LEFT JOIN shows sh ON sh.backend_id = wh.show_backend_id\n        WHERE wh.media_type = 'episode'\n        AND wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF5.j(1);
                    } else {
                        jjdVarF5.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF5.j(2);
                    } else {
                        jjdVarF5.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF5.j(3);
                    } else {
                        jjdVarF5.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF5.j(4);
                    } else {
                        jjdVarF5.A(4, str);
                    }
                    jjdVarF5.e(5, i);
                    return lra.l(jjdVarF5, jjdVarF5.Z() ? (int) jjdVarF5.getLong(0) : 0);
                } catch (Throwable th6) {
                    jjdVarF5.close();
                    throw th6;
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("\n        SELECT wh.backend_history_id AS backendHistoryId,\n               wh.media_type AS mediaType,\n               wh.media_backend_id AS mediaBackendId,\n               COALESCE(mc_m.tmdb_id, mc_ms.tmdb_id) AS mediaTmdbId,\n               CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n               wh.show_backend_id AS showBackendId,\n               mc_s.tmdb_id AS showTmdbId,\n               COALESCE(mc_s.title, wh.show_title) AS showTitle,\n               wh.season_number AS seasonNumber,\n               wh.episode_number AS episodeNumber,\n               wh.watched_at AS watchedAt,\n               CASE wh.media_type\n                   WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                   ELSE mc_s.fanart_url\n               END AS fanartUrl,\n               CASE wh.media_type\n                   WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                   ELSE mc_s.poster_url\n               END AS posterUrl,\n               COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n               COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        WHERE wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        ORDER BY wh.watched_at ASC\n        LIMIT 1\n        ");
                try {
                    jjdVarF6.A(1, str2);
                    jjdVarF6.A(2, str2);
                    if (str == null) {
                        jjdVarF6.j(3);
                        jjdVarF6.j(4);
                    } else {
                        jjdVarF6.A(3, str);
                        jjdVarF6.A(4, str);
                    }
                    jjdVarF6.e(5, i);
                    if (jjdVarF6.Z()) {
                        ff5Var = new ff5(jjdVarF6.L(0), jjdVarF6.L(1), jjdVarF6.L(2), jjdVarF6.isNull(3) ? null : new Integer((int) jjdVarF6.getLong(3)), jjdVarF6.isNull(4) ? null : jjdVarF6.L(4), jjdVarF6.isNull(5) ? null : jjdVarF6.L(5), jjdVarF6.isNull(6) ? null : new Integer((int) jjdVarF6.getLong(6)), jjdVarF6.isNull(7) ? null : jjdVarF6.L(7), jjdVarF6.isNull(8) ? null : new Integer((int) jjdVarF6.getLong(8)), jjdVarF6.isNull(9) ? null : new Integer((int) jjdVarF6.getLong(9)), jjdVarF6.L(10), jjdVarF6.isNull(11) ? null : jjdVarF6.L(11), jjdVarF6.isNull(12) ? null : jjdVarF6.L(12), jjdVarF6.isNull(13) ? null : jjdVarF6.L(13), jjdVarF6.isNull(14) ? null : new Integer((int) jjdVarF6.getLong(14)));
                    } else {
                        ff5Var = null;
                    }
                    return ff5Var;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT m.backend_id AS backendId, m.tmdb_id AS tmdbId,\n               COALESCE(mc.title, mcs.title, m.title) AS title,\n               COALESCE(mc.poster_url, mcs.poster_url) AS posterUrl,\n               COALESCE(mc.fanart_url, mcs.fanart_url) AS fanartUrl, m.user_rating AS userRating,\n               m.anime_type AS animeType, m.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, year, runtime, user_rating,\n                   NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title, year, runtime, user_rating,\n                   anime_type, aired_episodes FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.user_rating IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ORDER BY m.user_rating DESC, m.title ASC LIMIT ?\n        ");
                try {
                    jjdVarF7.A(1, str2);
                    jjdVarF7.A(2, str);
                    jjdVarF7.e(3, i);
                    jjdVarF7.e(4, 10L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF7.Z()) {
                        String strL3 = jjdVarF7.L(0);
                        arrayList.add(new mrc((int) jjdVarF7.getLong(5), jjdVarF7.isNull(1) ? null : new Integer((int) jjdVarF7.getLong(1)), jjdVarF7.isNull(7) ? null : new Integer((int) jjdVarF7.getLong(7)), strL3, jjdVarF7.isNull(2) ? null : jjdVarF7.L(2), jjdVarF7.isNull(3) ? null : jjdVarF7.L(3), jjdVarF7.isNull(4) ? null : jjdVarF7.L(4), jjdVarF7.isNull(6) ? null : jjdVarF7.L(6)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("\n        SELECT s.backend_id AS backendId, s.tmdb_id AS tmdbId, COALESCE(mc.title, s.title) AS title,\n               mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl, s.user_rating AS userRating,\n               s.anime_type AS animeType, s.aired_episodes AS airedEpisodes\n        FROM shows s\n        INNER JOIN (\n            SELECT DISTINCT show_backend_id FROM watch_history\n            WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n        ) wh ON s.backend_id = wh.show_backend_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.user_rating IS NOT NULL\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY s.user_rating DESC, s.title ASC LIMIT ?\n        ");
                try {
                    jjdVarF8.A(1, str2);
                    jjdVarF8.A(2, str);
                    jjdVarF8.e(3, i);
                    jjdVarF8.e(4, 10L);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        String strL4 = jjdVarF8.L(0);
                        arrayList2.add(new mrc((int) jjdVarF8.getLong(5), jjdVarF8.isNull(1) ? null : new Integer((int) jjdVarF8.getLong(1)), jjdVarF8.isNull(7) ? null : new Integer((int) jjdVarF8.getLong(7)), strL4, jjdVarF8.isNull(2) ? null : jjdVarF8.L(2), jjdVarF8.isNull(3) ? null : jjdVarF8.L(3), jjdVarF8.isNull(4) ? null : jjdVarF8.L(4), jjdVarF8.isNull(6) ? null : jjdVarF8.L(6)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF8.close();
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT wh.watched_hour AS bucket, COUNT(*) AS count\n        FROM watch_history wh\n        WHERE wh.media_type = 'episode' AND wh.watched_hour IS NOT NULL\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF9.j(1);
                    } else {
                        jjdVarF9.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF9.j(2);
                    } else {
                        jjdVarF9.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF9.j(3);
                    } else {
                        jjdVarF9.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF9.j(4);
                    } else {
                        jjdVarF9.A(4, str);
                    }
                    jjdVarF9.e(5, i);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList3.add(new l9h((int) jjdVarF9.getLong(0), (int) jjdVarF9.getLong(1)));
                        break;
                    }
                    jjdVarF9.close();
                    return arrayList3;
                } catch (Throwable th7) {
                    jjdVarF9.close();
                    throw th7;
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        SELECT wh.watched_hour AS bucket, COUNT(*) AS count\n        FROM watch_history wh\n        WHERE wh.media_type = 'movie' AND wh.watched_hour IS NOT NULL\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        GROUP BY bucket\n        ");
                try {
                    jjdVarF10.A(1, str2);
                    jjdVarF10.A(2, str2);
                    if (str == null) {
                        jjdVarF10.j(3);
                    } else {
                        jjdVarF10.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF10.j(4);
                    } else {
                        jjdVarF10.A(4, str);
                    }
                    jjdVarF10.e(5, i);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList4.add(new l9h((int) jjdVarF10.getLong(0), (int) jjdVarF10.getLong(1)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF10.close();
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("\n        SELECT wh.backend_history_id AS backendHistoryId,\n               wh.media_type AS mediaType,\n               wh.media_backend_id AS mediaBackendId,\n               COALESCE(mc_m.tmdb_id, mc_ms.tmdb_id) AS mediaTmdbId,\n               CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n               wh.show_backend_id AS showBackendId,\n               mc_s.tmdb_id AS showTmdbId,\n               COALESCE(mc_s.title, wh.show_title) AS showTitle,\n               wh.season_number AS seasonNumber,\n               wh.episode_number AS episodeNumber,\n               wh.watched_at AS watchedAt,\n               CASE wh.media_type\n                   WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                   ELSE mc_s.fanart_url\n               END AS fanartUrl,\n               CASE wh.media_type\n                   WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                   ELSE mc_s.poster_url\n               END AS posterUrl,\n               COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n               COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM watch_history wh\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        WHERE wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        ORDER BY wh.watched_at DESC\n        LIMIT 1\n        ");
                try {
                    jjdVarF11.A(1, str2);
                    jjdVarF11.A(2, str2);
                    if (str == null) {
                        jjdVarF11.j(3);
                        jjdVarF11.j(4);
                    } else {
                        jjdVarF11.A(3, str);
                        jjdVarF11.A(4, str);
                    }
                    jjdVarF11.e(5, i);
                    if (jjdVarF11.Z()) {
                        ff5Var2 = new ff5(jjdVarF11.L(0), jjdVarF11.L(1), jjdVarF11.L(2), jjdVarF11.isNull(3) ? null : new Integer((int) jjdVarF11.getLong(3)), jjdVarF11.isNull(4) ? null : jjdVarF11.L(4), jjdVarF11.isNull(5) ? null : jjdVarF11.L(5), jjdVarF11.isNull(6) ? null : new Integer((int) jjdVarF11.getLong(6)), jjdVarF11.isNull(7) ? null : jjdVarF11.L(7), jjdVarF11.isNull(8) ? null : new Integer((int) jjdVarF11.getLong(8)), jjdVarF11.isNull(9) ? null : new Integer((int) jjdVarF11.getLong(9)), jjdVarF11.L(10), jjdVarF11.isNull(11) ? null : jjdVarF11.L(11), jjdVarF11.isNull(12) ? null : jjdVarF11.L(12), jjdVarF11.isNull(13) ? null : jjdVarF11.L(13), jjdVarF11.isNull(14) ? null : new Integer((int) jjdVarF11.getLong(14)));
                    } else {
                        ff5Var2 = null;
                    }
                    return ff5Var2;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("\n        SELECT MAX(wh.watched_at) FROM watch_history wh\n        WHERE wh.watched_at != 'unknown'\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF12.j(1);
                    } else {
                        jjdVarF12.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF12.j(2);
                    } else {
                        jjdVarF12.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF12.j(3);
                    } else {
                        jjdVarF12.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF12.j(4);
                    } else {
                        jjdVarF12.A(4, str);
                    }
                    jjdVarF12.e(5, i);
                    if (jjdVarF12.Z() && !jjdVarF12.isNull(0)) {
                        strL2 = jjdVarF12.L(0);
                        break;
                    } else {
                        strL2 = null;
                    }
                    jjdVarF12.close();
                    return strL2;
                } catch (Throwable th8) {
                    jjdVarF12.close();
                    throw th8;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return z(obj);
            case 14:
                return A(obj);
            case 15:
                return B(obj);
            case 16:
                return C(obj);
            case 17:
                return E(obj);
            case 18:
                return F(obj);
            case 19:
                return G(obj);
            case 20:
                return H(obj);
            case 21:
                return I(obj);
            case 22:
                return J(obj);
            case 23:
                return K(obj);
            case 24:
                return L(obj);
            case 25:
                return M(obj);
            case 26:
                return N(obj);
            default:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT s.year FROM shows s\n        INNER JOIN (\n            SELECT DISTINCT show_backend_id FROM watch_history\n            WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n        ) wh ON s.backend_id = wh.show_backend_id\n        WHERE s.year IS NOT NULL\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    jjdVarF13.A(1, str2);
                    jjdVarF13.A(2, str);
                    jjdVarF13.e(3, i);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList5.add(new Integer((int) jjdVarF13.getLong(0)));
                    }
                    jjdVarF13.close();
                    return arrayList5;
                } catch (Throwable th9) {
                    jjdVarF13.close();
                    throw th9;
                }
        }
    }
}
