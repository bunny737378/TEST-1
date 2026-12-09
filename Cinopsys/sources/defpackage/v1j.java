package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class v1j extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1j(int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((v1j) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((v1j) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((v1j) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                v1j v1jVar = new v1j(this.y, ja3Var, (byte) 0);
                v1jVar.x = obj;
                return v1jVar;
            case 1:
                v1j v1jVar2 = new v1j(this.y, ja3Var, (byte) 1);
                v1jVar2.x = obj;
                return v1jVar2;
            default:
                v1j v1jVar3 = new v1j(this.y, ja3Var, (byte) 2);
                v1jVar3.x = obj;
                return v1jVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = 5;
        int i2 = 4;
        int i3 = 3;
        int i4 = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj2).f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            COALESCE(wh.media_tmdb_id, m.tmdb_id) AS mediaTmdbId,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id, s_af.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                ELSE mc_s.poster_url\n            END AS posterUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                ELSE mc_s.fanart_url\n            END AS fanartUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(m.rating, s_af.rating)\n                ELSE ep_r.rating\n            END AS rating,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(s_af.is_anime, 0)\n                ELSE COALESCE(s.is_anime, 0)\n            END AS isAnime,\n            COALESCE(s.english_title, s_af.english_title) AS englishTitle,\n            COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n            COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE NOT (wh.watched_at = 'unknown' OR wh.watched_at LIKE '1970-01-01%')\n            ORDER BY wh.watched_at DESC, wh.id DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN movies m ON wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id\n            AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON wh.media_type = 'episode' AND ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY wh.watched_at DESC, wh.id DESC\n        ");
                try {
                    jjdVarF0.e(1, i4);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new ne6(jjdVarF0.L(0), jjdVarF0.L(1), jjdVarF0.L(2), jjdVarF0.L(i3), jjdVarF0.L(i2), jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i)), jjdVarF0.isNull(6) ? null : jjdVarF0.L(6), jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9)), jjdVarF0.isNull(10) ? null : jjdVarF0.L(10), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                        i = 5;
                        i2 = 4;
                        i3 = 3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = ((bjd) obj2).f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            COALESCE(wh.media_tmdb_id, m.tmdb_id) AS mediaTmdbId,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.title, mc_ms.title, wh.media_title)\n                ELSE wh.media_title\n            END AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id, s_af.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url)\n                ELSE mc_s.poster_url\n            END AS posterUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(mc_m.fanart_url, mc_ms.fanart_url)\n                ELSE mc_s.fanart_url\n            END AS fanartUrl,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(m.rating, s_af.rating)\n                ELSE ep_r.rating\n            END AS rating,\n            CASE wh.media_type\n                WHEN 'movie' THEN COALESCE(s_af.is_anime, 0)\n                ELSE COALESCE(s.is_anime, 0)\n            END AS isAnime,\n            COALESCE(s.english_title, s_af.english_title) AS englishTitle,\n            COALESCE(s.anime_type, s_af.anime_type) AS animeType,\n            COALESCE(s.aired_episodes, s_af.aired_episodes) AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE (wh.watched_at = 'unknown' OR wh.watched_at LIKE '1970-01-01%')\n            ORDER BY wh.id DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN movies m ON wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id\n            AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON wh.media_type = 'episode' AND ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY wh.id DESC\n        ");
                try {
                    jjdVarF1.e(1, i4);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new ne6(jjdVarF1.L(0), jjdVarF1.L(1), jjdVarF1.L(2), jjdVarF1.L(3), jjdVarF1.L(4), jjdVarF1.isNull(11) ? null : new Integer((int) jjdVarF1.getLong(11)), jjdVarF1.isNull(12) ? null : jjdVarF1.L(12), jjdVarF1.isNull(5) ? null : new Integer((int) jjdVarF1.getLong(5)), jjdVarF1.isNull(6) ? null : jjdVarF1.L(6), jjdVarF1.isNull(13) ? null : new Integer((int) jjdVarF1.getLong(13)), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)), jjdVarF1.isNull(8) ? null : new Integer((int) jjdVarF1.getLong(8)), jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : jjdVarF1.L(10), jjdVarF1.isNull(15) ? null : jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : new Double(jjdVarF1.getDouble(17)), ((int) jjdVarF1.getLong(18)) != 0, jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : new Integer((int) jjdVarF1.getLong(21))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                t3a t3aVar = (t3a) obj2;
                d26.N(obj);
                qpb qpbVar = new qpb("widget_global_opacity");
                Integer num = new Integer(i4);
                t3aVar.getClass();
                t3aVar.f(qpbVar, num);
                return woi.a;
        }
    }
}
