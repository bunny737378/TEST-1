package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uu9 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu9(long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = j;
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
        return ((uu9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                uu9 uu9Var = new uu9(this.A, ja3Var, (byte) 0);
                uu9Var.z = obj;
                return uu9Var;
            default:
                uu9 uu9Var2 = new uu9(this.A, ja3Var, (byte) 1);
                uu9Var2.z = obj;
                return uu9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        byte b = this.w;
        long j = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM movies\n        WHERE watch_state = 'DEFAULT'\n        AND user_rating IS NULL\n        AND updated_at < ?\n        AND NOT EXISTS (SELECT 1 FROM collected_items ci\n                        WHERE ci.backend_id = movies.backend_id AND ci.item_media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi\n                        WHERE fi.backend_id = movies.backend_id AND fi.item_media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM notes n\n                        WHERE n.backend_id = movies.backend_id AND n.media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM hidden_items h\n                        WHERE h.backend_id = movies.backend_id AND h.media_type = 'MOVIE')\n    ");
                    try {
                        jjdVarF0.e(1, j);
                        jjdVarF0.Z();
                        this.z = null;
                        this.x = jjdVarF0;
                        this.y = true;
                        Integer numQ = e9e.q(bjdVar);
                        if (numQ == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ;
                        jjdVar = jjdVarF0;
                    } catch (Throwable th3) {
                        th = th3;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) obj).intValue());
            default:
                bjd bjdVar2 = (bjd) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("\n        DELETE FROM shows\n        WHERE updated_at < ?\n        AND \n        is_in_watchlist = 0\n        AND user_rating IS NULL\n        AND last_watched_at IS NULL\n        AND IFNULL(completed_episodes, 0) = 0\n        AND plays = 0\n        AND NOT EXISTS (SELECT 1 FROM collected_items ci\n                        WHERE ci.backend_id = shows.backend_id AND ci.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi\n                        WHERE fi.backend_id = shows.backend_id AND fi.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN seasons fs ON fs.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN episodes fe ON fe.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM notes n\n                        WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n        AND NOT EXISTS (SELECT 1 FROM hidden_items h\n                        WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n        AND NOT EXISTS (SELECT 1 FROM seasons s\n                        WHERE s.show_backend_id = shows.backend_id AND s.user_rating IS NOT NULL)\n        AND NOT EXISTS (SELECT 1 FROM episodes e\n                        WHERE e.show_backend_id = shows.backend_id\n                        AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n\n    ");
                    try {
                        jjdVarF1.e(1, j);
                        jjdVarF1.Z();
                        this.z = null;
                        this.x = jjdVarF1;
                        this.y = true;
                        Integer numQ2 = e9e.q(bjdVar2);
                        if (numQ2 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ2;
                        jjdVar2 = jjdVarF1;
                    } catch (Throwable th5) {
                        th2 = th5;
                        jjdVar2 = jjdVarF1;
                        jjdVar2.close();
                        throw th2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar2 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th6) {
                        th2 = th6;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
        }
    }
}
