package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class av9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av9(long j, long j2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = j2;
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
        return ((av9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                av9 av9Var = new av9(this.y, this.z, ja3Var, (byte) 0);
                av9Var.x = obj;
                return av9Var;
            default:
                av9 av9Var2 = new av9(this.y, this.z, ja3Var, (byte) 1);
                av9Var2.x = obj;
                return av9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.z;
        long j2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT backend_id FROM movies\n        WHERE (\n            metadata_refreshed_at IS NULL\n            OR (release_date IS NULL OR release_date = '' OR release_date > date('now', '-90 days'))\n                AND metadata_refreshed_at < ?\n            OR (release_date IS NOT NULL AND release_date != '' AND release_date <= date('now', '-90 days'))\n                AND metadata_refreshed_at < ?\n        )\n        AND (watch_state != 'DEFAULT' OR user_rating IS NOT NULL OR plays > 0)\n    ");
                try {
                    jjdVarF0.e(1, j2);
                    jjdVarF0.e(2, j);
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
                jjd jjdVarF1 = bjdVar.f0("SELECT backend_id FROM shows WHERE (\n    metadata_refreshed_at IS NULL\n    OR (status IS NULL OR status NOT IN ('ended', 'canceled', 'cancelled')) AND metadata_refreshed_at < ?\n    OR status IN ('ended', 'canceled', 'cancelled') AND metadata_refreshed_at < ?\n) AND (\n    is_in_watchlist = 1\n    OR completed_episodes > 0\n    OR user_rating IS NOT NULL\n    OR backend_id IN (SELECT DISTINCT show_backend_id FROM episodes WHERE is_watched = 1)\n)");
                try {
                    jjdVarF1.e(1, j2);
                    jjdVarF1.e(2, j);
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
