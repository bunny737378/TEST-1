package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xu9 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu9(String str, String str2, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = i;
    }

    private final Object A(Object obj) throws Exception {
        int i = this.A;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT pc.company_id, pc.company_name, pc.logo_path, SUM(cnt) as appearance_count FROM (\n            SELECT pc2.company_id, pc2.company_name, pc2.logo_path, COUNT(DISTINCT pc2.tmdb_id) as cnt\n            FROM production_companies pc2\n            INNER JOIN movies m ON pc2.tmdb_id = m.tmdb_id AND pc2.media_type = 'movie'\n            WHERE m.watch_state = 'WATCHED'\n            AND (? IS NULL OR m.watched_at >= ?)\n            AND (? IS NULL OR m.watched_at < ?)\n            AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY pc2.company_id\n            UNION ALL\n            SELECT pc3.company_id, pc3.company_name, pc3.logo_path, COUNT(DISTINCT pc3.tmdb_id) as cnt\n            FROM production_companies pc3\n            INNER JOIN shows s ON pc3.tmdb_id = s.tmdb_id AND pc3.media_type = 'show'\n            WHERE s.backend_id IN (\n                SELECT DISTINCT e.show_backend_id FROM episodes e\n                WHERE e.is_watched = 1\n                AND (? IS NULL OR e.watched_at >= ?)\n                AND (? IS NULL OR e.watched_at < ?)\n            )\n            AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY pc3.company_id\n        ) pc\n        GROUP BY pc.company_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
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
                arrayList.add(new kv2((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(3), jjdVarF0.L(1), jjdVarF0.isNull(2) ? null : jjdVarF0.L(2)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT pc.company_id, pc.company_name, pc.logo_path, SUM(cnt) as appearance_count FROM (\n            SELECT pc2.company_id, pc2.company_name, pc2.logo_path, COUNT(DISTINCT pc2.tmdb_id) as cnt\n            FROM production_companies pc2\n            INNER JOIN movies m ON pc2.tmdb_id = m.tmdb_id AND pc2.media_type = 'movie'\n            INNER JOIN (\n                SELECT DISTINCT media_backend_id FROM watch_history\n                WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n            ) wh ON m.backend_id = wh.media_backend_id\n            WHERE (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY pc2.company_id\n            UNION ALL\n            SELECT pc3.company_id, pc3.company_name, pc3.logo_path, COUNT(DISTINCT pc3.tmdb_id) as cnt\n            FROM production_companies pc3\n            INNER JOIN shows s ON pc3.tmdb_id = s.tmdb_id AND pc3.media_type = 'show'\n            INNER JOIN (\n                SELECT DISTINCT show_backend_id FROM watch_history\n                WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n            ) wh ON s.backend_id = wh.show_backend_id\n            WHERE (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n            GROUP BY pc3.company_id\n        ) pc\n        GROUP BY pc.company_id\n        ORDER BY appearance_count DESC\n        LIMIT ?\n        ");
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
                arrayList.add(new kv2((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(3), jjdVarF0.L(1), jjdVarF0.isNull(2) ? null : jjdVarF0.L(2)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE seasons SET backend_id = ? WHERE show_backend_id = ? AND season_number = ?");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE seasons SET last_watched_at = ? WHERE show_backend_id = ? AND season_number = ?");
        try {
            String str = this.y;
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT AVG(CAST(user_rating AS REAL)) FROM shows\n        WHERE user_rating IS NOT NULL\n        AND COALESCE(anime_type, '') != 'movie'\n        AND backend_id IN (\n            SELECT DISTINCT e.show_backend_id FROM episodes e\n            WHERE e.is_watched = 1\n            AND (? IS NULL OR e.watched_at >= ?)\n            AND (? IS NULL OR e.watched_at < ?)\n        )\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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
            Double d = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                d = new Double(jjdVarF0.getDouble(0));
            }
            jjdVarF0.close();
            return d;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.backend_id, s.tmdb_id, COALESCE(mc.title, s.title) as title, mc.poster_url, mc.fanart_url, s.user_rating,\n               s.anime_type, s.aired_episodes\n        FROM shows s LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.user_rating IS NOT NULL\n        AND s.backend_id IN (\n            SELECT DISTINCT e.show_backend_id FROM episodes e\n            WHERE e.is_watched = 1\n            AND (? IS NULL OR e.watched_at >= ?)\n            AND (? IS NULL OR e.watched_at < ?)\n        )\n        AND COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY s.user_rating DESC, s.title ASC LIMIT ?\n        ");
        int i = 2;
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
                jjdVarF0.A(2, str);
            }
            int i2 = 4;
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(3, str2);
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            jjdVarF0.e(6, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                arrayList.add(new nsc((int) jjdVarF0.getLong(5), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), strL, jjdVarF0.L(i), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2), jjdVarF0.isNull(6) ? null : jjdVarF0.L(6)));
                i = 2;
                i2 = 4;
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object H(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.backend_id, s.tmdb_id, COALESCE(mc.title, s.title) as title, mc.fanart_url, mc.poster_url, s.plays,\n               COALESCE((\n                   SELECT SUM(COALESCE(e.runtime, s.runtime) * MAX(e.plays, 1))\n                   FROM episodes e\n                   WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1 AND e.season_number > 0\n               ), 0) as total_runtime,\n               s.anime_type, s.aired_episodes\n        FROM shows s LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.backend_id IN (\n            SELECT DISTINCT e2.show_backend_id FROM episodes e2\n            WHERE e2.is_watched = 1\n            AND (? IS NULL OR e2.watched_at >= ?)\n            AND (? IS NULL OR e2.watched_at < ?)\n        )\n        AND COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY s.plays DESC LIMIT 1\n        ");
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
            Object ws9Var = null;
            if (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                ws9Var = new ws9((int) jjdVarF0.getLong(5), (int) jjdVarF0.getLong(6), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8)), strL, jjdVarF0.L(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4), jjdVarF0.isNull(7) ? null : jjdVarF0.L(7));
            }
            jjdVarF0.close();
            return ws9Var;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object I(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.backend_id, s.tmdb_id, COALESCE(mc.title, s.title) as title, mc.poster_url, mc.fanart_url, s.plays,\n               s.anime_type, s.aired_episodes\n        FROM shows s LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.plays >= 1\n        AND s.backend_id IN (\n            SELECT DISTINCT e.show_backend_id FROM episodes e\n            WHERE e.is_watched = 1\n            AND (? IS NULL OR e.watched_at >= ?)\n            AND (? IS NULL OR e.watched_at < ?)\n        )\n        AND COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY s.plays DESC LIMIT ?\n        ");
        int i = 2;
        String str = this.y;
        try {
            if (str == null) {
                jjdVarF0.j(1);
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(1, str);
                jjdVarF0.A(2, str);
            }
            int i2 = 4;
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(3, str2);
                jjdVarF0.A(4, str2);
            }
            jjdVarF0.e(5, this.A);
            jjdVarF0.e(6, 10L);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                arrayList.add(new bi9((int) jjdVarF0.getLong(5), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), strL, jjdVarF0.L(i), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2), jjdVarF0.isNull(6) ? null : jjdVarF0.L(6)));
                i = 2;
                i2 = 4;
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
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM shows\n        WHERE user_rating IS NOT NULL\n        AND COALESCE(anime_type, '') != 'movie'\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1\n            AND (? IS NULL OR e.watched_at >= ?)\n            AND (? IS NULL OR e.watched_at < ?)\n        )\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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

    private final Object K(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.year\n        FROM shows s\n        INNER JOIN episodes e ON e.show_backend_id = s.backend_id AND e.is_watched = 1\n        WHERE s.year IS NOT NULL\n        AND COALESCE(s.anime_type, '') != 'movie'\n        AND (? IS NULL OR e.watched_at >= ?)\n        AND (? IS NULL OR e.watched_at < ?)\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY s.backend_id\n        ");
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

    private final Object L(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT AVG(CAST(s.user_rating AS REAL)) FROM shows s\n        INNER JOIN (\n            SELECT DISTINCT show_backend_id FROM watch_history\n            WHERE media_type = 'episode' AND watched_at >= ? AND watched_at < ?\n        ) wh ON s.backend_id = wh.show_backend_id\n        WHERE s.user_rating IS NOT NULL\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            Double d = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                d = new Double(jjdVarF0.getDouble(0));
            }
            return d;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object M(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT AVG(CAST(m.user_rating AS REAL)) FROM (\n            SELECT backend_id, year, runtime, user_rating FROM movies\n            UNION ALL\n            SELECT backend_id, year, runtime, user_rating FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        WHERE m.user_rating IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            Double d = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                d = new Double(jjdVarF0.getDouble(0));
            }
            return d;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT AVG(m.runtime) FROM (\n            SELECT backend_id, year, runtime, user_rating FROM movies\n            UNION ALL\n            SELECT backend_id, year, runtime, user_rating FROM shows WHERE anime_type = 'movie'\n        ) m\n        INNER JOIN (\n            SELECT DISTINCT media_backend_id FROM watch_history\n            WHERE media_type = 'movie' AND watched_at >= ? AND watched_at < ?\n        ) wh ON m.backend_id = wh.media_backend_id\n        WHERE m.runtime IS NOT NULL\n        AND (? = 0 OR (m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND m.backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        ");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.A(2, this.z);
            jjdVarF0.e(3, this.A);
            Double d = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                d = new Double(jjdVarF0.getDouble(0));
            }
            return d;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object O(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.watched_day_of_week AS bucket, COUNT(*) AS count\n        FROM watch_history wh\n        WHERE wh.media_type = 'episode' AND wh.watched_day_of_week IS NOT NULL\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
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
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new l9h((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object P(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT wh.watched_day_of_week AS bucket, COUNT(*) AS count\n        FROM watch_history wh\n        WHERE wh.media_type = 'movie' AND wh.watched_day_of_week IS NOT NULL\n        AND (? IS NULL OR wh.watched_at >= ?)\n        AND (? IS NULL OR wh.watched_at < ?)\n        AND (? = 0 OR (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED'))))\n        GROUP BY bucket\n        ");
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
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new l9h((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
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
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT m.year FROM (\n            SELECT backend_id, watch_state, watched_at, (CASE WHEN release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(release_date, 1, 4) AS INTEGER) ELSE year END) AS year, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, year, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED' AND m.year IS NOT NULL\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 3:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 4:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 5:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 6:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 7:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 8:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 9:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 10:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 11:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 12:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 14:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 15:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 16:
                ((xu9) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 17:
                ((xu9) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 18:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 19:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 20:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 21:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 22:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 23:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 24:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 25:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 26:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 27:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            case 28:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
            default:
                return ((xu9) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                xu9 xu9Var = new xu9(this.y, this.z, this.A, ja3Var, (byte) 0);
                xu9Var.x = obj;
                return xu9Var;
            case 1:
                xu9 xu9Var2 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 1);
                xu9Var2.x = obj;
                return xu9Var2;
            case 2:
                xu9 xu9Var3 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 2);
                xu9Var3.x = obj;
                return xu9Var3;
            case 3:
                xu9 xu9Var4 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 3);
                xu9Var4.x = obj;
                return xu9Var4;
            case 4:
                xu9 xu9Var5 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 4);
                xu9Var5.x = obj;
                return xu9Var5;
            case 5:
                xu9 xu9Var6 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 5);
                xu9Var6.x = obj;
                return xu9Var6;
            case 6:
                xu9 xu9Var7 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 6);
                xu9Var7.x = obj;
                return xu9Var7;
            case 7:
                xu9 xu9Var8 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 7);
                xu9Var8.x = obj;
                return xu9Var8;
            case 8:
                xu9 xu9Var9 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 8);
                xu9Var9.x = obj;
                return xu9Var9;
            case 9:
                xu9 xu9Var10 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 9);
                xu9Var10.x = obj;
                return xu9Var10;
            case 10:
                xu9 xu9Var11 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 10);
                xu9Var11.x = obj;
                return xu9Var11;
            case 11:
                xu9 xu9Var12 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 11);
                xu9Var12.x = obj;
                return xu9Var12;
            case 12:
                xu9 xu9Var13 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 12);
                xu9Var13.x = obj;
                return xu9Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xu9 xu9Var14 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 13);
                xu9Var14.x = obj;
                return xu9Var14;
            case 14:
                xu9 xu9Var15 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 14);
                xu9Var15.x = obj;
                return xu9Var15;
            case 15:
                xu9 xu9Var16 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 15);
                xu9Var16.x = obj;
                return xu9Var16;
            case 16:
                xu9 xu9Var17 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 16);
                xu9Var17.x = obj;
                return xu9Var17;
            case 17:
                xu9 xu9Var18 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 17);
                xu9Var18.x = obj;
                return xu9Var18;
            case 18:
                xu9 xu9Var19 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 18);
                xu9Var19.x = obj;
                return xu9Var19;
            case 19:
                xu9 xu9Var20 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 19);
                xu9Var20.x = obj;
                return xu9Var20;
            case 20:
                xu9 xu9Var21 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 20);
                xu9Var21.x = obj;
                return xu9Var21;
            case 21:
                xu9 xu9Var22 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 21);
                xu9Var22.x = obj;
                return xu9Var22;
            case 22:
                xu9 xu9Var23 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 22);
                xu9Var23.x = obj;
                return xu9Var23;
            case 23:
                xu9 xu9Var24 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 23);
                xu9Var24.x = obj;
                return xu9Var24;
            case 24:
                xu9 xu9Var25 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 24);
                xu9Var25.x = obj;
                return xu9Var25;
            case 25:
                xu9 xu9Var26 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 25);
                xu9Var26.x = obj;
                return xu9Var26;
            case 26:
                xu9 xu9Var27 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 26);
                xu9Var27.x = obj;
                return xu9Var27;
            case 27:
                xu9 xu9Var28 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 27);
                xu9Var28.x = obj;
                return xu9Var28;
            case 28:
                xu9 xu9Var29 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 28);
                xu9Var29.x = obj;
                return xu9Var29;
            default:
                xu9 xu9Var30 = new xu9(this.y, this.z, this.A, ja3Var, (byte) 29);
                xu9Var30.x = obj;
                return xu9Var30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Double d;
        String strL;
        ju9 ju9Var;
        ju9 ju9Var2;
        String strL2;
        cu9 cu9Var;
        ws9 ws9Var;
        byte b = this.w;
        int i = this.A;
        String str = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT AVG(m.runtime) FROM (\n            SELECT backend_id, watch_state, watched_at, runtime, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, runtime, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED' AND m.runtime IS NOT NULL\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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
                    if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                        d = new Double(jjdVarF0.getDouble(0));
                        break;
                    } else {
                        d = null;
                    }
                    jjdVarF0.close();
                    return d;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT CAST(strftime('%w', watched_at, 'localtime') AS INTEGER) as bucket, COUNT(*) as count\n        FROM movies\n        WHERE watch_state = 'WATCHED' AND watched_at IS NOT NULL\n        AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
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
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new l9h((int) jjdVarF1.getLong(0), (int) jjdVarF1.getLong(1)));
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
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT MIN(watched_at) FROM movies\n        WHERE watch_state = 'WATCHED' AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    jjdVarF2.A(1, str2);
                    jjdVarF2.A(2, str2);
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
                    if (jjdVarF2.Z() && !jjdVarF2.isNull(0)) {
                        strL = jjdVarF2.L(0);
                        break;
                    } else {
                        strL = null;
                    }
                    return strL;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT m.backend_id, m.tmdb_id, COALESCE(mc.title, mcs.title, m.title) as title,\n               COALESCE(mc.fanart_url, mcs.fanart_url) as fanart_url,\n               COALESCE(mc.poster_url, mcs.poster_url) as poster_url, m.watched_at, m.plays, m.anime_type, m.aired_episodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, watch_state, watched_at, plays, NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, plays, anime_type, aired_episodes\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.watch_state = 'WATCHED' AND m.watched_at IS NOT NULL AND m.watched_at != 'unknown'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.watched_at ASC LIMIT 1\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF3.j(1);
                        jjdVarF3.j(2);
                    } else {
                        jjdVarF3.A(1, str2);
                        jjdVarF3.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF3.j(3);
                        jjdVarF3.j(4);
                    } else {
                        jjdVarF3.A(3, str);
                        jjdVarF3.A(4, str);
                    }
                    jjdVarF3.e(5, i);
                    if (jjdVarF3.Z()) {
                        ju9Var = new ju9((int) jjdVarF3.getLong(6), jjdVarF3.isNull(1) ? null : new Integer((int) jjdVarF3.getLong(1)), jjdVarF3.isNull(8) ? null : new Integer((int) jjdVarF3.getLong(8)), jjdVarF3.L(0), jjdVarF3.L(2), jjdVarF3.isNull(3) ? null : jjdVarF3.L(3), jjdVarF3.isNull(4) ? null : jjdVarF3.L(4), jjdVarF3.isNull(5) ? null : jjdVarF3.L(5), jjdVarF3.isNull(7) ? null : jjdVarF3.L(7));
                    } else {
                        ju9Var = null;
                    }
                    jjdVarF3.close();
                    return ju9Var;
                } catch (Throwable th3) {
                    jjdVarF3.close();
                    throw th3;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT m.backend_id, m.tmdb_id, COALESCE(mc.title, mcs.title, m.title) as title,\n               COALESCE(mc.poster_url, mcs.poster_url) as poster_url,\n               COALESCE(mc.fanart_url, mcs.fanart_url) as fanart_url, m.user_rating, m.anime_type, m.aired_episodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, watched_at, user_rating, NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title, last_watched_at AS watched_at, user_rating, anime_type, aired_episodes\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.user_rating IS NOT NULL\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.user_rating DESC, m.title ASC LIMIT ?\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF4.j(1);
                        jjdVarF4.j(2);
                    } else {
                        jjdVarF4.A(1, str2);
                        jjdVarF4.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF4.j(3);
                        jjdVarF4.j(4);
                    } else {
                        jjdVarF4.A(3, str);
                        jjdVarF4.A(4, str);
                    }
                    jjdVarF4.e(5, i);
                    jjdVarF4.e(6, 10L);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList2.add(new nsc((int) jjdVarF4.getLong(5), jjdVarF4.isNull(1) ? null : new Integer((int) jjdVarF4.getLong(1)), jjdVarF4.isNull(7) ? null : new Integer((int) jjdVarF4.getLong(7)), jjdVarF4.L(0), jjdVarF4.L(2), jjdVarF4.isNull(3) ? null : jjdVarF4.L(3), jjdVarF4.isNull(4) ? null : jjdVarF4.L(4), jjdVarF4.isNull(6) ? null : jjdVarF4.L(6)));
                        break;
                    }
                    jjdVarF4.close();
                    return arrayList2;
                } catch (Throwable th4) {
                    jjdVarF4.close();
                    throw th4;
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        SELECT CAST(strftime('%H', watched_at, 'localtime') AS INTEGER) as bucket, COUNT(*) as count\n        FROM movies\n        WHERE watch_state = 'WATCHED' AND watched_at IS NOT NULL\n        AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY bucket\n        ");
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
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList3.add(new l9h((int) jjdVarF5.getLong(0), (int) jjdVarF5.getLong(1)));
                        break;
                    }
                    jjdVarF5.close();
                    return arrayList3;
                } catch (Throwable th5) {
                    jjdVarF5.close();
                    throw th5;
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("\n        SELECT m.backend_id, m.tmdb_id, COALESCE(mc.title, mcs.title, m.title) as title,\n               COALESCE(mc.fanart_url, mcs.fanart_url) as fanart_url,\n               COALESCE(mc.poster_url, mcs.poster_url) as poster_url, m.watched_at, m.plays, m.anime_type, m.aired_episodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, watch_state, watched_at, plays, NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, plays, anime_type, aired_episodes\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.watch_state = 'WATCHED' AND m.watched_at IS NOT NULL AND m.watched_at != 'unknown'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.watched_at DESC LIMIT 1\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF6.j(1);
                        jjdVarF6.j(2);
                    } else {
                        jjdVarF6.A(1, str2);
                        jjdVarF6.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF6.j(3);
                        jjdVarF6.j(4);
                    } else {
                        jjdVarF6.A(3, str);
                        jjdVarF6.A(4, str);
                    }
                    jjdVarF6.e(5, i);
                    if (jjdVarF6.Z()) {
                        ju9Var2 = new ju9((int) jjdVarF6.getLong(6), jjdVarF6.isNull(1) ? null : new Integer((int) jjdVarF6.getLong(1)), jjdVarF6.isNull(8) ? null : new Integer((int) jjdVarF6.getLong(8)), jjdVarF6.L(0), jjdVarF6.L(2), jjdVarF6.isNull(3) ? null : jjdVarF6.L(3), jjdVarF6.isNull(4) ? null : jjdVarF6.L(4), jjdVarF6.isNull(5) ? null : jjdVarF6.L(5), jjdVarF6.isNull(7) ? null : jjdVarF6.L(7));
                    } else {
                        ju9Var2 = null;
                    }
                    jjdVarF6.close();
                    return ju9Var2;
                } catch (Throwable th6) {
                    jjdVarF6.close();
                    throw th6;
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT MAX(watched_at) FROM movies\n        WHERE watch_state = 'WATCHED' AND watched_at IS NOT NULL AND watched_at != 'unknown'\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF7.j(1);
                    } else {
                        jjdVarF7.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF7.j(2);
                    } else {
                        jjdVarF7.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF7.j(3);
                    } else {
                        jjdVarF7.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF7.j(4);
                    } else {
                        jjdVarF7.A(4, str);
                    }
                    jjdVarF7.e(5, i);
                    if (jjdVarF7.Z() && !jjdVarF7.isNull(0)) {
                        strL2 = jjdVarF7.L(0);
                        break;
                    } else {
                        strL2 = null;
                    }
                    jjdVarF7.close();
                    return strL2;
                } catch (Throwable th7) {
                    jjdVarF7.close();
                    throw th7;
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("\n        SELECT m.title, m.runtime FROM (\n            SELECT backend_id, title, watch_state, watched_at, runtime, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, runtime, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.watch_state = 'WATCHED' AND m.runtime IS NOT NULL\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.runtime DESC\n        LIMIT 1\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF8.j(1);
                    } else {
                        jjdVarF8.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF8.j(2);
                    } else {
                        jjdVarF8.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF8.j(3);
                    } else {
                        jjdVarF8.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF8.j(4);
                    } else {
                        jjdVarF8.A(4, str);
                    }
                    jjdVarF8.e(5, i);
                    if (jjdVarF8.Z()) {
                        cu9Var = new cu9(jjdVarF8.L(0), (int) jjdVarF8.getLong(1));
                        break;
                    } else {
                        cu9Var = null;
                    }
                    jjdVarF8.close();
                    return cu9Var;
                } catch (Throwable th8) {
                    jjdVarF8.close();
                    throw th8;
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT m.backend_id, m.tmdb_id, COALESCE(mc.title, mcs.title, m.title) as title,\n               COALESCE(mc.fanart_url, mcs.fanart_url) as fanart_url,\n               COALESCE(mc.poster_url, mcs.poster_url) as poster_url, m.plays,\n               COALESCE(m.runtime, 0) * MAX(m.plays, 1) as total_runtime, m.anime_type, m.aired_episodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, watch_state, watched_at, plays, runtime, NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, plays, runtime, anime_type, aired_episodes\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.watch_state = 'WATCHED'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.plays DESC LIMIT 1\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF9.j(1);
                        jjdVarF9.j(2);
                    } else {
                        jjdVarF9.A(1, str2);
                        jjdVarF9.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF9.j(3);
                        jjdVarF9.j(4);
                    } else {
                        jjdVarF9.A(3, str);
                        jjdVarF9.A(4, str);
                    }
                    jjdVarF9.e(5, i);
                    if (jjdVarF9.Z()) {
                        ws9Var = new ws9((int) jjdVarF9.getLong(5), (int) jjdVarF9.getLong(6), jjdVarF9.isNull(1) ? null : new Integer((int) jjdVarF9.getLong(1)), jjdVarF9.isNull(8) ? null : new Integer((int) jjdVarF9.getLong(8)), jjdVarF9.L(0), jjdVarF9.L(2), jjdVarF9.isNull(3) ? null : jjdVarF9.L(3), jjdVarF9.isNull(4) ? null : jjdVarF9.L(4), jjdVarF9.isNull(7) ? null : jjdVarF9.L(7));
                    } else {
                        ws9Var = null;
                    }
                    jjdVarF9.close();
                    return ws9Var;
                } catch (Throwable th9) {
                    jjdVarF9.close();
                    throw th9;
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        SELECT m.backend_id, m.tmdb_id, COALESCE(mc.title, mcs.title, m.title) as title,\n               COALESCE(mc.poster_url, mcs.poster_url) as poster_url,\n               COALESCE(mc.fanart_url, mcs.fanart_url) as fanart_url, m.plays, m.anime_type, m.aired_episodes\n        FROM (\n            SELECT backend_id, tmdb_id, title, watch_state, watched_at, plays, NULL AS anime_type, NULL AS aired_episodes FROM movies\n            UNION ALL\n            SELECT backend_id, tmdb_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, plays, anime_type, aired_episodes\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON m.backend_id = mcs.backend_id AND mcs.media_type = 'SHOW'\n        WHERE m.watch_state = 'WATCHED' AND m.plays >= 1\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ORDER BY m.plays DESC LIMIT ?\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF10.j(1);
                        jjdVarF10.j(2);
                    } else {
                        jjdVarF10.A(1, str2);
                        jjdVarF10.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF10.j(3);
                        jjdVarF10.j(4);
                    } else {
                        jjdVarF10.A(3, str);
                        jjdVarF10.A(4, str);
                    }
                    jjdVarF10.e(5, i);
                    jjdVarF10.e(6, 10L);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList4.add(new bi9((int) jjdVarF10.getLong(5), jjdVarF10.isNull(1) ? null : new Integer((int) jjdVarF10.getLong(1)), jjdVarF10.isNull(7) ? null : new Integer((int) jjdVarF10.getLong(7)), jjdVarF10.L(0), jjdVarF10.L(2), jjdVarF10.isNull(3) ? null : jjdVarF10.L(3), jjdVarF10.isNull(4) ? null : jjdVarF10.L(4), jjdVarF10.isNull(6) ? null : jjdVarF10.L(6)));
                        break;
                    }
                    jjdVarF10.close();
                    return arrayList4;
                } catch (Throwable th10) {
                    jjdVarF10.close();
                    throw th10;
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("\n        SELECT COALESCE(SUM(plays - 1), 0) FROM movies\n        WHERE watch_state = 'WATCHED' AND plays > 1\n        AND (? IS NULL OR watched_at >= ?)\n        AND (? IS NULL OR watched_at < ?)\n        AND (? = 0 OR backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        ");
                try {
                    if (str2 == null) {
                        jjdVarF11.j(1);
                    } else {
                        jjdVarF11.A(1, str2);
                    }
                    if (str2 == null) {
                        jjdVarF11.j(2);
                    } else {
                        jjdVarF11.A(2, str2);
                    }
                    if (str == null) {
                        jjdVarF11.j(3);
                    } else {
                        jjdVarF11.A(3, str);
                    }
                    if (str == null) {
                        jjdVarF11.j(4);
                    } else {
                        jjdVarF11.A(4, str);
                    }
                    jjdVarF11.e(5, i);
                    return lra.l(jjdVarF11, jjdVarF11.Z() ? (int) jjdVarF11.getLong(0) : 0);
                } catch (Throwable th11) {
                    jjdVarF11.close();
                    throw th11;
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("\n        SELECT COUNT(*) FROM (\n            SELECT backend_id, watch_state, watched_at, user_rating, NULL AS anime_type FROM movies\n            UNION ALL\n            SELECT backend_id,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END AS watch_state,\n                   last_watched_at AS watched_at, user_rating, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n        WHERE m.user_rating IS NOT NULL AND m.watch_state = 'WATCHED'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n        ");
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
                    return lra.l(jjdVarF12, jjdVarF12.Z() ? (int) jjdVarF12.getLong(0) : 0);
                } catch (Throwable th12) {
                    jjdVarF12.close();
                    throw th12;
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
            case 27:
                return O(obj);
            case 28:
                return P(obj);
            default:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT\n            date(datetime(wh.watched_at, 'localtime')) AS dayKey,\n            CASE wh.media_type WHEN 'movie' THEN 'm:' || wh.media_backend_id ELSE 's:' || wh.show_backend_id END AS titleKey,\n            MAX(CASE wh.media_type WHEN 'movie' THEN COALESCE(mc_m.poster_url, mc_ms.poster_url) ELSE mc_s.poster_url END) AS posterUrl,\n            COUNT(*) AS plays,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'movie' THEN COALESCE(wh.runtime, s_af.runtime, 0) ELSE COALESCE(wh.runtime, s.runtime, 45) END), 0) AS minutes\n        FROM watch_history wh\n        LEFT JOIN shows s ON wh.media_type = 'episode' AND wh.show_backend_id = s.backend_id\n        LEFT JOIN shows s_af ON wh.media_type = 'movie' AND wh.media_backend_id = s_af.backend_id AND s_af.anime_type = 'movie'\n        LEFT JOIN media_cache mc_m ON wh.media_type = 'movie' AND wh.media_backend_id = mc_m.backend_id AND mc_m.media_type = 'MOVIE'\n        LEFT JOIN media_cache mc_ms ON wh.media_type = 'movie' AND wh.media_backend_id = mc_ms.backend_id AND mc_ms.media_type = 'SHOW'\n        LEFT JOIN media_cache mc_s ON wh.media_type = 'episode' AND wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        WHERE wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) BETWEEN ? AND ?\n        AND (? = 0 OR (\n            CASE wh.media_type\n                WHEN 'movie' THEN (wh.media_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')) AND wh.media_backend_id NOT IN (SELECT h.backend_id FROM hidden_items h JOIN shows s_h ON s_h.backend_id = h.backend_id AND s_h.anime_type = 'movie' WHERE h.media_type = 'SHOW' AND h.section IN ('CALENDAR', 'DROPPED')))\n                ELSE wh.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED'))\n            END\n        ))\n        GROUP BY dayKey, titleKey\n        ");
                try {
                    jjdVarF13.A(1, str2);
                    jjdVarF13.A(2, str);
                    jjdVarF13.e(3, i);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList5.add(new vu3((int) jjdVarF13.getLong(3), (int) jjdVarF13.getLong(4), jjdVarF13.L(0), jjdVarF13.L(1), jjdVarF13.isNull(2) ? null : jjdVarF13.L(2)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF13.close();
                }
        }
    }
}
