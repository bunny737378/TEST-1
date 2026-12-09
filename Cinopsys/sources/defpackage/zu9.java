package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zu9 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zu9(boolean z, long j, long j2, long j3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = j;
        this.A = j2;
        this.B = j3;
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
        }
        return ((zu9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                zu9 zu9Var = new zu9(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                zu9Var.x = obj;
                return zu9Var;
            default:
                zu9 zu9Var2 = new zu9(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                zu9Var2.x = obj;
                return zu9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.B;
        long j2 = this.A;
        long j3 = this.z;
        boolean z = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT backend_id FROM movies\n        WHERE tmdb_id IS NOT NULL\n        AND (watch_state != 'DEFAULT' OR user_rating IS NOT NULL)\n        AND NOT EXISTS (\n            SELECT 1 FROM credits c\n            WHERE c.tmdb_id = movies.tmdb_id\n            AND c.media_type = 'movie' AND c.updated_at > CASE\n                WHEN movies.watch_state = 'WATCHLIST' AND ? = 1 THEN ?\n                WHEN movies.release_date IS NOT NULL AND movies.release_date != ''\n                    AND movies.release_date <= date('now', '-90 days') THEN ?\n                ELSE ?\n            END\n        )\n        ");
                try {
                    jjdVarF0.e(1, z ? 1L : 0L);
                    jjdVarF0.e(2, j3);
                    jjdVarF0.e(3, j2);
                    jjdVarF0.e(4, j);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT backend_id FROM shows\n        WHERE tmdb_id IS NOT NULL\n        AND (is_in_watchlist = 1 OR last_watched_at IS NOT NULL OR user_rating IS NOT NULL OR completed_episodes > 0)\n        AND NOT EXISTS (\n            SELECT 1 FROM credits c\n            WHERE c.tmdb_id = shows.tmdb_id\n            AND c.media_type = 'show'\n            AND c.updated_at > CASE\n                WHEN is_in_watchlist = 1 AND ? = 1 THEN ?\n                WHEN LOWER(COALESCE(status, '')) IN ('ended', 'canceled', 'cancelled') THEN ?\n                ELSE ?\n            END\n        )\n        ");
                try {
                    jjdVarF1.e(1, z ? 1L : 0L);
                    jjdVarF1.e(2, j3);
                    jjdVarF1.e(3, j2);
                    jjdVarF1.e(4, j);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
