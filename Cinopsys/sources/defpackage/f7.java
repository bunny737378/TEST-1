package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class f7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(String str, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.z = str;
        this.y = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                ((f7) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((f7) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((f7) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                return ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 7:
                return ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((f7) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.y;
        String str = this.z;
        switch (b) {
            case 0:
                f7 f7Var = new f7(z, str, ja3Var, (byte) 0);
                f7Var.x = obj;
                return f7Var;
            case 1:
                f7 f7Var2 = new f7(z, str, ja3Var, (byte) 1);
                f7Var2.x = obj;
                return f7Var2;
            case 2:
                f7 f7Var3 = new f7(z, str, ja3Var, (byte) 2);
                f7Var3.x = obj;
                return f7Var3;
            case 3:
                f7 f7Var4 = new f7(z, str, ja3Var, (byte) 3);
                f7Var4.x = obj;
                return f7Var4;
            case 4:
                f7 f7Var5 = new f7(str, z ? 1 : 0, ja3Var, (byte) 4);
                f7Var5.x = obj;
                return f7Var5;
            case 5:
                f7 f7Var6 = new f7(z, str, ja3Var, (byte) 5);
                f7Var6.x = obj;
                return f7Var6;
            case 6:
                f7 f7Var7 = new f7(z, str, ja3Var, (byte) 6);
                f7Var7.x = obj;
                return f7Var7;
            case 7:
                f7 f7Var8 = new f7(str, z, ja3Var);
                f7Var8.x = obj;
                return f7Var8;
            default:
                f7 f7Var9 = new f7(str, z ? 1 : 0, ja3Var, (byte) 8);
                f7Var9.x = obj;
                return f7Var9;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.y;
        String str = this.z;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj2).f0("SELECT COALESCE((SELECT MAX((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01')) FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1 AND (? = 1 OR e.season_number > 0)), '') AS day, (SELECT t.title FROM shows t WHERE t.backend_id = s.backend_id) AS name, NULL AS season, NULL AS episode FROM (\n        SELECT s.backend_id AS backend_id, CASE\n            WHEN (h_dropped.backend_id IS NOT NULL OR h_calendar.backend_id IS NOT NULL)\n                 AND (COALESCE(ep.total_completed, 0) > 0 OR s.is_in_watchlist = 1) THEN 'on_hold'\n            WHEN COALESCE(ep.total_completed, 0) = 0 THEN CASE WHEN s.is_in_watchlist = 1 THEN 'watchlist' END\n            WHEN COALESCE(ep.total_aired, 0) > 0 AND COALESCE(ep.total_watched_aired, 0) < COALESCE(ep.total_aired, 0) THEN 'watching'\n            WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) < COALESCE(ep.total_episodes, 0) THEN 'watching'\n            WHEN LOWER(COALESCE(s.status, '')) IN ('ended', 'canceled', 'cancelled') THEN 'finished'\n            ELSE 'caught_up'\n        END AS status\n        \n        FROM shows s\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n    \n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 THEN 1 ELSE 0 END) AS total_completed,\n                SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired,\n                COUNT(*) AS total_episodes\n            FROM episodes e\n            WHERE (? = 1 OR e.season_number > 0)\n    \n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE COALESCE(s.anime_type, '') != 'movie'\n    ) s WHERE s.status = 'finished' ORDER BY day, name");
                long j = z ? 1L : 0L;
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.A(2, str);
                    jjdVarF0.A(3, str);
                    jjdVarF0.e(4, j);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new ku3(jjdVarF0.isNull(2) ? null : new Integer((int) jjdVarF0.getLong(2)), jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3)), jjdVarF0.L(0), jjdVarF0.isNull(1) ? null : jjdVarF0.L(1)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                t3a t3aVar = (t3a) obj2;
                d26.N(obj);
                qpb qpbVar = rj2.c;
                Set set = (Set) t3aVar.c(qpbVar);
                if (set == null) {
                    set = tp4.q;
                }
                t3aVar.f(qpbVar, z ? cce.o0(set, str) : cce.k0(set, str));
                return woiVar;
            case 2:
                t3a t3aVar2 = (t3a) obj2;
                d26.N(obj);
                t3aVar2.e(z ? s24.j : s24.i, str);
                return woiVar;
            case 3:
                t3a t3aVar3 = (t3a) obj2;
                d26.N(obj);
                t3aVar3.e(z ? s24.h : s24.g, str);
                return woiVar;
            case 4:
                d26.N(obj);
                jjd jjdVarF1 = ((bjd) obj2).f0("\n        SELECT\n            s.backend_id AS showBackendId, s.tmdb_id AS showTmdbId,\n            COALESCE(mc.title, s.title) AS showTitle, s.english_title AS englishTitle, s.year AS showYear,\n            s.rating AS showRating, s.user_rating AS showUserRating,\n            COALESCE(s.runtime, mc.runtime) AS showRuntime, s.is_in_watchlist AS isInWatchlist,\n            COALESCE(s.completed_episodes, 0) AS completedEpisodes,\n            COALESCE(s.aired_episodes, 0) AS airedEpisodes,\n            e.season_number AS seasonNumber, e.episode_number AS episodeNumber,\n            e.title AS episodeTitle, e.backend_id AS episodeBackendId,\n            e.first_aired AS firstAired,\n            mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl, mc.poster_colors AS posterColors,\n            mc.overview AS overview, mc.certification AS certification,\n            COALESCE(gj.genre_names, mc.genres) AS genres, mc.network AS network,\n            s.imdb_id AS showImdbId,\n            e.episode_type AS episodeType,\n            e.is_watched AS isWatched\n        FROM episodes e\n        INNER JOIN shows s ON e.show_backend_id = s.backend_id\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND (\n                (h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))\n                OR (\n                    h.media_type = 'SEASON'\n                    AND h.season_number = e.season_number\n                    AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n                )\n            )\n        WHERE ((COALESCE(s.completed_episodes, 0) + COALESCE(s.specials_completed, 0)) > 0 OR s.is_in_watchlist = 1)\n        AND e.first_aired IS NOT NULL AND e.first_aired >= ?\n        AND h.backend_id IS NULL\n        AND (? < 0 OR COALESCE(s.is_anime, 0) = ?)\n        ORDER BY e.first_aired ASC\n        LIMIT 50\n        ");
                try {
                    jjdVarF1.A(1, str);
                    long j2 = z ? 1L : 0L;
                    jjdVarF1.e(2, j2);
                    jjdVarF1.e(3, j2);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new jv1(jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(4) ? null : new Integer((int) jjdVarF1.getLong(4)), jjdVarF1.isNull(5) ? null : new Double(jjdVarF1.getDouble(5)), jjdVarF1.isNull(6) ? null : new Integer((int) jjdVarF1.getLong(6)), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)), ((int) jjdVarF1.getLong(8)) != 0, jjdVarF1.isNull(9) ? null : new Integer((int) jjdVarF1.getLong(9)), jjdVarF1.isNull(10) ? null : new Integer((int) jjdVarF1.getLong(10)), (int) jjdVarF1.getLong(11), (int) jjdVarF1.getLong(12), jjdVarF1.isNull(13) ? null : jjdVarF1.L(13), jjdVarF1.isNull(14) ? null : jjdVarF1.L(14), jjdVarF1.L(15), jjdVarF1.isNull(16) ? null : jjdVarF1.L(16), jjdVarF1.isNull(17) ? null : jjdVarF1.L(17), jjdVarF1.isNull(18) ? null : jjdVarF1.L(18), jjdVarF1.isNull(19) ? null : jjdVarF1.L(19), jjdVarF1.isNull(20) ? null : jjdVarF1.L(20), jjdVarF1.isNull(21) ? null : jjdVarF1.L(21), jjdVarF1.isNull(22) ? null : jjdVarF1.L(22), jjdVarF1.isNull(23) ? null : jjdVarF1.L(23), jjdVarF1.isNull(24) ? null : jjdVarF1.L(24), jjdVarF1.isNull(3) ? null : jjdVarF1.L(3), ((int) jjdVarF1.getLong(25)) != 0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 5:
                d26.N(obj);
                jjd jjdVarF2 = ((bjd) obj2).f0("UPDATE local_lists SET is_dynamic = ? WHERE local_id = ?");
                try {
                    jjdVarF2.e(1, z ? 1L : 0L);
                    jjdVarF2.A(2, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 6:
                d26.N(obj);
                jjd jjdVarF3 = ((bjd) obj2).f0("UPDATE local_lists SET show_progress = ? WHERE local_id = ?");
                try {
                    jjdVarF3.e(1, z ? 1L : 0L);
                    jjdVarF3.A(2, str);
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
            case 7:
                d26.N(obj);
                jjd jjdVarF4 = ((bjd) obj2).f0("SELECT status, COUNT(*) AS count FROM (\n        SELECT s.backend_id AS backend_id, CASE\n            WHEN (h_dropped.backend_id IS NOT NULL OR h_calendar.backend_id IS NOT NULL)\n                 AND (COALESCE(ep.total_completed, 0) > 0 OR s.is_in_watchlist = 1) THEN 'on_hold'\n            WHEN COALESCE(ep.total_completed, 0) = 0 THEN CASE WHEN s.is_in_watchlist = 1 THEN 'watchlist' END\n            WHEN COALESCE(ep.total_aired, 0) > 0 AND COALESCE(ep.total_watched_aired, 0) < COALESCE(ep.total_aired, 0) THEN 'watching'\n            WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) < COALESCE(ep.total_episodes, 0) THEN 'watching'\n            WHEN LOWER(COALESCE(s.status, '')) IN ('ended', 'canceled', 'cancelled') THEN 'finished'\n            ELSE 'caught_up'\n        END AS status\n        \n        FROM shows s\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n    \n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 THEN 1 ELSE 0 END) AS total_completed,\n                SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired,\n                COUNT(*) AS total_episodes\n            FROM episodes e\n            WHERE (? = 1 OR e.season_number > 0)\n    \n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE COALESCE(s.anime_type, '') != 'movie'\n    ) WHERE status IS NOT NULL GROUP BY status");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.A(2, str);
                    jjdVarF4.e(3, z ? 1L : 0L);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList3.add(new sr7(jjdVarF4.L(0), (int) jjdVarF4.getLong(1)));
                    }
                    jjdVarF4.close();
                    return arrayList3;
                } catch (Throwable th) {
                    jjdVarF4.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF5 = ((bjd) obj2).f0("\n        SELECT * FROM shows\n        WHERE is_in_watchlist = 1\n        AND first_aired IS NOT NULL\n        AND first_aired > ?\n        AND is_anime = ?\n        ORDER BY first_aired ASC\n        LIMIT 10\n    ");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.e(2, z ? 1L : 0L);
                    int iP = dtk.p(jjdVarF5, "id");
                    int iP2 = dtk.p(jjdVarF5, "backend_id");
                    int iP3 = dtk.p(jjdVarF5, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF5, "imdb_id");
                    int iP5 = dtk.p(jjdVarF5, "tvdb_id");
                    int iP6 = dtk.p(jjdVarF5, "slug");
                    int iP7 = dtk.p(jjdVarF5, "title");
                    int iP8 = dtk.p(jjdVarF5, "english_title");
                    int iP9 = dtk.p(jjdVarF5, "year");
                    int iP10 = dtk.p(jjdVarF5, "first_aired");
                    int iP11 = dtk.p(jjdVarF5, "airs_timezone");
                    int iP12 = dtk.p(jjdVarF5, "airs_day");
                    int iP13 = dtk.p(jjdVarF5, "airs_time");
                    int iP14 = dtk.p(jjdVarF5, "is_in_watchlist");
                    int iP15 = dtk.p(jjdVarF5, "is_anime");
                    int iP16 = dtk.p(jjdVarF5, "user_rating");
                    int iP17 = dtk.p(jjdVarF5, "user_rating_precise");
                    int iP18 = dtk.p(jjdVarF5, "aired_episodes");
                    int iP19 = dtk.p(jjdVarF5, "completed_episodes");
                    int iP20 = dtk.p(jjdVarF5, "specials_completed");
                    int iP21 = dtk.p(jjdVarF5, "last_watched_at");
                    int iP22 = dtk.p(jjdVarF5, "watchlisted_at");
                    int iP23 = dtk.p(jjdVarF5, "rated_at");
                    int iP24 = dtk.p(jjdVarF5, "backend_last_updated_at");
                    int iP25 = dtk.p(jjdVarF5, "updated_at");
                    int iP26 = dtk.p(jjdVarF5, "metadata_refreshed_at");
                    int iP27 = dtk.p(jjdVarF5, "runtime");
                    int iP28 = dtk.p(jjdVarF5, "rating");
                    int iP29 = dtk.p(jjdVarF5, "plays");
                    int iP30 = dtk.p(jjdVarF5, "status");
                    int iP31 = dtk.p(jjdVarF5, "anime_type");
                    int iP32 = dtk.p(jjdVarF5, "external_ids_json");
                    int iP33 = dtk.p(jjdVarF5, "watchlist_remote_confirmed");
                    int iP34 = dtk.p(jjdVarF5, "rating_remote_confirmed");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        long j3 = jjdVarF5.getLong(iP);
                        String strL = jjdVarF5.L(iP2);
                        Integer num = jjdVarF5.isNull(iP3) ? null : new Integer((int) jjdVarF5.getLong(iP3));
                        String strL2 = jjdVarF5.isNull(iP4) ? null : jjdVarF5.L(iP4);
                        Integer num2 = jjdVarF5.isNull(iP5) ? null : new Integer((int) jjdVarF5.getLong(iP5));
                        String strL3 = jjdVarF5.isNull(iP6) ? null : jjdVarF5.L(iP6);
                        String strL4 = jjdVarF5.L(iP7);
                        String strL5 = jjdVarF5.isNull(iP8) ? null : jjdVarF5.L(iP8);
                        Integer num3 = jjdVarF5.isNull(iP9) ? null : new Integer((int) jjdVarF5.getLong(iP9));
                        String strL6 = jjdVarF5.isNull(iP10) ? null : jjdVarF5.L(iP10);
                        String strL7 = jjdVarF5.isNull(iP11) ? null : jjdVarF5.L(iP11);
                        String strL8 = jjdVarF5.isNull(iP12) ? null : jjdVarF5.L(iP12);
                        int i = iP13;
                        String strL9 = jjdVarF5.isNull(i) ? null : jjdVarF5.L(i);
                        int i2 = iP2;
                        int i3 = iP14;
                        int i4 = iP3;
                        boolean z2 = ((int) jjdVarF5.getLong(i3)) != 0;
                        int i5 = iP15;
                        boolean z3 = ((int) jjdVarF5.getLong(i5)) != 0;
                        int i6 = iP16;
                        Integer num4 = jjdVarF5.isNull(i6) ? null : new Integer((int) jjdVarF5.getLong(i6));
                        int i7 = iP17;
                        Double d = jjdVarF5.isNull(i7) ? null : new Double(jjdVarF5.getDouble(i7));
                        int i8 = iP18;
                        Integer num5 = jjdVarF5.isNull(i8) ? null : new Integer((int) jjdVarF5.getLong(i8));
                        int i9 = iP19;
                        Integer num6 = jjdVarF5.isNull(i9) ? null : new Integer((int) jjdVarF5.getLong(i9));
                        int i10 = iP20;
                        int i11 = (int) jjdVarF5.getLong(i10);
                        int i12 = iP21;
                        String strL10 = jjdVarF5.isNull(i12) ? null : jjdVarF5.L(i12);
                        int i13 = iP22;
                        String strL11 = jjdVarF5.isNull(i13) ? null : jjdVarF5.L(i13);
                        iP22 = i13;
                        int i14 = iP23;
                        String strL12 = jjdVarF5.isNull(i14) ? null : jjdVarF5.L(i14);
                        iP23 = i14;
                        int i15 = iP24;
                        String strL13 = jjdVarF5.isNull(i15) ? null : jjdVarF5.L(i15);
                        iP24 = i15;
                        int i16 = iP25;
                        long j4 = jjdVarF5.getLong(i16);
                        iP25 = i16;
                        int i17 = iP26;
                        Long l = jjdVarF5.isNull(i17) ? null : new Long(jjdVarF5.getLong(i17));
                        iP27 = iP27;
                        Integer num7 = jjdVarF5.isNull(iP27) ? null : new Integer((int) jjdVarF5.getLong(iP27));
                        iP28 = iP28;
                        Double d2 = jjdVarF5.isNull(iP28) ? null : new Double(jjdVarF5.getDouble(iP28));
                        int i18 = iP29;
                        int i19 = (int) jjdVarF5.getLong(i18);
                        int i20 = iP30;
                        String strL14 = jjdVarF5.isNull(i20) ? null : jjdVarF5.L(i20);
                        iP29 = i18;
                        int i21 = iP31;
                        String strL15 = jjdVarF5.isNull(i21) ? null : jjdVarF5.L(i21);
                        iP31 = i21;
                        iP32 = iP32;
                        iP30 = i20;
                        int i22 = iP34;
                        arrayList4.add(new cze(j3, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z2, z3, num4, d, num5, num6, i11, strL10, strL11, strL12, strL13, j4, l, num7, d2, i19, strL14, strL15, jjdVarF5.isNull(iP32) ? null : jjdVarF5.L(iP32), ((int) jjdVarF5.getLong(iP33)) != 0, ((int) jjdVarF5.getLong(i22)) != 0));
                        iP13 = i;
                        iP33 = iP33;
                        iP34 = i22;
                        iP15 = i5;
                        iP19 = i9;
                        iP2 = i2;
                        iP3 = i4;
                        iP = iP;
                        iP21 = i12;
                        iP14 = i3;
                        iP16 = i6;
                        iP17 = i7;
                        iP18 = i8;
                        iP20 = i10;
                        iP26 = i17;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF5.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f7(String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = str;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7(boolean z, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = str;
    }
}
