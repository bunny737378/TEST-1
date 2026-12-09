package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nud extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nud(int i, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = i;
        this.y = str;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            wh.media_tmdb_id AS mediaTmdbId,\n            wh.media_title AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            mc_s.poster_url AS posterUrl,\n            mc_s.fanart_url AS fanartUrl,\n            ep_r.rating AS rating,\n            COALESCE(s.is_anime, 0) AS isAnime,\n            s.english_title AS englishTitle,\n            s.anime_type AS animeType,\n            s.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.show_backend_id = ?\n            ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        LEFT JOIN media_cache mc_s ON wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            int i2 = 2;
            jjdVarF0.e(2, this.z);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(i);
                String strL3 = jjdVarF0.L(i2);
                String strL4 = jjdVarF0.L(3);
                String strL5 = jjdVarF0.L(4);
                Integer num = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL6 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Integer num2 = jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7));
                Integer num3 = jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8));
                Integer num4 = jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9));
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                arrayList.add(new ne6(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), num, strL6, jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), num2, num3, num4, strL7, jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                i2 = 2;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            COALESCE(wh.media_tmdb_id, m.tmdb_id) AS mediaTmdbId,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id, s_af.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                ELSE mc_s.poster_url\n            END AS posterUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                ELSE mc_s.fanart_url\n            END AS fanartUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(m.rating, s_af.rating)\n                ELSE ep_r.rating\n            END AS rating,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(s_af.is_anime, 0)\n                ELSE COALESCE(s.is_anime, 0)\n            END AS isAnime,\n            COALESCE(s.english_title, s_af.english_title) AS englishTitle,\n            COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n            COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.media_type = ? AND NOT (wh.watched_at = 'unknown' OR wh.watched_at LIKE '1970-01-01%')\n            ORDER BY wh.watched_at DESC, wh.id DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN movies m ON wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id\n            AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON wh.media_type = 'episode' AND ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY wh.watched_at DESC, wh.id DESC\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            int i2 = 2;
            jjdVarF0.e(2, this.z);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(i);
                String strL3 = jjdVarF0.L(i2);
                String strL4 = jjdVarF0.L(3);
                String strL5 = jjdVarF0.L(4);
                Integer num = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL6 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Integer num2 = jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7));
                Integer num3 = jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8));
                Integer num4 = jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9));
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                arrayList.add(new ne6(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), num, strL6, jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), num2, num3, num4, strL7, jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                i2 = 2;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            COALESCE(wh.media_tmdb_id, m.tmdb_id) AS mediaTmdbId,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id, s_af.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                ELSE mc_s.poster_url\n            END AS posterUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                ELSE mc_s.fanart_url\n            END AS fanartUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(m.rating, s_af.rating)\n                ELSE ep_r.rating\n            END AS rating,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(s_af.is_anime, 0)\n                ELSE COALESCE(s.is_anime, 0)\n            END AS isAnime,\n            COALESCE(s.english_title, s_af.english_title) AS englishTitle,\n            COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n            COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.media_type = ? AND (wh.watched_at = 'unknown' OR wh.watched_at LIKE '1970-01-01%')\n            ORDER BY wh.id DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN movies m ON wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id\n            AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON wh.media_type = 'episode' AND ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY wh.id DESC\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            int i2 = 2;
            jjdVarF0.e(2, this.z);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(i);
                String strL3 = jjdVarF0.L(i2);
                String strL4 = jjdVarF0.L(3);
                String strL5 = jjdVarF0.L(4);
                Integer num = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL6 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Integer num2 = jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7));
                Integer num3 = jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8));
                Integer num4 = jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9));
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                arrayList.add(new ne6(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), num, strL6, jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), num2, num3, num4, strL7, jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                i2 = 2;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            COALESCE(wh.media_tmdb_id, m.tmdb_id) AS mediaTmdbId,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n            wh.show_tmdb_id AS showTmdbId,\n            wh.show_title AS showTitle,\n            COALESCE(mc_m.poster_url, mc_ms.poster_url) AS posterUrl,\n            COALESCE(mc_m.fanart_url, mc_ms.fanart_url) AS fanartUrl,\n            COALESCE(m.rating, s_af.rating) AS rating,\n            COALESCE(s_af.is_anime, 0) AS isAnime,\n            s_af.english_title AS englishTitle,\n            s_af.anime_type AS animeType,\n            s_af.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.media_type = 'movie' AND wh.media_backend_id = ?\n            ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN movies m ON wh.media_backend_id = m.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, this.y);
            int i2 = 2;
            jjdVarF0.e(2, this.z);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(i);
                String strL3 = jjdVarF0.L(i2);
                String strL4 = jjdVarF0.L(3);
                String strL5 = jjdVarF0.L(4);
                Integer num = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL6 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Integer num2 = jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7));
                Integer num3 = jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8));
                Integer num4 = jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9));
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                arrayList.add(new ne6(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), num, strL6, jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), num2, num3, num4, strL7, jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                i2 = 2;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 3:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 4:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 5:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 6:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 7:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 8:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 9:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 10:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 11:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 12:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 14:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 15:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 16:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 17:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 18:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 19:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 20:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 21:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 22:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 23:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 24:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 25:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 26:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 27:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            case 28:
                return ((nud) v(ja3Var, bjdVar)).x(woiVar);
            default:
                ((nud) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        int i = this.z;
        switch (b) {
            case 0:
                nud nudVar = new nud(str, i, ja3Var, (byte) 0);
                nudVar.x = obj;
                return nudVar;
            case 1:
                nud nudVar2 = new nud(str, i, ja3Var, (byte) 1);
                nudVar2.x = obj;
                return nudVar2;
            case 2:
                nud nudVar3 = new nud(str, i, ja3Var, (byte) 2);
                nudVar3.x = obj;
                return nudVar3;
            case 3:
                nud nudVar4 = new nud(str, i, ja3Var, (byte) 3);
                nudVar4.x = obj;
                return nudVar4;
            case 4:
                nud nudVar5 = new nud(str, i, ja3Var, (byte) 4);
                nudVar5.x = obj;
                return nudVar5;
            case 5:
                nud nudVar6 = new nud(str, i, ja3Var, (byte) 5);
                nudVar6.x = obj;
                return nudVar6;
            case 6:
                nud nudVar7 = new nud(str, i, ja3Var, (byte) 6);
                nudVar7.x = obj;
                return nudVar7;
            case 7:
                nud nudVar8 = new nud(i, str, ja3Var, (byte) 7);
                nudVar8.x = obj;
                return nudVar8;
            case 8:
                nud nudVar9 = new nud(i, str, ja3Var, (byte) 8);
                nudVar9.x = obj;
                return nudVar9;
            case 9:
                nud nudVar10 = new nud(i, str, ja3Var, (byte) 9);
                nudVar10.x = obj;
                return nudVar10;
            case 10:
                nud nudVar11 = new nud(i, str, ja3Var, (byte) 10);
                nudVar11.x = obj;
                return nudVar11;
            case 11:
                nud nudVar12 = new nud(i, str, ja3Var, (byte) 11);
                nudVar12.x = obj;
                return nudVar12;
            case 12:
                nud nudVar13 = new nud(i, str, ja3Var, (byte) 12);
                nudVar13.x = obj;
                return nudVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                nud nudVar14 = new nud(i, str, ja3Var, (byte) 13);
                nudVar14.x = obj;
                return nudVar14;
            case 14:
                nud nudVar15 = new nud(i, str, ja3Var, (byte) 14);
                nudVar15.x = obj;
                return nudVar15;
            case 15:
                nud nudVar16 = new nud(i, str, ja3Var, (byte) 15);
                nudVar16.x = obj;
                return nudVar16;
            case 16:
                nud nudVar17 = new nud(i, str, ja3Var, (byte) 16);
                nudVar17.x = obj;
                return nudVar17;
            case 17:
                nud nudVar18 = new nud(i, str, ja3Var, (byte) 17);
                nudVar18.x = obj;
                return nudVar18;
            case 18:
                nud nudVar19 = new nud(i, str, ja3Var, (byte) 18);
                nudVar19.x = obj;
                return nudVar19;
            case 19:
                nud nudVar20 = new nud(i, str, ja3Var, (byte) 19);
                nudVar20.x = obj;
                return nudVar20;
            case 20:
                nud nudVar21 = new nud(str, i, ja3Var, (byte) 20);
                nudVar21.x = obj;
                return nudVar21;
            case 21:
                nud nudVar22 = new nud(str, i, ja3Var, (byte) 21);
                nudVar22.x = obj;
                return nudVar22;
            case 22:
                nud nudVar23 = new nud(str, i, ja3Var, (byte) 22);
                nudVar23.x = obj;
                return nudVar23;
            case 23:
                nud nudVar24 = new nud(str, i, ja3Var, (byte) 23);
                nudVar24.x = obj;
                return nudVar24;
            case 24:
                nud nudVar25 = new nud(str, i, ja3Var, (byte) 24);
                nudVar25.x = obj;
                return nudVar25;
            case 25:
                nud nudVar26 = new nud(str, i, ja3Var, (byte) 25);
                nudVar26.x = obj;
                return nudVar26;
            case 26:
                nud nudVar27 = new nud(str, i, ja3Var, (byte) 26);
                nudVar27.x = obj;
                return nudVar27;
            case 27:
                nud nudVar28 = new nud(str, i, ja3Var, (byte) 27);
                nudVar28.x = obj;
                return nudVar28;
            case 28:
                nud nudVar29 = new nud(str, i, ja3Var, (byte) 28);
                nudVar29.x = obj;
                return nudVar29;
            default:
                nud nudVar30 = new nud(i, str, ja3Var, (byte) 29);
                nudVar30.x = obj;
                return nudVar30;
        }
    }

    /* JADX WARN: Code duplicated, block: B:292:0x0537  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Boolean boolValueOf;
        String strL;
        byte b = this.w;
        z = false;
        boolean z = false;
        woi woiVar = woi.a;
        String str = this.y;
        int i = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE seasons SET completed_episodes = MAX(COALESCE(completed_episodes, 0) - 1, 0) WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.e(2, i);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM seasons WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.e(2, i);
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF1, "season_number");
                    int iP4 = dtk.p(jjdVarF1, "backend_id");
                    int iP5 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP6 = dtk.p(jjdVarF1, "aired_episodes");
                    int iP7 = dtk.p(jjdVarF1, "completed_episodes");
                    int iP8 = dtk.p(jjdVarF1, "is_in_watchlist");
                    int iP9 = dtk.p(jjdVarF1, "watchlisted_at");
                    int iP10 = dtk.p(jjdVarF1, "last_watched_at");
                    int iP11 = dtk.p(jjdVarF1, "user_rating");
                    int iP12 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP13 = dtk.p(jjdVarF1, "rated_at");
                    int iP14 = dtk.p(jjdVarF1, "tvdb_id");
                    return jjdVarF1.Z() ? new xzd(jjdVarF1.getLong(iP), jjdVarF1.L(iP2), (int) jjdVarF1.getLong(iP3), jjdVarF1.isNull(iP4) ? null : jjdVarF1.L(iP4), jjdVarF1.isNull(iP5) ? null : new Integer((int) jjdVarF1.getLong(iP5)), jjdVarF1.isNull(iP6) ? null : new Integer((int) jjdVarF1.getLong(iP6)), jjdVarF1.isNull(iP7) ? null : new Integer((int) jjdVarF1.getLong(iP7)), ((int) jjdVarF1.getLong(iP8)) != 0, jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9), jjdVarF1.isNull(iP10) ? null : jjdVarF1.L(iP10), jjdVarF1.isNull(iP11) ? null : new Integer((int) jjdVarF1.getLong(iP11)), jjdVarF1.isNull(iP12) ? null : new Double(jjdVarF1.getDouble(iP12)), jjdVarF1.isNull(iP13) ? null : jjdVarF1.L(iP13), jjdVarF1.isNull(iP14) ? null : jjdVarF1.L(iP14), ((int) jjdVarF1.getLong(dtk.p(jjdVarF1, "rating_remote_confirmed"))) != 0) : null;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("UPDATE seasons SET completed_episodes = COALESCE(completed_episodes, 0) + 1 WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.e(2, i);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT is_in_watchlist FROM seasons WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF3.A(1, str);
                    jjdVarF3.e(2, i);
                    if (jjdVarF3.Z()) {
                        Integer num = jjdVarF3.isNull(0) ? null : new Integer((int) jjdVarF3.getLong(0));
                        if (num != null) {
                            boolValueOf = Boolean.valueOf(num.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        break;
                    } else {
                        boolValueOf = null;
                    }
                    return boolValueOf;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT last_watched_at FROM seasons WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.e(2, i);
                    if (jjdVarF4.Z() && !jjdVarF4.isNull(0)) {
                        strL = jjdVarF4.L(0);
                        break;
                    } else {
                        strL = null;
                    }
                    return strL;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT user_rating, user_rating_precise FROM seasons WHERE show_backend_id = ? AND season_number = ?");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.e(2, i);
                    return jjdVarF5.Z() ? new ttc(jjdVarF5.isNull(0) ? null : new Integer((int) jjdVarF5.getLong(0)), jjdVarF5.isNull(1) ? null : new Double(jjdVarF5.getDouble(1))) : null;
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT COUNT(*) FROM sync_queue WHERE backend_id = ? AND media_type = 'SEASON' AND season_number = ? AND operation_type IN ('ADD_RATING', 'REMOVE_RATING') AND COALESCE(last_error, '') != 'error_wetrakr_refused'");
                try {
                    jjdVarF6.A(1, str);
                    jjdVarF6.e(2, i);
                    return lra.l(jjdVarF6, jjdVarF6.Z() ? (int) jjdVarF6.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF6.close();
                    throw th;
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("UPDATE shows SET completed_episodes = MAX(COALESCE(completed_episodes, 0) - ?, 0) WHERE backend_id = ?");
                try {
                    jjdVarF7.e(1, i);
                    jjdVarF7.A(2, str);
                    jjdVarF7.Z();
                    return woiVar;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("UPDATE shows SET plays = MAX(plays - ?, 0) WHERE backend_id = ?");
                try {
                    jjdVarF8.e(1, i);
                    jjdVarF8.A(2, str);
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("UPDATE shows SET specials_completed = MAX(COALESCE(specials_completed, 0) - ?, 0) WHERE backend_id = ?");
                try {
                    jjdVarF9.e(1, i);
                    jjdVarF9.A(2, str);
                    jjdVarF9.Z();
                    return woiVar;
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("UPDATE shows SET completed_episodes = COALESCE(completed_episodes, 0) + ? WHERE backend_id = ?");
                try {
                    jjdVarF10.e(1, i);
                    jjdVarF10.A(2, str);
                    jjdVarF10.Z();
                    return woiVar;
                } finally {
                    jjdVarF10.close();
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("UPDATE shows SET plays = plays + ? WHERE backend_id = ?");
                try {
                    jjdVarF11.e(1, i);
                    jjdVarF11.A(2, str);
                    jjdVarF11.Z();
                    return woiVar;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("UPDATE shows SET specials_completed = COALESCE(specials_completed, 0) + ? WHERE backend_id = ?");
                try {
                    jjdVarF12.e(1, i);
                    jjdVarF12.A(2, str);
                    jjdVarF12.Z();
                    return woiVar;
                } finally {
                    jjdVarF12.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("UPDATE shows SET completed_episodes = ? WHERE backend_id = ?");
                try {
                    jjdVarF13.e(1, i);
                    jjdVarF13.A(2, str);
                    jjdVarF13.Z();
                    return woiVar;
                } finally {
                    jjdVarF13.close();
                }
            case 14:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("UPDATE shows SET plays = ? WHERE backend_id = ?");
                try {
                    jjdVarF14.e(1, i);
                    jjdVarF14.A(2, str);
                    jjdVarF14.Z();
                    return woiVar;
                } finally {
                    jjdVarF14.close();
                }
            case 15:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("UPDATE shows SET plays = MAX(plays, ?) WHERE backend_id = ?");
                try {
                    jjdVarF15.e(1, i);
                    jjdVarF15.A(2, str);
                    jjdVarF15.Z();
                    return woiVar;
                } finally {
                    jjdVarF15.close();
                }
            case 16:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0("UPDATE shows SET specials_completed = ? WHERE backend_id = ?");
                try {
                    jjdVarF16.e(1, i);
                    jjdVarF16.A(2, str);
                    jjdVarF16.Z();
                    return woiVar;
                } finally {
                    jjdVarF16.close();
                }
            case 17:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0("UPDATE shows SET tmdb_id = ? WHERE backend_id = ?");
                try {
                    jjdVarF17.e(1, i);
                    jjdVarF17.A(2, str);
                    jjdVarF17.Z();
                    return woiVar;
                } finally {
                    jjdVarF17.close();
                }
            case 18:
                bjd bjdVar19 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF18 = bjdVar19.f0("DELETE FROM title_countries WHERE tmdb_id = ? AND media_type = ?");
                try {
                    jjdVarF18.e(1, i);
                    jjdVarF18.A(2, str);
                    jjdVarF18.Z();
                    return woiVar;
                } finally {
                    jjdVarF18.close();
                }
            case 19:
                bjd bjdVar20 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF19 = bjdVar20.f0("SELECT EXISTS(SELECT 1 FROM title_countries WHERE tmdb_id = ? AND media_type = ?)");
                try {
                    jjdVarF19.e(1, i);
                    jjdVarF19.A(2, str);
                    if (jjdVarF19.Z() && ((int) jjdVarF19.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF19.close();
                }
            case 20:
                bjd bjdVar21 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF20 = bjdVar21.f0("SELECT COUNT(*) FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND season_number = ? AND provenance IN ('SYNCED','UNKNOWN')");
                try {
                    jjdVarF20.A(1, str);
                    jjdVarF20.e(2, i);
                    return lra.l(jjdVarF20, jjdVarF20.Z() ? (int) jjdVarF20.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF20.close();
                    throw th2;
                }
            case 21:
                bjd bjdVar22 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF21 = bjdVar22.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE show_backend_id = ? AND season_number = ?\n        AND backend_history_id NOT LIKE 'local_%' AND backend_history_id != ''\n        ORDER BY id\n    ");
                try {
                    jjdVarF21.A(1, str);
                    jjdVarF21.e(2, i);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF21.Z()) {
                        arrayList.add(jjdVarF21.L(0));
                    }
                    jjdVarF21.close();
                    return arrayList;
                } catch (Throwable th3) {
                    jjdVarF21.close();
                    throw th3;
                }
            case 22:
                bjd bjdVar23 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF22 = bjdVar23.f0("SELECT DISTINCT season_number, episode_number FROM watch_history WHERE show_backend_id = ? AND season_number = ? AND media_type = 'episode' AND provenance = 'LOCAL'");
                try {
                    jjdVarF22.A(1, str);
                    jjdVarF22.e(2, i);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF22.Z()) {
                        arrayList2.add(new tpi((int) jjdVarF22.getLong(0), (int) jjdVarF22.getLong(1)));
                    }
                    jjdVarF22.close();
                    return arrayList2;
                } catch (Throwable th4) {
                    jjdVarF22.close();
                    throw th4;
                }
            case 23:
                bjd bjdVar24 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF23 = bjdVar24.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            wh.media_tmdb_id AS mediaTmdbId,\n            wh.media_title AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            mc_s.poster_url AS posterUrl,\n            mc_s.fanart_url AS fanartUrl,\n            ep_r.rating AS rating,\n            COALESCE(s.is_anime, 0) AS isAnime,\n            s.english_title AS englishTitle,\n            s.anime_type AS animeType,\n            s.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.media_type = 'episode' AND wh.media_backend_id = ?\n            ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        LEFT JOIN media_cache mc_s ON wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n        ");
                try {
                    jjdVarF23.A(1, str);
                    jjdVarF23.e(2, i);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF23.Z()) {
                        arrayList3.add(new ne6(jjdVarF23.L(0), jjdVarF23.L(1), jjdVarF23.L(2), jjdVarF23.L(3), jjdVarF23.L(4), jjdVarF23.isNull(11) ? null : new Integer((int) jjdVarF23.getLong(11)), jjdVarF23.isNull(12) ? null : jjdVarF23.L(12), jjdVarF23.isNull(5) ? null : new Integer((int) jjdVarF23.getLong(5)), jjdVarF23.isNull(6) ? null : jjdVarF23.L(6), jjdVarF23.isNull(13) ? null : new Integer((int) jjdVarF23.getLong(13)), jjdVarF23.isNull(14) ? null : jjdVarF23.L(14), jjdVarF23.isNull(19) ? null : jjdVarF23.L(19), jjdVarF23.isNull(7) ? null : new Integer((int) jjdVarF23.getLong(7)), jjdVarF23.isNull(8) ? null : new Integer((int) jjdVarF23.getLong(8)), jjdVarF23.isNull(9) ? null : new Integer((int) jjdVarF23.getLong(9)), jjdVarF23.isNull(10) ? null : jjdVarF23.L(10), jjdVarF23.isNull(15) ? null : jjdVarF23.L(15), jjdVarF23.isNull(16) ? null : jjdVarF23.L(16), jjdVarF23.isNull(17) ? null : new Double(jjdVarF23.getDouble(17)), ((int) jjdVarF23.getLong(18)) != 0, jjdVarF23.isNull(20) ? null : jjdVarF23.L(20), jjdVarF23.isNull(21) ? null : new Integer((int) jjdVarF23.getLong(21))));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF23.close();
                }
            case 24:
                return z(obj);
            case 25:
                return A(obj);
            case 26:
                return B(obj);
            case 27:
                bjd bjdVar25 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF24 = bjdVar25.f0("\n        SELECT\n            CAST(strftime('%H', datetime(wh.watched_at, 'localtime')) AS INTEGER) AS hourKey,\n            COUNT(*) AS plays,\n            SUM(CASE WHEN wh.media_type = 'movie' THEN 1 ELSE 0 END) AS movies\n        FROM watch_history wh\n        WHERE wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) IS NOT NULL\n        AND date(datetime(wh.watched_at, 'localtime')) >= ?\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        GROUP BY hourKey\n        ");
                try {
                    jjdVarF24.A(1, str);
                    jjdVarF24.e(2, i);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF24.Z()) {
                        arrayList4.add(new gl6((int) jjdVarF24.getLong(0), (int) jjdVarF24.getLong(1), (int) jjdVarF24.getLong(2)));
                    }
                    jjdVarF24.close();
                    return arrayList4;
                } catch (Throwable th5) {
                    jjdVarF24.close();
                    throw th5;
                }
            case 28:
                return C(obj);
            default:
                bjd bjdVar26 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF25 = bjdVar26.f0("DELETE FROM watch_providers WHERE tmdb_id = ? AND media_type = ?");
                try {
                    jjdVarF25.e(1, i);
                    jjdVarF25.A(2, str);
                    jjdVarF25.Z();
                    return woiVar;
                } finally {
                    jjdVarF25.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nud(String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = i;
    }
}
