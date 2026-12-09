package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a7(int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM shows WHERE user_rating = ?");
        try {
            jjdVarF0.e(1, this.y);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        int i = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) AS watchedTitles, COALESCE(SUM(covered), 0) AS coveredTitles FROM (\n          SELECT CASE WHEN m.tmdb_id IS NOT NULL AND EXISTS (\n                   SELECT 1 FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie')\n                 THEN 1 ELSE 0 END AS covered\n          FROM movies m\n          WHERE m.watch_state = 'WATCHED' AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n          UNION ALL\n          SELECT CASE WHEN s.tmdb_id IS NOT NULL AND EXISTS (\n                   SELECT 1 FROM genres g WHERE g.tmdb_id = s.tmdb_id AND g.media_type = 'show')\n                 THEN 1 ELSE 0 END\n          FROM shows s\n          WHERE (COALESCE(s.completed_episodes, 0) > 0 OR s.last_watched_at IS NOT NULL)\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        )\n        ");
        long j = i;
        try {
            jjdVarF0.e(1, j);
            jjdVarF0.e(2, j);
            if (!jjdVarF0.Z()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.cinopsys.movieshows.core.database.dao.ExtrasCoverage'.");
            }
            y25 y25Var = new y25((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1));
            jjdVarF0.close();
            return y25Var;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM shows\n            WHERE tmdb_id = ?\n              AND (COALESCE(completed_episodes, 0) + COALESCE(specials_completed, 0) > 0\n                   OR is_in_watchlist = 1)\n        )\n        ");
        try {
            jjdVarF0.e(1, this.y);
            boolean z = false;
            if (jjdVarF0.Z()) {
                z = ((int) jjdVarF0.getLong(0)) != 0;
            }
            return Boolean.valueOf(z);
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        int i = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.show_backend_id AS show_backend_id,\n               COALESCE(mc.title, MAX(wh.show_title)) AS title,\n               mc.poster_url AS poster_url,\n               MAX(wh.show_tmdb_id) AS show_tmdb_id,\n               date(datetime(wh.watched_at, 'localtime')) AS day,\n               COUNT(DISTINCT wh.season_number || ':' || wh.episode_number) AS episodes\n        FROM watch_history wh\n        LEFT JOIN shows sh ON sh.backend_id = wh.show_backend_id\n        LEFT JOIN media_cache mc ON mc.backend_id = wh.show_backend_id AND mc.media_type = 'SHOW'\n        WHERE wh.media_type = 'episode' AND wh.show_backend_id IS NOT NULL\n        AND wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) IS NOT NULL\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        AND date(datetime(wh.watched_at, 'localtime')) NOT IN (\n            SELECT dayKey FROM (\n        SELECT\n            date(datetime(wh.watched_at, 'localtime')) AS dayKey,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'movie'   THEN COALESCE(wh.runtime, (SELECT s.runtime FROM shows s WHERE s.backend_id = wh.media_backend_id AND s.anime_type = 'movie'), 0) ELSE 0 END), 0) AS movieMinutes,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'episode' THEN COALESCE(wh.runtime, sh.runtime, 45) ELSE 0 END), 0) AS episodeMinutes,\n            SUM(CASE WHEN wh.media_type = 'movie'   THEN 1 ELSE 0 END) AS movieCount,\n            SUM(CASE WHEN wh.media_type = 'episode' THEN 1 ELSE 0 END) AS episodeCount\n        FROM watch_history wh\n        LEFT JOIN shows sh ON wh.media_type = 'episode' AND sh.backend_id = wh.show_backend_id\n        WHERE wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) IS NOT NULL\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        GROUP BY dayKey\n        ) WHERE movieMinutes + episodeMinutes > ?\n        )\n        GROUP BY wh.show_backend_id, day\n        HAVING episodes >= 2\n        ORDER BY episodes DESC, day DESC\n        LIMIT ?\n        ");
        long j = i;
        try {
            jjdVarF0.e(1, j);
            jjdVarF0.e(2, j);
            jjdVarF0.e(3, 1440L);
            jjdVarF0.e(4, 5L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                Integer num = null;
                String strL2 = jjdVarF0.isNull(1) ? null : jjdVarF0.L(1);
                String strL3 = jjdVarF0.isNull(2) ? null : jjdVarF0.L(2);
                if (!jjdVarF0.isNull(3)) {
                    num = new Integer((int) jjdVarF0.getLong(3));
                }
                arrayList.add(new mk8(strL, strL2, strL3, num, jjdVarF0.L(4), (int) jjdVarF0.getLong(5)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM seasons WHERE user_rating = ?");
        try {
            jjdVarF0.e(1, this.y);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                ((a7) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 17:
                ((a7) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 18:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 27:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((a7) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                a7 a7Var = new a7(this.y, ja3Var, (byte) 0);
                a7Var.x = obj;
                return a7Var;
            case 1:
                a7 a7Var2 = new a7(this.y, ja3Var, (byte) 1);
                a7Var2.x = obj;
                return a7Var2;
            case 2:
                a7 a7Var3 = new a7(this.y, ja3Var, (byte) 2);
                a7Var3.x = obj;
                return a7Var3;
            case 3:
                a7 a7Var4 = new a7(this.y, ja3Var, (byte) 3);
                a7Var4.x = obj;
                return a7Var4;
            case 4:
                a7 a7Var5 = new a7(this.y, ja3Var, (byte) 4);
                a7Var5.x = obj;
                return a7Var5;
            case 5:
                a7 a7Var6 = new a7(this.y, ja3Var, (byte) 5);
                a7Var6.x = obj;
                return a7Var6;
            case 6:
                a7 a7Var7 = new a7(this.y, ja3Var, (byte) 6);
                a7Var7.x = obj;
                return a7Var7;
            case 7:
                a7 a7Var8 = new a7(this.y, ja3Var, (byte) 7);
                a7Var8.x = obj;
                return a7Var8;
            case 8:
                a7 a7Var9 = new a7(this.y, ja3Var, (byte) 8);
                a7Var9.x = obj;
                return a7Var9;
            case 9:
                a7 a7Var10 = new a7(this.y, ja3Var, (byte) 9);
                a7Var10.x = obj;
                return a7Var10;
            case 10:
                a7 a7Var11 = new a7(this.y, ja3Var, (byte) 10);
                a7Var11.x = obj;
                return a7Var11;
            case 11:
                a7 a7Var12 = new a7(this.y, ja3Var, (byte) 11);
                a7Var12.x = obj;
                return a7Var12;
            case 12:
                a7 a7Var13 = new a7(this.y, ja3Var, (byte) 12);
                a7Var13.x = obj;
                return a7Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                a7 a7Var14 = new a7(this.y, ja3Var, (byte) 13);
                a7Var14.x = obj;
                return a7Var14;
            case 14:
                a7 a7Var15 = new a7(this.y, ja3Var, (byte) 14);
                a7Var15.x = obj;
                return a7Var15;
            case 15:
                a7 a7Var16 = new a7(this.y, ja3Var, (byte) 15);
                a7Var16.x = obj;
                return a7Var16;
            case 16:
                a7 a7Var17 = new a7(this.y, ja3Var, (byte) 16);
                a7Var17.x = obj;
                return a7Var17;
            case 17:
                a7 a7Var18 = new a7(this.y, ja3Var, (byte) 17);
                a7Var18.x = obj;
                return a7Var18;
            case 18:
                a7 a7Var19 = new a7(this.y, ja3Var, (byte) 18);
                a7Var19.x = obj;
                return a7Var19;
            case 19:
                a7 a7Var20 = new a7(this.y, ja3Var, (byte) 19);
                a7Var20.x = obj;
                return a7Var20;
            case 20:
                a7 a7Var21 = new a7(this.y, ja3Var, (byte) 20);
                a7Var21.x = obj;
                return a7Var21;
            case 21:
                a7 a7Var22 = new a7(this.y, ja3Var, (byte) 21);
                a7Var22.x = obj;
                return a7Var22;
            case 22:
                a7 a7Var23 = new a7(this.y, ja3Var, (byte) 22);
                a7Var23.x = obj;
                return a7Var23;
            case 23:
                a7 a7Var24 = new a7(this.y, ja3Var, (byte) 23);
                a7Var24.x = obj;
                return a7Var24;
            case 24:
                a7 a7Var25 = new a7(this.y, ja3Var, (byte) 24);
                a7Var25.x = obj;
                return a7Var25;
            case 25:
                a7 a7Var26 = new a7(this.y, ja3Var, (byte) 25);
                a7Var26.x = obj;
                return a7Var26;
            case 26:
                a7 a7Var27 = new a7(this.y, ja3Var, (byte) 26);
                a7Var27.x = obj;
                return a7Var27;
            case 27:
                a7 a7Var28 = new a7(this.y, ja3Var, (byte) 27);
                a7Var28.x = obj;
                return a7Var28;
            case 28:
                a7 a7Var29 = new a7(this.y, ja3Var, (byte) 28);
                a7Var29.x = obj;
                return a7Var29;
            default:
                a7 a7Var30 = new a7(this.y, ja3Var, (byte) 29);
                a7Var30.x = obj;
                return a7Var30;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        Object jgbVar = null;
        z = false;
        boolean z = false;
        int i = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT a.country AS code, COUNT(DISTINCT a.kind || ':' || a.backend_id) AS titles FROM (SELECT tc.country AS country, 'movie' AS kind, m.backend_id AS backend_id \n        FROM title_countries tc\n        INNER JOIN movies m ON tc.tmdb_id = m.tmdb_id AND tc.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     UNION ALL SELECT tc.country, 'show', s.backend_id \n        FROM title_countries tc\n        INNER JOIN shows s ON tc.tmdb_id = s.tmdb_id AND tc.media_type = 'show'\n        WHERE (EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n            OR (s.anime_type = 'movie' AND (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)))\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) a\n        GROUP BY a.country ORDER BY titles DESC, a.country\n    ");
                long j = i;
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.e(2, j);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new wj0(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT COALESCE(MIN(t.first_at), '') AS day, t.country AS name, NULL AS season, NULL AS episode FROM (\n            SELECT tc.country AS country, (SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01') AS first_at \n        FROM title_countries tc\n        INNER JOIN movies m ON tc.tmdb_id = m.tmdb_id AND tc.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n    \n            UNION ALL\n            SELECT tc.country, NULLIF(MIN(COALESCE((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), '9999-12-31'), CASE WHEN s.anime_type = 'movie' THEN COALESCE((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = s.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), '9999-12-31') ELSE '9999-12-31' END), '9999-12-31') \n        FROM title_countries tc\n        INNER JOIN shows s ON tc.tmdb_id = s.tmdb_id AND tc.media_type = 'show'\n        WHERE (EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n            OR (s.anime_type = 'movie' AND (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)))\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    \n        ) t\n        GROUP BY t.country ORDER BY day, name\n    ");
                long j2 = i;
                try {
                    jjdVarF1.e(1, j2);
                    jjdVarF1.e(2, j2);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new ku3(jjdVarF1.isNull(2) ? null : new Integer((int) jjdVarF1.getLong(2)), jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3)), jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : jjdVarF1.L(1)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT COUNT(DISTINCT a.country) FROM (SELECT tc.country AS country, 'movie' AS kind, m.backend_id AS backend_id \n        FROM title_countries tc\n        INNER JOIN movies m ON tc.tmdb_id = m.tmdb_id AND tc.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     UNION ALL SELECT tc.country, 'show', s.backend_id \n        FROM title_countries tc\n        INNER JOIN shows s ON tc.tmdb_id = s.tmdb_id AND tc.media_type = 'show'\n        WHERE (EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n            OR (s.anime_type = 'movie' AND (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)))\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) a");
                long j3 = i;
                try {
                    jjdVarF2.e(1, j3);
                    jjdVarF2.e(2, j3);
                    return lra.l(jjdVarF2, jjdVarF2.Z() ? (int) jjdVarF2.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF2.close();
                    throw th2;
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT e.day AS day FROM (\n            SELECT e.first_aired AS first_aired, MIN(date(datetime(wh.watched_at, 'localtime'))) AS day\n            FROM episodes e\n            INNER JOIN watch_history wh ON wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id\n                AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number\n            WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) AND e.first_aired IS NOT NULL\n            AND +wh.watched_at < date(substr(e.first_aired, 1, 10), '+7 days')\n            AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01' AND (? = '' OR wh.backend_history_id != ?)\n            GROUP BY e.show_backend_id, e.season_number, e.episode_number\n        ) e\n        WHERE CASE WHEN length(e.first_aired) = 10 THEN e.first_aired ELSE date(datetime(e.first_aired, 'localtime')) END IN (e.day, date(e.day, '-1 day'))\n     ORDER BY e.day");
                try {
                    jjdVarF3.e(1, i);
                    jjdVarF3.A(2, "");
                    jjdVarF3.A(3, "");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList3.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    jjdVarF3.close();
                    throw th3;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT COALESCE(MIN(f.first_at), '') AS day, f.title AS name, NULL AS season, NULL AS episode FROM (\n            SELECT m.y / 10 AS decade, (SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01') AS first_at, m.title AS title FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     AND m.y > 0\n        ) f\n        GROUP BY f.decade ORDER BY day, name\n    ");
                try {
                    jjdVarF4.e(1, i);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList4.add(new ku3(jjdVarF4.isNull(2) ? null : new Integer((int) jjdVarF4.getLong(2)), jjdVarF4.isNull(3) ? null : new Integer((int) jjdVarF4.getLong(3)), jjdVarF4.L(0), jjdVarF4.isNull(1) ? null : jjdVarF4.L(1)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT COALESCE((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), '') AS day, (SELECT t.title FROM shows t WHERE t.backend_id = e.show_backend_id) AS name, e.season_number AS season, e.episode_number AS episode FROM episodes e WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) ORDER BY day, name, season, episode");
                try {
                    jjdVarF5.e(1, i);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList5.add(new ku3(jjdVarF5.isNull(2) ? null : new Integer((int) jjdVarF5.getLong(2)), jjdVarF5.isNull(3) ? null : new Integer((int) jjdVarF5.getLong(3)), jjdVarF5.L(0), jjdVarF5.isNull(1) ? null : jjdVarF5.L(1)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT COALESCE((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), '') AS day, m.title AS name, NULL AS season, NULL AS episode FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     ORDER BY day, name");
                try {
                    jjdVarF6.e(1, i);
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        arrayList6.add(new ku3(jjdVarF6.isNull(2) ? null : new Integer((int) jjdVarF6.getLong(2)), jjdVarF6.isNull(3) ? null : new Integer((int) jjdVarF6.getLong(3)), jjdVarF6.L(0), jjdVarF6.isNull(1) ? null : jjdVarF6.L(1)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT m.genre_id AS entity_id, MAX(m.genre_name) AS name, COALESCE(MIN((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01')), '') AS day\n        FROM (\n        SELECT g.genre_id AS genre_id, g.genre_name AS genre_name, m.backend_id AS backend_id, 0 AS anime\n        FROM genres g\n        INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        UNION ALL\n        SELECT g.genre_id, g.genre_name, m.backend_id, 1\n        FROM genres g\n        INNER JOIN shows m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'show' AND m.anime_type = 'movie'\n        WHERE (m.completed_episodes > 0 OR m.last_watched_at IS NOT NULL)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) m\n        WHERE m.genre_id IN (SELECT m.genre_id FROM (\n        SELECT g.genre_id AS genre_id, g.genre_name AS genre_name, m.backend_id AS backend_id, 0 AS anime\n        FROM genres g\n        INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        UNION ALL\n        SELECT g.genre_id, g.genre_name, m.backend_id, 1\n        FROM genres g\n        INNER JOIN shows m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'show' AND m.anime_type = 'movie'\n        WHERE (m.completed_episodes > 0 OR m.last_watched_at IS NOT NULL)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) m GROUP BY m.genre_id HAVING COUNT(DISTINCT m.anime || ':' || m.backend_id) >= 10)\n        GROUP BY m.genre_id, m.anime, m.backend_id\n        ORDER BY m.genre_id, day\n    ");
                long j4 = i;
                try {
                    jjdVarF7.e(1, j4);
                    jjdVarF7.e(2, j4);
                    jjdVarF7.e(3, j4);
                    jjdVarF7.e(4, j4);
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList7.add(new is4((int) jjdVarF7.getLong(0), jjdVarF7.L(1), jjdVarF7.L(2)));
                    }
                    jjdVarF7.close();
                    return arrayList7;
                } catch (Throwable th4) {
                    jjdVarF7.close();
                    throw th4;
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("SELECT COUNT(*) FROM (SELECT m.genre_id FROM (\n        SELECT g.genre_id AS genre_id, g.genre_name AS genre_name, m.backend_id AS backend_id, 0 AS anime\n        FROM genres g\n        INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        UNION ALL\n        SELECT g.genre_id, g.genre_name, m.backend_id, 1\n        FROM genres g\n        INNER JOIN shows m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'show' AND m.anime_type = 'movie'\n        WHERE (m.completed_episodes > 0 OR m.last_watched_at IS NOT NULL)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) m GROUP BY m.genre_id HAVING COUNT(DISTINCT m.anime || ':' || m.backend_id) >= 10)");
                long j5 = i;
                try {
                    jjdVarF8.e(1, j5);
                    jjdVarF8.e(2, j5);
                    return lra.l(jjdVarF8, jjdVarF8.Z() ? (int) jjdVarF8.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF8.close();
                    throw th5;
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("SELECT COALESCE(MIN((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01')), '') AS day, (SELECT t.title FROM shows t WHERE t.backend_id = e.show_backend_id) AS name, NULL AS season, NULL AS episode FROM episodes e WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) AND e.season_number = 1 AND e.episode_number = 1 GROUP BY e.show_backend_id ORDER BY day, name");
                try {
                    jjdVarF9.e(1, i);
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList8.add(new ku3(jjdVarF9.isNull(2) ? null : new Integer((int) jjdVarF9.getLong(2)), jjdVarF9.isNull(3) ? null : new Integer((int) jjdVarF9.getLong(3)), jjdVarF9.L(0), jjdVarF9.isNull(1) ? null : jjdVarF9.L(1)));
                        break;
                    }
                    return arrayList8;
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("SELECT COUNT(DISTINCT e.show_backend_id) FROM episodes e WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) AND e.season_number = 1 AND e.episode_number = 1");
                try {
                    jjdVarF10.e(1, i);
                    return lra.l(jjdVarF10, jjdVarF10.Z() ? (int) jjdVarF10.getLong(0) : 0);
                } catch (Throwable th6) {
                    jjdVarF10.close();
                    throw th6;
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("\n        SELECT CASE WHEN date(datetime(r.rated_at, 'localtime')) >= '1971-01-01' THEN datetime(r.rated_at, 'localtime') ELSE '' END AS day, r.title AS name,\n               NULL AS season, NULL AS episode\n        FROM (\n        SELECT m.backend_id AS backend_id, CASE WHEN m.anime_type IS NULL THEN 1 ELSE 0 END AS from_movies,\n               m.rated_at AS rated_at, m.title AS title\n        FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     AND m.user_rating IS NOT NULL\n        UNION ALL\n        SELECT s.backend_id, 0, s.rated_at, s.title FROM shows s\n        WHERE s.user_rating IS NOT NULL AND COALESCE(s.anime_type, '') != 'movie'\n        AND EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) r\n        ORDER BY day, name\n    ");
                long j6 = i;
                try {
                    jjdVarF11.e(1, j6);
                    jjdVarF11.e(2, j6);
                    ArrayList arrayList9 = new ArrayList();
                    while (jjdVarF11.Z()) {
                        arrayList9.add(new ku3(jjdVarF11.isNull(2) ? null : new Integer((int) jjdVarF11.getLong(2)), jjdVarF11.isNull(3) ? null : new Integer((int) jjdVarF11.getLong(3)), jjdVarF11.L(0), jjdVarF11.isNull(1) ? null : jjdVarF11.L(1)));
                        break;
                    }
                    return arrayList9;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("\n        SELECT u.day AS day, SUM(u.minutes) AS minutes FROM (\n            SELECT '' AS day, COALESCE(m.runtime, 0) * MAX(MAX(m.plays, 1) - (SELECT COUNT(*) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), 0) AS minutes\n            FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n    \n            UNION ALL\n            SELECT date(datetime(wh.watched_at, 'localtime')), COALESCE(m.runtime, 0)\n            FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     INNER JOIN watch_history wh ON wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id\n            WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'\n            UNION ALL\n            SELECT '', COALESCE(e.runtime, sh.runtime, 45) * MAX(MAX(e.plays, 1) - (SELECT COUNT(*) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'), 0)\n            FROM episodes e LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n            WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number)))\n            UNION ALL\n            SELECT date(datetime(wh.watched_at, 'localtime')), COALESCE(e.runtime, sh.runtime, 45)\n            FROM episodes e LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n            INNER JOIN watch_history wh ON wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id\n                AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number\n            WHERE e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'\n        ) u\n        GROUP BY u.day HAVING SUM(u.minutes) > 0 ORDER BY u.day\n    ");
                long j7 = i;
                try {
                    jjdVarF12.e(1, j7);
                    jjdVarF12.e(2, j7);
                    jjdVarF12.e(3, j7);
                    jjdVarF12.e(4, j7);
                    ArrayList arrayList10 = new ArrayList();
                    while (jjdVarF12.Z()) {
                        arrayList10.add(new mu3(jjdVarF12.L(0), jjdVarF12.getLong(1)));
                    }
                    jjdVarF12.close();
                    return arrayList10;
                } catch (Throwable th7) {
                    jjdVarF12.close();
                    throw th7;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT m.y FROM (\n            SELECT m.backend_id, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   year AS y, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED' AND m.y > 0\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n    ");
                try {
                    jjdVarF13.e(1, i);
                    ArrayList arrayList11 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList11.add(new Integer((int) jjdVarF13.getLong(0)));
                    }
                    jjdVarF13.close();
                    return arrayList11;
                } catch (Throwable th8) {
                    jjdVarF13.close();
                    throw th8;
                }
            case 14:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("SELECT COUNT(*) FROM episodes WHERE user_rating = ?");
                try {
                    jjdVarF14.e(1, i);
                    return lra.l(jjdVarF14, jjdVarF14.Z() ? (int) jjdVarF14.getLong(0) : 0);
                } catch (Throwable th9) {
                    jjdVarF14.close();
                    throw th9;
                }
            case 15:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("SELECT * FROM genres WHERE tmdb_id = ? AND media_type = ?");
                try {
                    jjdVarF15.e(1, i);
                    jjdVarF15.A(2, "show");
                    int iP = dtk.p(jjdVarF15, "id");
                    int iP2 = dtk.p(jjdVarF15, "tmdb_id");
                    int iP3 = dtk.p(jjdVarF15, "media_type");
                    int iP4 = dtk.p(jjdVarF15, "genre_id");
                    int iP5 = dtk.p(jjdVarF15, "genre_name");
                    int iP6 = dtk.p(jjdVarF15, "updated_at");
                    ArrayList arrayList12 = new ArrayList();
                    while (jjdVarF15.Z()) {
                        arrayList12.add(new fw5(jjdVarF15.getLong(iP), (int) jjdVarF15.getLong(iP2), jjdVarF15.L(iP3), (int) jjdVarF15.getLong(iP4), jjdVarF15.L(iP5), jjdVarF15.getLong(iP6)));
                    }
                    jjdVarF15.close();
                    return arrayList12;
                } catch (Throwable th10) {
                    jjdVarF15.close();
                    throw th10;
                }
            case 16:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(yh6.e, new Integer(i));
                return woiVar;
            case 17:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(s77.g, new Integer(i));
                return woiVar;
            case 18:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0("SELECT COUNT(*) FROM movies WHERE user_rating = ?");
                try {
                    jjdVarF16.e(1, i);
                    return lra.l(jjdVarF16, jjdVarF16.Z() ? (int) jjdVarF16.getLong(0) : 0);
                } catch (Throwable th11) {
                    jjdVarF16.close();
                    throw th11;
                }
            case 19:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0("\n        SELECT r.user_rating AS rating, COUNT(*) AS count FROM (\n          SELECT m.user_rating FROM (\n              SELECT backend_id, watch_state, user_rating, NULL AS anime_type FROM movies\n              UNION ALL\n              SELECT backend_id,\n                     CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                     user_rating, anime_type\n              FROM shows WHERE anime_type = 'movie'\n          ) m\n          WHERE m.user_rating IS NOT NULL AND m.watch_state = 'WATCHED'\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items\n                 WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END)\n                 AND section IN ('CALENDAR', 'DROPPED')))\n          UNION ALL\n          SELECT s.user_rating FROM shows s\n          WHERE s.user_rating IS NOT NULL AND COALESCE(s.anime_type, '') != 'movie'\n            AND s.backend_id IN (SELECT DISTINCT e.show_backend_id FROM episodes e WHERE e.is_watched = 1)\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ) r\n        GROUP BY r.user_rating\n        ");
                long j8 = i;
                try {
                    jjdVarF17.e(1, j8);
                    jjdVarF17.e(2, j8);
                    ArrayList arrayList13 = new ArrayList();
                    while (jjdVarF17.Z()) {
                        arrayList13.add(new rtc((int) jjdVarF17.getLong(0), (int) jjdVarF17.getLong(1)));
                    }
                    jjdVarF17.close();
                    return arrayList13;
                } catch (Throwable th12) {
                    jjdVarF17.close();
                    throw th12;
                }
            case 20:
                bjd bjdVar19 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF18 = bjdVar19.f0("\n        SELECT m.runtime AS runtime, m.plays AS plays FROM (\n            SELECT backend_id, watch_state, runtime, plays, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   runtime, plays, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    jjdVarF18.e(1, i);
                    ArrayList arrayList14 = new ArrayList();
                    while (jjdVarF18.Z()) {
                        arrayList14.add(new iu9((int) jjdVarF18.getLong(1), jjdVarF18.isNull(0) ? null : new Integer((int) jjdVarF18.getLong(0))));
                        break;
                    }
                    return arrayList14;
                } finally {
                    jjdVarF18.close();
                }
            case 21:
                bjd bjdVar20 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF19 = bjdVar20.f0("SELECT EXISTS(SELECT 1 FROM movies WHERE tmdb_id = ? AND watch_state = 'WATCHLIST')");
                try {
                    jjdVarF19.e(1, i);
                    if (jjdVarF19.Z() && ((int) jjdVarF19.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF19.close();
                }
            case 22:
                bjd bjdVar21 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF20 = bjdVar21.f0("\n        SELECT m.runtime AS runtime, m.plays AS plays FROM (\n            SELECT backend_id, watch_state, runtime, plays, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   runtime, plays, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    jjdVarF20.e(1, i);
                    ArrayList arrayList15 = new ArrayList();
                    while (jjdVarF20.Z()) {
                        arrayList15.add(new iu9((int) jjdVarF20.getLong(1), jjdVarF20.isNull(0) ? null : new Integer((int) jjdVarF20.getLong(0))));
                        break;
                    }
                    return arrayList15;
                } finally {
                    jjdVarF20.close();
                }
            case 23:
                bjd bjdVar22 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF21 = bjdVar22.f0("SELECT * FROM people WHERE tmdb_id = ? LIMIT 1");
                try {
                    jjdVarF21.e(1, i);
                    int iP7 = dtk.p(jjdVarF21, "id");
                    int iP8 = dtk.p(jjdVarF21, "backend_id");
                    int iP9 = dtk.p(jjdVarF21, "tmdb_id");
                    int iP10 = dtk.p(jjdVarF21, "imdb_id");
                    int iP11 = dtk.p(jjdVarF21, "slug");
                    int iP12 = dtk.p(jjdVarF21, "name");
                    int iP13 = dtk.p(jjdVarF21, "headshot_url");
                    int iP14 = dtk.p(jjdVarF21, "known_for");
                    int iP15 = dtk.p(jjdVarF21, "birthday");
                    if (jjdVarF21.Z()) {
                        jgbVar = new jgb(jjdVarF21.getLong(iP7), jjdVarF21.isNull(iP8) ? null : jjdVarF21.L(iP8), jjdVarF21.isNull(iP9) ? null : new Integer((int) jjdVarF21.getLong(iP9)), jjdVarF21.isNull(iP10) ? null : jjdVarF21.L(iP10), jjdVarF21.isNull(iP11) ? null : jjdVarF21.L(iP11), jjdVarF21.L(iP12), jjdVarF21.isNull(iP13) ? null : jjdVarF21.L(iP13), jjdVarF21.isNull(iP14) ? null : jjdVarF21.L(iP14), (String) (jjdVarF21.isNull(iP15) ? null : jjdVarF21.L(iP15)));
                    }
                    return jgbVar;
                } finally {
                    jjdVarF21.close();
                }
            case 24:
                return z(obj);
            case 25:
                return A(obj);
            case 26:
                return B(obj);
            case 27:
                return C(obj);
            case 28:
                return E(obj);
            default:
                bjd bjdVar23 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF22 = bjdVar23.f0("\n        SELECT\n            date(datetime(wh.watched_at, 'localtime')) AS dayKey,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'movie'   THEN COALESCE(wh.runtime, (SELECT s.runtime FROM shows s WHERE s.backend_id = wh.media_backend_id AND s.anime_type = 'movie'), 0) ELSE 0 END), 0) AS movieMinutes,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'episode' THEN COALESCE(wh.runtime, sh.runtime, 45) ELSE 0 END), 0) AS episodeMinutes,\n            SUM(CASE WHEN wh.media_type = 'movie'   THEN 1 ELSE 0 END) AS movieCount,\n            SUM(CASE WHEN wh.media_type = 'episode' THEN 1 ELSE 0 END) AS episodeCount\n        FROM watch_history wh\n        LEFT JOIN shows sh ON wh.media_type = 'episode' AND sh.backend_id = wh.show_backend_id\n        WHERE wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) IS NOT NULL\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        GROUP BY dayKey\n        ");
                try {
                    jjdVarF22.e(1, i);
                    ArrayList arrayList16 = new ArrayList();
                    while (jjdVarF22.Z()) {
                        arrayList16.add(new gn3(jjdVarF22.L(0), (int) jjdVarF22.getLong(1), (int) jjdVarF22.getLong(2), (int) jjdVarF22.getLong(3), (int) jjdVarF22.getLong(4)));
                    }
                    jjdVarF22.close();
                    return arrayList16;
                } catch (Throwable th13) {
                    jjdVarF22.close();
                    throw th13;
                }
        }
    }
}
