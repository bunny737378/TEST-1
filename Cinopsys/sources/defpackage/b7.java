package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b7 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(int i, ja3 ja3Var, String str, String str2) {
        super(2, ja3Var);
        this.w = (byte) 17;
        this.y = str;
        this.A = i;
        this.z = str2;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT MAX(watched_at) FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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
            String strL = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                strL = jjdVarF0.L(0);
            }
            jjdVarF0.close();
            return strL;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM episodes\n        WHERE show_backend_id = ?\n        AND season_number = ?\n        AND first_aired IS NOT NULL\n        AND first_aired <= ?\n    ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.e(2, this.A);
            jjdVarF0.A(3, this.z);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) AS totalWatched,\n               SUM(CASE WHEN first_aired IS NOT NULL AND first_aired <= ? THEN 1 ELSE 0 END) AS airedWatched\n        FROM episodes\n        WHERE show_backend_id = ?\n          AND season_number = ?\n          AND is_watched = 1\n    ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            if (!jjdVarF0.Z()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.cinopsys.movieshows.core.database.dao.EpisodeDao.WatchedCounts'.");
            }
            ut4 ut4Var = new ut4((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1));
            jjdVarF0.close();
            return ut4Var;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object E(Object obj) throws Exception {
        int i = this.A;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, avg_rating, rating_count FROM (\n            SELECT genre_name, genre_id, AVG(user_rating) as avg_rating, COUNT(*) as rating_count\n            FROM (\n                SELECT g.genre_name AS genre_name, g.genre_id AS genre_id, m.user_rating AS user_rating\n                FROM genres g\n                INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n                WHERE m.user_rating IS NOT NULL\n                AND m.watch_state = 'WATCHED'\n                AND (? IS NULL OR m.watched_at >= ?)\n                AND (? IS NULL OR m.watched_at < ?)\n                AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n                UNION ALL\n                SELECT g.genre_name, g.genre_id, s.user_rating\n                FROM genres g\n                INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show' AND s.anime_type = 'movie'\n                WHERE s.user_rating IS NOT NULL\n                AND (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)\n                AND (? IS NULL OR s.last_watched_at >= ?)\n                AND (? IS NULL OR s.last_watched_at < ?)\n                AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            )\n            GROUP BY genre_id\n            HAVING COUNT(*) >= ?\n        )\n        ORDER BY avg_rating DESC\n        LIMIT ?\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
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
            jjdVarF0.e(11, 3L);
            jjdVarF0.e(12, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new yqc(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), jjdVarF0.getDouble(2), (int) jjdVarF0.getLong(3)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object F(Object obj) throws Exception {
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, avg_rating, rating_count FROM (\n            SELECT genre_name, genre_id, AVG(user_rating) as avg_rating, COUNT(*) as rating_count\n            FROM (\n                SELECT g.genre_name AS genre_name, g.genre_id AS genre_id, m.user_rating AS user_rating\n                FROM genres g\n                INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n                INNER JOIN (\n                    SELECT DISTINCT media_backend_id FROM watch_history\n                    WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n                ) wh ON m.backend_id = wh.media_backend_id\n                WHERE m.user_rating IS NOT NULL\n                AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n                UNION ALL\n                SELECT g.genre_name, g.genre_id, s.user_rating\n                FROM genres g\n                INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show' AND s.anime_type = 'movie'\n                INNER JOIN (\n                    SELECT DISTINCT media_backend_id FROM watch_history\n                    WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n                ) wh ON s.backend_id = wh.media_backend_id\n                WHERE s.user_rating IS NOT NULL\n                AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            )\n            GROUP BY genre_id\n            HAVING COUNT(*) >= ?\n        )\n        ORDER BY avg_rating DESC\n        LIMIT ?\n        ");
        try {
            jjdVarF0.A(1, str2);
            jjdVarF0.A(2, str);
            long j = i;
            jjdVarF0.e(3, j);
            jjdVarF0.A(4, str2);
            jjdVarF0.A(5, str);
            jjdVarF0.e(6, j);
            jjdVarF0.e(7, 3L);
            jjdVarF0.e(8, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new yqc(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), jjdVarF0.getDouble(2), (int) jjdVarF0.getLong(3)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, avg_rating, rating_count FROM (\n            SELECT g.genre_name, g.genre_id, AVG(s.user_rating) as avg_rating, COUNT(*) as rating_count\n            FROM genres g\n            INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show'\n            WHERE s.user_rating IS NOT NULL\n            AND s.backend_id IN (\n                SELECT DISTINCT e.show_backend_id FROM episodes e\n                WHERE e.is_watched = 1\n                AND (? IS NULL OR e.watched_at >= ?)\n                AND (? IS NULL OR e.watched_at < ?)\n            )\n            AND COALESCE(s.anime_type, '') != 'movie'\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY g.genre_id\n            HAVING COUNT(*) >= ?\n        )\n        ORDER BY avg_rating DESC\n        LIMIT ?\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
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
            jjdVarF0.e(6, 3L);
            jjdVarF0.e(7, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new yqc(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), jjdVarF0.getDouble(2), (int) jjdVarF0.getLong(3)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object H(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, avg_rating, rating_count FROM (\n            SELECT g.genre_name, g.genre_id, AVG(s.user_rating) as avg_rating, COUNT(*) as rating_count\n            FROM genres g\n            INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show'\n            INNER JOIN (\n                SELECT DISTINCT show_backend_id FROM watch_history\n                WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.show_backend_id\n            WHERE s.user_rating IS NOT NULL\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY g.genre_id\n            HAVING COUNT(*) >= ?\n        )\n        ORDER BY avg_rating DESC\n        LIMIT ?\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            jjdVarF0.e(4, 3L);
            jjdVarF0.e(5, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new yqc(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), jjdVarF0.getDouble(2), (int) jjdVarF0.getLong(3)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object I(Object obj) throws Exception {
        int i = this.A;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, COUNT(DISTINCT tmdb_id) as appearance_count\n        FROM (\n            SELECT g.genre_name AS genre_name, g.genre_id AS genre_id, g.tmdb_id AS tmdb_id\n            FROM genres g\n            INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n            WHERE m.watch_state = 'WATCHED'\n            AND (? IS NULL OR m.watched_at >= ?)\n            AND (? IS NULL OR m.watched_at < ?)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            UNION ALL\n            SELECT g.genre_name, g.genre_id, g.tmdb_id\n            FROM genres g\n            INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show' AND s.anime_type = 'movie'\n            WHERE (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)\n            AND (? IS NULL OR s.last_watched_at >= ?)\n            AND (? IS NULL OR s.last_watched_at < ?)\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        )\n        GROUP BY genre_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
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
            jjdVarF0.e(11, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gw5((int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.L(0)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object J(Object obj) throws Exception {
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT genre_name, genre_id, COUNT(DISTINCT tmdb_id) as appearance_count\n        FROM (\n            SELECT g.genre_name AS genre_name, g.genre_id AS genre_id, g.tmdb_id AS tmdb_id\n            FROM genres g\n            INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON m.backend_id = wh.media_backend_id\n            WHERE (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            UNION ALL\n            SELECT g.genre_name, g.genre_id, g.tmdb_id\n            FROM genres g\n            INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show' AND s.anime_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.media_backend_id\n            WHERE (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        )\n        GROUP BY genre_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
        try {
            jjdVarF0.A(1, str2);
            jjdVarF0.A(2, str);
            long j = i;
            jjdVarF0.e(3, j);
            jjdVarF0.A(4, str2);
            jjdVarF0.A(5, str);
            jjdVarF0.e(6, j);
            jjdVarF0.e(7, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gw5((int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.L(0)));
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
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT g.genre_name, g.genre_id, COUNT(DISTINCT g.tmdb_id) as appearance_count\n        FROM genres g\n        INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show'\n        WHERE s.backend_id IN (\n            SELECT DISTINCT e.show_backend_id FROM episodes e\n            WHERE e.is_watched = 1\n            AND (? IS NULL OR e.watched_at >= ?)\n            AND (? IS NULL OR e.watched_at < ?)\n        )\n        AND COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY g.genre_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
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
            jjdVarF0.e(6, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gw5((int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.L(0)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object L(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT g.genre_name, g.genre_id, COUNT(DISTINCT g.tmdb_id) as appearance_count\n        FROM genres g\n        INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show'\n        INNER JOIN (\n            SELECT DISTINCT show_backend_id FROM watch_history\n            WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n        ) wh ON s.backend_id = wh.show_backend_id\n        WHERE (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY g.genre_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            jjdVarF0.e(4, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gw5((int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.L(0)));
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
        jjd jjdVarF0 = bjdVar.f0("UPDATE local_lists SET item_count = ?, updated_at = ? WHERE local_id = ?");
        try {
            jjdVarF0.e(1, this.A);
            jjdVarF0.A(2, this.y);
            jjdVarF0.A(3, this.z);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE media_cache SET tmdb_id = ? WHERE backend_id = ? AND media_type = ?");
        try {
            jjdVarF0.e(1, this.A);
            jjdVarF0.A(2, this.y);
            jjdVarF0.A(3, this.z);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT show_backend_id, season_number, episode_number, title, watched_at\n        FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY watched_at DESC LIMIT 1\n        ");
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
                jjdVarF0.A(2, str);
            }
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(3, str2);
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            Object vt4Var = null;
            if (jjdVarF0.Z()) {
                vt4Var = new vt4((int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.L(0), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4));
            }
            jjdVarF0.close();
            return vt4Var;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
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
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 3:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 4:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 5:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 6:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 7:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 8:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 9:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 10:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 11:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 12:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 14:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 15:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 16:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 17:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 18:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 19:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 20:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 21:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 22:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 23:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 24:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 25:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 26:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
            case 27:
                ((b7) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 28:
                ((b7) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((b7) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                b7 b7Var = new b7(this.A, this.y, this.z, ja3Var, (byte) 0);
                b7Var.x = obj;
                return b7Var;
            case 1:
                b7 b7Var2 = new b7(this.y, this.z, this.A, ja3Var, (byte) 1);
                b7Var2.x = obj;
                return b7Var2;
            case 2:
                b7 b7Var3 = new b7(this.y, this.z, this.A, ja3Var, (byte) 2);
                b7Var3.x = obj;
                return b7Var3;
            case 3:
                b7 b7Var4 = new b7(this.y, this.z, this.A, ja3Var, (byte) 3);
                b7Var4.x = obj;
                return b7Var4;
            case 4:
                b7 b7Var5 = new b7(this.y, this.z, this.A, ja3Var, (byte) 4);
                b7Var5.x = obj;
                return b7Var5;
            case 5:
                b7 b7Var6 = new b7(this.y, this.z, this.A, ja3Var, (byte) 5);
                b7Var6.x = obj;
                return b7Var6;
            case 6:
                b7 b7Var7 = new b7(this.y, this.z, this.A, ja3Var, (byte) 6);
                b7Var7.x = obj;
                return b7Var7;
            case 7:
                b7 b7Var8 = new b7(this.y, this.z, this.A, ja3Var, (byte) 7);
                b7Var8.x = obj;
                return b7Var8;
            case 8:
                b7 b7Var9 = new b7(this.y, this.z, this.A, ja3Var, (byte) 8);
                b7Var9.x = obj;
                return b7Var9;
            case 9:
                b7 b7Var10 = new b7(this.y, this.z, this.A, ja3Var, (byte) 9);
                b7Var10.x = obj;
                return b7Var10;
            case 10:
                b7 b7Var11 = new b7(this.y, this.z, this.A, ja3Var, (byte) 10);
                b7Var11.x = obj;
                return b7Var11;
            case 11:
                b7 b7Var12 = new b7(this.y, this.z, this.A, ja3Var, (byte) 11);
                b7Var12.x = obj;
                return b7Var12;
            case 12:
                b7 b7Var13 = new b7(this.y, this.z, this.A, ja3Var, (byte) 12);
                b7Var13.x = obj;
                return b7Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                b7 b7Var14 = new b7(this.y, this.z, this.A, ja3Var, (byte) 13);
                b7Var14.x = obj;
                return b7Var14;
            case 14:
                b7 b7Var15 = new b7(this.y, this.z, this.A, ja3Var, (byte) 14);
                b7Var15.x = obj;
                return b7Var15;
            case 15:
                b7 b7Var16 = new b7(this.y, this.z, this.A, ja3Var, (byte) 15);
                b7Var16.x = obj;
                return b7Var16;
            case 16:
                b7 b7Var17 = new b7(this.y, this.z, this.A, ja3Var, (byte) 16);
                b7Var17.x = obj;
                return b7Var17;
            case 17:
                b7 b7Var18 = new b7(this.A, ja3Var, this.y, this.z);
                b7Var18.x = obj;
                return b7Var18;
            case 18:
                b7 b7Var19 = new b7(this.y, this.z, this.A, ja3Var, (byte) 18);
                b7Var19.x = obj;
                return b7Var19;
            case 19:
                b7 b7Var20 = new b7(this.y, this.z, this.A, ja3Var, (byte) 19);
                b7Var20.x = obj;
                return b7Var20;
            case 20:
                b7 b7Var21 = new b7(this.y, this.z, this.A, ja3Var, (byte) 20);
                b7Var21.x = obj;
                return b7Var21;
            case 21:
                b7 b7Var22 = new b7(this.y, this.z, this.A, ja3Var, (byte) 21);
                b7Var22.x = obj;
                return b7Var22;
            case 22:
                b7 b7Var23 = new b7(this.y, this.z, this.A, ja3Var, (byte) 22);
                b7Var23.x = obj;
                return b7Var23;
            case 23:
                b7 b7Var24 = new b7(this.y, this.z, this.A, ja3Var, (byte) 23);
                b7Var24.x = obj;
                return b7Var24;
            case 24:
                b7 b7Var25 = new b7(this.y, this.z, this.A, ja3Var, (byte) 24);
                b7Var25.x = obj;
                return b7Var25;
            case 25:
                b7 b7Var26 = new b7(this.y, this.z, this.A, ja3Var, (byte) 25);
                b7Var26.x = obj;
                return b7Var26;
            case 26:
                b7 b7Var27 = new b7(this.y, this.z, this.A, ja3Var, (byte) 26);
                b7Var27.x = obj;
                return b7Var27;
            case 27:
                b7 b7Var28 = new b7(this.A, this.y, this.z, ja3Var, (byte) 27);
                b7Var28.x = obj;
                return b7Var28;
            case 28:
                b7 b7Var29 = new b7(this.A, this.y, this.z, ja3Var, (byte) 28);
                b7Var29.x = obj;
                return b7Var29;
            default:
                b7 b7Var30 = new b7(this.y, this.z, this.A, ja3Var, (byte) 29);
                b7Var30.x = obj;
                return b7Var30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        String strL;
        vt4 vt4Var;
        Double d;
        byte b = this.w;
        int i = this.A;
        String str = this.y;
        String str2 = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM (\n            SELECT a.country FROM (SELECT tc.country AS country, 'movie' AS kind, m.backend_id AS backend_id \n        FROM title_countries tc\n        INNER JOIN movies m ON tc.tmdb_id = m.tmdb_id AND tc.media_type = 'movie'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     UNION ALL SELECT tc.country, 'show', s.backend_id \n        FROM title_countries tc\n        INNER JOIN shows s ON tc.tmdb_id = s.tmdb_id AND tc.media_type = 'show'\n        WHERE (EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n            OR (s.anime_type = 'movie' AND (s.completed_episodes > 0 OR s.last_watched_at IS NOT NULL)))\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) a GROUP BY a.country\n            HAVING COUNT(DISTINCT a.kind || ':' || a.backend_id) = 1 AND MAX(a.kind || ':' || a.backend_id) = ? || ':' || ?\n        )\n    ");
                long j = i;
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.e(2, j);
                    jjdVarF0.A(3, str);
                    jjdVarF0.A(4, str2);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender IN (0, 2, 3)\n            AND m.watch_state = 'WATCHED'\n            AND (? IS NULL OR m.watched_at >= ?)\n            AND (? IS NULL OR m.watched_at < ?)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender IN (0, 2, 3)\n            AND s.backend_id IN (\n                SELECT DISTINCT e.show_backend_id FROM episodes e\n                WHERE e.is_watched = 1\n                AND (? IS NULL OR e.watched_at >= ?)\n                AND (? IS NULL OR e.watched_at < ?)\n            )\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    if (str == null) {
                        jjdVarF1.j(1);
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(1, str);
                        jjdVarF1.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str2);
                    }
                    long j2 = i;
                    jjdVarF1.e(5, j2);
                    if (str == null) {
                        jjdVarF1.j(6);
                    } else {
                        jjdVarF1.A(6, str);
                    }
                    if (str == null) {
                        jjdVarF1.j(7);
                    } else {
                        jjdVarF1.A(7, str);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(8);
                    } else {
                        jjdVarF1.A(8, str2);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(9);
                    } else {
                        jjdVarF1.A(9, str2);
                    }
                    jjdVarF1.e(10, j2);
                    jjdVarF1.e(11, 10L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new lgb((int) jjdVarF1.getLong(0), (int) jjdVarF1.getLong(3), jjdVarF1.L(1), jjdVarF1.isNull(2) ? null : jjdVarF1.L(2)));
                        break;
                    }
                    jjdVarF1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN watch_history wh\n              ON wh.media_backend_id = m.backend_id\n              AND wh.media_type = 'movie'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender IN (0, 2, 3)\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN watch_history wh\n              ON wh.show_backend_id = s.backend_id\n              AND wh.media_type = 'episode'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender IN (0, 2, 3)\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.A(2, str2);
                    long j3 = i;
                    jjdVarF2.e(3, j3);
                    jjdVarF2.A(4, str);
                    jjdVarF2.A(5, str2);
                    jjdVarF2.e(6, j3);
                    jjdVarF2.e(7, 10L);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList2.add(new lgb((int) jjdVarF2.getLong(0), (int) jjdVarF2.getLong(3), jjdVarF2.L(1), jjdVarF2.isNull(2) ? null : jjdVarF2.L(2)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON m.backend_id = wh.media_backend_id\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender IN (0, 2, 3)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN (\n                SELECT DISTINCT show_backend_id FROM watch_history\n                WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.show_backend_id\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender IN (0, 2, 3)\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF3.A(1, str);
                    jjdVarF3.A(2, str2);
                    long j4 = i;
                    jjdVarF3.e(3, j4);
                    jjdVarF3.A(4, str);
                    jjdVarF3.A(5, str2);
                    jjdVarF3.e(6, j4);
                    jjdVarF3.e(7, 10L);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList3.add(new lgb((int) jjdVarF3.getLong(0), (int) jjdVarF3.getLong(3), jjdVarF3.L(1), jjdVarF3.isNull(2) ? null : jjdVarF3.L(2)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender = 1\n            AND m.watch_state = 'WATCHED'\n            AND (? IS NULL OR m.watched_at >= ?)\n            AND (? IS NULL OR m.watched_at < ?)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender = 1\n            AND s.backend_id IN (\n                SELECT DISTINCT e.show_backend_id FROM episodes e\n                WHERE e.is_watched = 1\n                AND (? IS NULL OR e.watched_at >= ?)\n                AND (? IS NULL OR e.watched_at < ?)\n            )\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    if (str == null) {
                        jjdVarF4.j(1);
                        jjdVarF4.j(2);
                    } else {
                        jjdVarF4.A(1, str);
                        jjdVarF4.A(2, str);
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
                    long j5 = i;
                    jjdVarF4.e(5, j5);
                    if (str == null) {
                        jjdVarF4.j(6);
                    } else {
                        jjdVarF4.A(6, str);
                    }
                    if (str == null) {
                        jjdVarF4.j(7);
                    } else {
                        jjdVarF4.A(7, str);
                    }
                    if (str2 == null) {
                        jjdVarF4.j(8);
                    } else {
                        jjdVarF4.A(8, str2);
                    }
                    if (str2 == null) {
                        jjdVarF4.j(9);
                    } else {
                        jjdVarF4.A(9, str2);
                    }
                    jjdVarF4.e(10, j5);
                    jjdVarF4.e(11, 10L);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList4.add(new lgb((int) jjdVarF4.getLong(0), (int) jjdVarF4.getLong(3), jjdVarF4.L(1), jjdVarF4.isNull(2) ? null : jjdVarF4.L(2)));
                        break;
                    }
                    jjdVarF4.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    jjdVarF4.close();
                    throw th3;
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN watch_history wh\n              ON wh.media_backend_id = m.backend_id\n              AND wh.media_type = 'movie'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender = 1\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN watch_history wh\n              ON wh.show_backend_id = s.backend_id\n              AND wh.media_type = 'episode'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender = 1\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.A(2, str2);
                    long j6 = i;
                    jjdVarF5.e(3, j6);
                    jjdVarF5.A(4, str);
                    jjdVarF5.A(5, str2);
                    jjdVarF5.e(6, j6);
                    jjdVarF5.e(7, 10L);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList5.add(new lgb((int) jjdVarF5.getLong(0), (int) jjdVarF5.getLong(3), jjdVarF5.L(1), jjdVarF5.isNull(2) ? null : jjdVarF5.L(2)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON m.backend_id = wh.media_backend_id\n            WHERE c2.credit_type = 'cast' AND c2.person_id != 0\n            AND c2.gender = 1\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN (\n                SELECT DISTINCT show_backend_id FROM watch_history\n                WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.show_backend_id\n            WHERE c3.credit_type = 'cast' AND c3.person_id != 0\n            AND c3.gender = 1\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF6.A(1, str);
                    jjdVarF6.A(2, str2);
                    long j7 = i;
                    jjdVarF6.e(3, j7);
                    jjdVarF6.A(4, str);
                    jjdVarF6.A(5, str2);
                    jjdVarF6.e(6, j7);
                    jjdVarF6.e(7, 10L);
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        arrayList6.add(new lgb((int) jjdVarF6.getLong(0), (int) jjdVarF6.getLong(3), jjdVarF6.L(1), jjdVarF6.isNull(2) ? null : jjdVarF6.L(2)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            WHERE c2.credit_type = 'crew' AND c2.job = 'Director' AND c2.person_id != 0\n            AND m.watch_state = 'WATCHED'\n            AND (? IS NULL OR m.watched_at >= ?)\n            AND (? IS NULL OR m.watched_at < ?)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            WHERE c3.credit_type = 'crew' AND c3.job = 'Director' AND c3.person_id != 0\n            AND s.backend_id IN (\n                SELECT DISTINCT e.show_backend_id FROM episodes e\n                WHERE e.is_watched = 1\n                AND (? IS NULL OR e.watched_at >= ?)\n                AND (? IS NULL OR e.watched_at < ?)\n            )\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    if (str == null) {
                        jjdVarF7.j(1);
                        jjdVarF7.j(2);
                    } else {
                        jjdVarF7.A(1, str);
                        jjdVarF7.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF7.j(3);
                    } else {
                        jjdVarF7.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF7.j(4);
                    } else {
                        jjdVarF7.A(4, str2);
                    }
                    long j8 = i;
                    jjdVarF7.e(5, j8);
                    if (str == null) {
                        jjdVarF7.j(6);
                    } else {
                        jjdVarF7.A(6, str);
                    }
                    if (str == null) {
                        jjdVarF7.j(7);
                    } else {
                        jjdVarF7.A(7, str);
                    }
                    if (str2 == null) {
                        jjdVarF7.j(8);
                    } else {
                        jjdVarF7.A(8, str2);
                    }
                    if (str2 == null) {
                        jjdVarF7.j(9);
                    } else {
                        jjdVarF7.A(9, str2);
                    }
                    jjdVarF7.e(10, j8);
                    jjdVarF7.e(11, 10L);
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList7.add(new lgb((int) jjdVarF7.getLong(0), (int) jjdVarF7.getLong(3), jjdVarF7.L(1), jjdVarF7.isNull(2) ? null : jjdVarF7.L(2)));
                        break;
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
                jjd jjdVarF8 = bjdVar9.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN watch_history wh\n              ON wh.media_backend_id = m.backend_id\n              AND wh.media_type = 'movie'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c2.credit_type = 'crew' AND c2.job = 'Director' AND c2.person_id != 0\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path,\n                   SUM(wh.runtime) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN watch_history wh\n              ON wh.show_backend_id = s.backend_id\n              AND wh.media_type = 'episode'\n              AND wh.watched_at >= ? AND wh.watched_at < ?\n            WHERE c3.credit_type = 'crew' AND c3.job = 'Director' AND c3.person_id != 0\n            AND wh.runtime IS NOT NULL\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF8.A(1, str);
                    jjdVarF8.A(2, str2);
                    long j9 = i;
                    jjdVarF8.e(3, j9);
                    jjdVarF8.A(4, str);
                    jjdVarF8.A(5, str2);
                    jjdVarF8.e(6, j9);
                    jjdVarF8.e(7, 10L);
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        arrayList8.add(new lgb((int) jjdVarF8.getLong(0), (int) jjdVarF8.getLong(3), jjdVarF8.L(1), jjdVarF8.isNull(2) ? null : jjdVarF8.L(2)));
                        break;
                    }
                    return arrayList8;
                } finally {
                    jjdVarF8.close();
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT c.person_id, c.person_name, c.profile_path, SUM(cnt) as appearance_count,\n               MAX(c.max_popularity) as max_popularity FROM (\n            SELECT c2.person_id, c2.person_name, c2.profile_path, COUNT(DISTINCT c2.tmdb_id) as cnt,\n                   MAX(c2.popularity) as max_popularity,\n                   MIN(c2.display_order) as min_display_order\n            FROM credits c2\n            INNER JOIN movies m ON c2.tmdb_id = m.tmdb_id AND c2.media_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON m.backend_id = wh.media_backend_id\n            WHERE c2.credit_type = 'crew' AND c2.job = 'Director' AND c2.person_id != 0\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c2.person_id\n            UNION ALL\n            SELECT c3.person_id, c3.person_name, c3.profile_path, COUNT(DISTINCT c3.tmdb_id) as cnt,\n                   MAX(c3.popularity) as max_popularity,\n                   MIN(c3.display_order) as min_display_order\n            FROM credits c3\n            INNER JOIN shows s ON c3.tmdb_id = s.tmdb_id AND c3.media_type = 'show'\n            INNER JOIN (\n                SELECT DISTINCT show_backend_id FROM watch_history\n                WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.show_backend_id\n            WHERE c3.credit_type = 'crew' AND c3.job = 'Director' AND c3.person_id != 0\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY c3.person_id\n        ) c\n        GROUP BY c.person_id\n        ORDER BY appearance_count DESC, max_popularity DESC, MIN(c.min_display_order) ASC\n        LIMIT ?\n        ");
                try {
                    jjdVarF9.A(1, str);
                    jjdVarF9.A(2, str2);
                    long j10 = i;
                    jjdVarF9.e(3, j10);
                    jjdVarF9.A(4, str);
                    jjdVarF9.A(5, str2);
                    jjdVarF9.e(6, j10);
                    jjdVarF9.e(7, 10L);
                    ArrayList arrayList9 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList9.add(new lgb((int) jjdVarF9.getLong(0), (int) jjdVarF9.getLong(3), jjdVarF9.L(1), jjdVarF9.isNull(2) ? null : jjdVarF9.L(2)));
                        break;
                    }
                    return arrayList9;
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        SELECT CAST(strftime('%w', watched_at, 'localtime') AS INTEGER) as bucket, COUNT(*) as count\n        FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL\n        AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
                try {
                    if (str == null) {
                        jjdVarF10.j(1);
                    } else {
                        jjdVarF10.A(1, str);
                    }
                    if (str == null) {
                        jjdVarF10.j(2);
                    } else {
                        jjdVarF10.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF10.j(3);
                    } else {
                        jjdVarF10.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF10.j(4);
                    } else {
                        jjdVarF10.A(4, str2);
                    }
                    jjdVarF10.e(5, i);
                    ArrayList arrayList10 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList10.add(new l9h((int) jjdVarF10.getLong(0), (int) jjdVarF10.getLong(1)));
                        break;
                    }
                    jjdVarF10.close();
                    return arrayList10;
                } catch (Throwable th5) {
                    jjdVarF10.close();
                    throw th5;
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("\n        SELECT MIN(watched_at) FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    jjdVarF11.A(1, str);
                    jjdVarF11.A(2, str);
                    if (str2 == null) {
                        jjdVarF11.j(3);
                    } else {
                        jjdVarF11.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF11.j(4);
                    } else {
                        jjdVarF11.A(4, str2);
                    }
                    jjdVarF11.e(5, i);
                    if (jjdVarF11.Z() && !jjdVarF11.isNull(0)) {
                        strL = jjdVarF11.L(0);
                        break;
                    } else {
                        strL = null;
                    }
                    return strL;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("\n        SELECT show_backend_id, season_number, episode_number, title, watched_at\n        FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY watched_at ASC LIMIT 1\n        ");
                try {
                    if (str == null) {
                        jjdVarF12.j(1);
                        jjdVarF12.j(2);
                    } else {
                        jjdVarF12.A(1, str);
                        jjdVarF12.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF12.j(3);
                        jjdVarF12.j(4);
                    } else {
                        jjdVarF12.A(3, str2);
                        jjdVarF12.A(4, str2);
                    }
                    jjdVarF12.e(5, i);
                    if (jjdVarF12.Z()) {
                        vt4Var = new vt4((int) jjdVarF12.getLong(1), (int) jjdVarF12.getLong(2), jjdVarF12.L(0), jjdVarF12.isNull(3) ? null : jjdVarF12.L(3), jjdVarF12.isNull(4) ? null : jjdVarF12.L(4));
                    } else {
                        vt4Var = null;
                    }
                    jjdVarF12.close();
                    return vt4Var;
                } catch (Throwable th6) {
                    jjdVarF12.close();
                    throw th6;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT CAST(strftime('%H', watched_at, 'localtime') AS INTEGER) as bucket, COUNT(*) as count\n        FROM episodes\n        WHERE is_watched = 1 AND watched_at IS NOT NULL\n        AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
                try {
                    if (str == null) {
                        jjdVarF13.j(1);
                    } else {
                        jjdVarF13.A(1, str);
                    }
                    if (str == null) {
                        jjdVarF13.j(2);
                    } else {
                        jjdVarF13.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF13.j(3);
                    } else {
                        jjdVarF13.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF13.j(4);
                    } else {
                        jjdVarF13.A(4, str2);
                    }
                    jjdVarF13.e(5, i);
                    ArrayList arrayList11 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList11.add(new l9h((int) jjdVarF13.getLong(0), (int) jjdVarF13.getLong(1)));
                        break;
                    }
                    jjdVarF13.close();
                    return arrayList11;
                } catch (Throwable th7) {
                    jjdVarF13.close();
                    throw th7;
                }
            case 14:
                return z(obj);
            case 15:
                return A(obj);
            case 16:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("\n        SELECT COALESCE(SUM(plays - 1), 0) FROM episodes\n        WHERE is_watched = 1 AND plays > 1\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str == null) {
                        jjdVarF14.j(1);
                    } else {
                        jjdVarF14.A(1, str);
                    }
                    if (str == null) {
                        jjdVarF14.j(2);
                    } else {
                        jjdVarF14.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF14.j(3);
                    } else {
                        jjdVarF14.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF14.j(4);
                    } else {
                        jjdVarF14.A(4, str2);
                    }
                    jjdVarF14.e(5, i);
                    return lra.l(jjdVarF14, jjdVarF14.Z() ? (int) jjdVarF14.getLong(0) : 0);
                } catch (Throwable th8) {
                    jjdVarF14.close();
                    throw th8;
                }
            case 17:
                return B(obj);
            case 18:
                return C(obj);
            case 19:
                return E(obj);
            case 20:
                return F(obj);
            case 21:
                return G(obj);
            case 22:
                return H(obj);
            case 23:
                return I(obj);
            case 24:
                return J(obj);
            case 25:
                return K(obj);
            case 26:
                return L(obj);
            case 27:
                return M(obj);
            case 28:
                return N(obj);
            default:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("\n        SELECT AVG(CAST(m.user_rating AS REAL)) FROM (\n            SELECT backend_id, watch_state, watched_at, user_rating, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, user_rating, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.user_rating IS NOT NULL AND m.watch_state = 'WATCHED'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str == null) {
                        jjdVarF15.j(1);
                    } else {
                        jjdVarF15.A(1, str);
                    }
                    if (str == null) {
                        jjdVarF15.j(2);
                    } else {
                        jjdVarF15.A(2, str);
                    }
                    if (str2 == null) {
                        jjdVarF15.j(3);
                    } else {
                        jjdVarF15.A(3, str2);
                    }
                    if (str2 == null) {
                        jjdVarF15.j(4);
                    } else {
                        jjdVarF15.A(4, str2);
                    }
                    jjdVarF15.e(5, i);
                    if (jjdVarF15.Z() && !jjdVarF15.isNull(0)) {
                        d = new Double(jjdVarF15.getDouble(0));
                        break;
                    } else {
                        d = null;
                    }
                    jjdVarF15.close();
                    return d;
                } catch (Throwable th9) {
                    jjdVarF15.close();
                    throw th9;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b7(int i, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = i;
        this.y = str;
        this.z = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b7(String str, String str2, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = i;
    }
}
