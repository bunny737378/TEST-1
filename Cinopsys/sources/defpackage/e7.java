package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class e7 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(boolean z, int i, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = z;
        this.z = i;
        this.A = str;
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
        }
        return ((e7) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        String str = this.A;
        boolean z = this.y;
        switch (b) {
            case 0:
                e7 e7Var = new e7((byte) 0, this.z, ja3Var, this.A, this.y);
                e7Var.x = obj;
                return e7Var;
            case 1:
                e7 e7Var2 = new e7(z, i, str, ja3Var);
                e7Var2.x = obj;
                return e7Var2;
            case 2:
                e7 e7Var3 = new e7(z, str, i, ja3Var);
                e7Var3.x = obj;
                return e7Var3;
            default:
                e7 e7Var4 = new e7((byte) 3, this.z, ja3Var, this.A, this.y);
                e7Var4.x = obj;
                return e7Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        ec5 ec5Var = null;
        boolean z = this.y;
        String str = this.A;
        boolean z2 = false;
        int i = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT CASE WHEN \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     THEN 1 ELSE 0 END AS counted,\n               CASE WHEN m.y > 0 THEN m.y END AS year,\n               COALESCE(m.runtime, 0) AS minutes,\n               CASE WHEN m.user_rating IS NOT NULL THEN 1 ELSE 0 END AS rated\n        FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n    \n        WHERE m.backend_id = ? AND (COALESCE(m.anime_type, '') = 'movie') = ?\n    ");
                try {
                    jjdVarF0.e(1, i);
                    jjdVarF0.A(2, str);
                    jjdVarF0.e(3, z ? 1L : 0L);
                    if (jjdVarF0.Z()) {
                        ec5Var = new ec5(((int) jjdVarF0.getLong(0)) != 0, jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), (int) jjdVarF0.getLong(2), ((int) jjdVarF0.getLong(3)) != 0);
                    }
                    return ec5Var;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT s.backend_id AS show_backend_id, COALESCE((SELECT MAX((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = e.show_backend_id AND wh.season_number = e.season_number AND wh.episode_number = e.episode_number AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01')) FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1 AND (? = 1 OR e.season_number > 0)), '') AS day, s.title AS name \n        FROM shows s\n        WHERE COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        AND NOT EXISTS (SELECT 1 FROM episodes u WHERE u.show_backend_id = s.backend_id AND u.is_watched = 0\n            AND (? = 1 OR u.season_number > 0)\n            AND u.first_aired IS NOT NULL AND u.first_aired <= ?)\n    ");
                long j = z ? 1L : 0L;
                try {
                    jjdVarF1.e(1, j);
                    jjdVarF1.e(2, i);
                    jjdVarF1.e(3, j);
                    jjdVarF1.A(4, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new bte(jjdVarF1.L(0), jjdVarF1.L(1), jjdVarF1.isNull(2) ? null : jjdVarF1.L(2)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT done.show_backend_id AS show_backend_id, done.episodes AS episodes,\n               COUNT(DISTINCT date(datetime(wh.watched_at, 'localtime'))) AS days\n        FROM (\n            SELECT s.backend_id AS show_backend_id,\n                   (SELECT COUNT(*) FROM episodes e WHERE e.show_backend_id = s.backend_id\n                    AND (? = 1 OR e.season_number > 0)\n                    AND e.first_aired IS NOT NULL AND e.first_aired <= ?) AS episodes\n            \n        FROM shows s\n        WHERE COALESCE(s.anime_type, '') != 'movie'\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        AND NOT EXISTS (SELECT 1 FROM episodes u WHERE u.show_backend_id = s.backend_id AND u.is_watched = 0\n            AND (? = 1 OR u.season_number > 0)\n            AND u.first_aired IS NOT NULL AND u.first_aired <= ?)\n    \n        ) done\n        LEFT JOIN watch_history wh ON wh.media_type = 'episode' AND wh.show_backend_id = done.show_backend_id\n            AND (? = 1 OR wh.season_number > 0)\n            AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01'\n        WHERE done.episodes > 0\n        GROUP BY done.show_backend_id\n    ");
                long j2 = z ? 1L : 0L;
                try {
                    jjdVarF2.e(1, j2);
                    jjdVarF2.A(2, str);
                    jjdVarF2.e(3, i);
                    jjdVarF2.e(4, j2);
                    jjdVarF2.A(5, str);
                    jjdVarF2.e(6, j2);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList2.add(new uf8((int) jjdVarF2.getLong(1), (int) jjdVarF2.getLong(2), jjdVarF2.L(0)));
                    }
                    jjdVarF2.close();
                    return arrayList2;
                } catch (Throwable th) {
                    jjdVarF2.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("SELECT EXISTS(SELECT 1 FROM (\n        SELECT m.backend_id AS backend_id, CASE WHEN m.anime_type IS NULL THEN 1 ELSE 0 END AS from_movies,\n               m.rated_at AS rated_at, m.title AS title\n        FROM \n        (\n            SELECT m.backend_id, m.title, m.watch_state, COALESCE(CASE WHEN m.release_date GLOB '[1-9][0-9][0-9][0-9]*' THEN CAST(substr(m.release_date, 1, 4) AS INTEGER) END, m.year) AS y, m.runtime, m.plays, m.user_rating, m.rated_at,\n                   NULL AS anime_type\n            FROM movies m\n            UNION ALL\n            SELECT backend_id, title,\n                   CASE WHEN completed_episodes > 0 OR last_watched_at IS NOT NULL THEN 'WATCHED' ELSE 'DEFAULT' END,\n                   year, runtime, plays, user_rating, rated_at, anime_type\n            FROM shows WHERE anime_type = 'movie'\n        ) m\n     WHERE \n        m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = (CASE WHEN m.anime_type = 'movie' THEN 'SHOW' ELSE 'MOVIE' END) AND section IN ('CALENDAR', 'DROPPED')))\n     AND m.user_rating IS NOT NULL\n        UNION ALL\n        SELECT s.backend_id, 0, s.rated_at, s.title FROM shows s\n        WHERE s.user_rating IS NOT NULL AND COALESCE(s.anime_type, '') != 'movie'\n        AND EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = s.backend_id AND e.is_watched = 1)\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n    ) r WHERE r.backend_id = ? AND r.from_movies = ?)");
                long j3 = i;
                try {
                    jjdVarF3.e(1, j3);
                    jjdVarF3.e(2, j3);
                    jjdVarF3.A(3, str);
                    jjdVarF3.e(4, z ? 1L : 0L);
                    if (jjdVarF3.Z() && ((int) jjdVarF3.getLong(0)) != 0) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                } finally {
                    jjdVarF3.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e7(byte b, int i, ja3 ja3Var, String str, boolean z) {
        super(2, ja3Var);
        this.w = b;
        this.z = i;
        this.A = str;
        this.y = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(boolean z, String str, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = z;
        this.A = str;
        this.z = i;
    }
}
