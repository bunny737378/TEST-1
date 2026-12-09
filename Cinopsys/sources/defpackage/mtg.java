package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mtg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtg(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((mtg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                mtg mtgVar = new mtg(2, ja3Var, (byte) 0);
                mtgVar.z = obj;
                return mtgVar;
            case 1:
                mtg mtgVar2 = new mtg(2, ja3Var, (byte) 1);
                mtgVar2.z = obj;
                return mtgVar2;
            case 2:
                mtg mtgVar3 = new mtg(2, ja3Var, (byte) 2);
                mtgVar3.z = obj;
                return mtgVar3;
            case 3:
                mtg mtgVar4 = new mtg(2, ja3Var, (byte) 3);
                mtgVar4.z = obj;
                return mtgVar4;
            case 4:
                mtg mtgVar5 = new mtg(2, ja3Var, (byte) 4);
                mtgVar5.z = obj;
                return mtgVar5;
            case 5:
                mtg mtgVar6 = new mtg(2, ja3Var, (byte) 5);
                mtgVar6.z = obj;
                return mtgVar6;
            default:
                mtg mtgVar7 = new mtg(2, ja3Var, (byte) 6);
                mtgVar7.z = obj;
                return mtgVar7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        Throwable th3;
        jjd jjdVar3;
        Throwable th4;
        jjd jjdVar4;
        Throwable th5;
        jjd jjdVar5;
        Throwable th6;
        jjd jjdVar6;
        Throwable th7;
        jjd jjdVar7;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("DELETE FROM sync_queue WHERE retry_count > ?");
                    try {
                        jjdVarF0.e(1, 20L);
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
                    } catch (Throwable th8) {
                        th = th8;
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
                    } catch (Throwable th9) {
                        th = th9;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) obj).intValue());
            case 1:
                bjd bjdVar2 = (bjd) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE watch_history\n        SET runtime = (\n            SELECT m.runtime FROM movies m WHERE m.backend_id = watch_history.media_backend_id\n        )\n        WHERE media_type = 'movie'\n        AND runtime IS NULL\n        AND EXISTS (\n            SELECT 1 FROM movies m\n            WHERE m.backend_id = watch_history.media_backend_id AND m.runtime IS NOT NULL\n        )\n        AND NOT EXISTS (\n            SELECT 1 FROM shows s\n            WHERE s.backend_id = watch_history.media_backend_id AND s.anime_type = 'movie'\n        )\n    ");
                    try {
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
                    } catch (Throwable th10) {
                        th2 = th10;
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
                    } catch (Throwable th11) {
                        th2 = th11;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
            case 2:
                bjd bjdVar3 = (bjd) this.z;
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF2 = bjdVar3.f0("\n        DELETE FROM watch_history\n        WHERE provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND (\n            (media_type = 'movie' AND EXISTS (\n                SELECT 1 FROM watch_history wh2\n                WHERE wh2.provenance IN ('SYNCED','UNKNOWN')\n                AND wh2.media_type = 'movie'\n                AND wh2.media_backend_id = watch_history.media_backend_id\n                AND (\n                    (substr(wh2.watched_at, 1, 16) = substr(watch_history.watched_at, 1, 16) OR (length(watch_history.watched_at) > 10 AND length(wh2.watched_at) > 10 AND abs(strftime('%s', substr(wh2.watched_at, 1, 16)) - strftime('%s', substr(watch_history.watched_at, 1, 16))) <= 60))\n                    OR (length(watch_history.watched_at) = 10\n                        AND substr(wh2.watched_at, 1, 10) = watch_history.watched_at)\n                )\n            ))\n            OR (media_type = 'episode' AND EXISTS (\n                SELECT 1 FROM watch_history wh2\n                WHERE wh2.provenance IN ('SYNCED','UNKNOWN')\n                AND wh2.media_type = 'episode'\n                AND wh2.show_backend_id = watch_history.show_backend_id\n                AND wh2.season_number = watch_history.season_number\n                AND wh2.episode_number = watch_history.episode_number\n                AND (\n                    (substr(wh2.watched_at, 1, 16) = substr(watch_history.watched_at, 1, 16) OR (length(watch_history.watched_at) > 10 AND length(wh2.watched_at) > 10 AND abs(strftime('%s', substr(wh2.watched_at, 1, 16)) - strftime('%s', substr(watch_history.watched_at, 1, 16))) <= 60))\n                    OR (length(watch_history.watched_at) = 10\n                        AND substr(wh2.watched_at, 1, 10) = watch_history.watched_at)\n                )\n            ))\n        )\n        AND NOT EXISTS (\n            SELECT 1 FROM sync_queue q\n            WHERE q.operation_type = 'ADD_HISTORY'\n            AND q.watched_at = watch_history.watched_at\n            AND (\n                (watch_history.media_type = 'movie'\n                    AND q.media_type = 'MOVIE'\n                    AND q.backend_id = watch_history.media_backend_id)\n                OR (watch_history.media_type = 'episode'\n                    AND q.media_type = 'EPISODE'\n                    AND q.backend_id = watch_history.show_backend_id\n                    AND q.season_number IS watch_history.season_number\n                    AND q.episode_number IS watch_history.episode_number)\n            )\n        )\n    ");
                    try {
                        jjdVarF2.Z();
                        this.z = null;
                        this.x = jjdVarF2;
                        this.y = true;
                        Integer numQ3 = e9e.q(bjdVar3);
                        if (numQ3 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ3;
                        jjdVar3 = jjdVarF2;
                    } catch (Throwable th12) {
                        th3 = th12;
                        jjdVar3 = jjdVarF2;
                        jjdVar3.close();
                        throw th3;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar3 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th13) {
                        th3 = th13;
                        jjdVar3.close();
                        throw th3;
                    }
                }
                return lra.l(jjdVar3, ((Number) obj).intValue());
            case 3:
                bjd bjdVar4 = (bjd) this.z;
                boolean z4 = this.y;
                if (!z4) {
                    d26.N(obj);
                    jjd jjdVarF3 = bjdVar4.f0("DELETE FROM watch_history WHERE \n    provenance = 'UNBOUND' AND kind = 'PLAY'\n    AND (\n        (media_type = 'episode' AND (\n            SELECT COUNT(DISTINCT CASE WHEN l.watched_at = 'unknown' OR l.watched_at LIKE '1970-01-01%' OR length(l.watched_at) = 10 THEN l.backend_history_id ELSE substr(l.watched_at, 1, 16) END) FROM watch_history l\n            WHERE l.media_type = 'episode'\n            AND l.show_backend_id = watch_history.show_backend_id\n            AND l.season_number = watch_history.season_number\n            AND l.episode_number = watch_history.episode_number\n            AND l.provenance IN ('LOCAL','UNBOUND','RESTORED')\n        ) <= (\n            SELECT COUNT(DISTINCT CASE WHEN r.watched_at = 'unknown' OR r.watched_at LIKE '1970-01-01%' THEN r.backend_history_id ELSE substr(r.watched_at, 1, 16) END) FROM watch_history r\n            WHERE r.media_type = 'episode'\n            AND r.show_backend_id = watch_history.show_backend_id\n            AND r.season_number = watch_history.season_number\n            AND r.episode_number = watch_history.episode_number\n            AND r.provenance = 'SYNCED'\n        ))\n        OR (media_type = 'movie' AND (\n            SELECT COUNT(DISTINCT CASE WHEN l.watched_at = 'unknown' OR l.watched_at LIKE '1970-01-01%' OR length(l.watched_at) = 10 THEN l.backend_history_id ELSE substr(l.watched_at, 1, 16) END) FROM watch_history l\n            WHERE l.media_type = 'movie'\n            AND l.media_backend_id = watch_history.media_backend_id\n            AND l.provenance IN ('LOCAL','UNBOUND','RESTORED')\n        ) <= (\n            SELECT COUNT(DISTINCT CASE WHEN r.watched_at = 'unknown' OR r.watched_at LIKE '1970-01-01%' THEN r.backend_history_id ELSE substr(r.watched_at, 1, 16) END) FROM watch_history r\n            WHERE r.media_type = 'movie'\n            AND r.media_backend_id = watch_history.media_backend_id\n            AND r.provenance = 'SYNCED'\n        ))\n    )\n\n        AND NOT EXISTS (\n            SELECT 1 FROM sync_queue q\n            WHERE q.operation_type = 'ADD_HISTORY'\n            AND (\n                q.watched_at = watch_history.watched_at\n                OR (length(watch_history.watched_at) = 10\n                    AND substr(q.watched_at, 1, 10) = watch_history.watched_at)\n            )\n            AND (\n                (watch_history.media_type = 'movie'\n                    AND q.media_type = 'MOVIE'\n                    AND q.backend_id = watch_history.media_backend_id)\n                OR (watch_history.media_type = 'episode'\n                    AND q.media_type = 'EPISODE'\n                    AND q.backend_id = watch_history.show_backend_id\n                    AND q.season_number IS watch_history.season_number\n                    AND q.episode_number IS watch_history.episode_number)\n            )\n        )\n    ");
                    try {
                        jjdVarF3.Z();
                        this.z = null;
                        this.x = jjdVarF3;
                        this.y = true;
                        Integer numQ4 = e9e.q(bjdVar4);
                        if (numQ4 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ4;
                        jjdVar4 = jjdVarF3;
                    } catch (Throwable th14) {
                        th4 = th14;
                        jjdVar4 = jjdVarF3;
                        jjdVar4.close();
                        throw th4;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar4 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th15) {
                        th4 = th15;
                        jjdVar4.close();
                        throw th4;
                    }
                }
                return lra.l(jjdVar4, ((Number) obj).intValue());
            case 4:
                bjd bjdVar5 = (bjd) this.z;
                boolean z5 = this.y;
                if (!z5) {
                    d26.N(obj);
                    jjd jjdVarF4 = bjdVar5.f0("DELETE FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND substr(backend_history_id, 1, 8) IN ('local_u_', 'local_r_') AND EXISTS (SELECT 1 FROM watch_history s WHERE s.backend_history_id = substr(watch_history.backend_history_id, 9) AND s.provenance IN ('SYNCED','UNKNOWN'))");
                    try {
                        jjdVarF4.Z();
                        this.z = null;
                        this.x = jjdVarF4;
                        this.y = true;
                        Integer numQ5 = e9e.q(bjdVar5);
                        if (numQ5 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ5;
                        jjdVar5 = jjdVarF4;
                    } catch (Throwable th16) {
                        th5 = th16;
                        jjdVar5 = jjdVarF4;
                        jjdVar5.close();
                        throw th5;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar5 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th17) {
                        th5 = th17;
                        jjdVar5.close();
                        throw th5;
                    }
                }
                return lra.l(jjdVar5, ((Number) obj).intValue());
            case 5:
                bjd bjdVar6 = (bjd) this.z;
                boolean z6 = this.y;
                if (!z6) {
                    d26.N(obj);
                    jjd jjdVarF5 = bjdVar6.f0("\n        UPDATE watch_history\n        SET still_url = (\n            SELECT e.still_url FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n        )\n        WHERE media_type = 'episode'\n        AND still_url IS NULL\n        AND show_backend_id IS NOT NULL\n        AND season_number IS NOT NULL\n        AND episode_number IS NOT NULL\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n            AND e.still_url IS NOT NULL\n        )\n    ");
                    try {
                        jjdVarF5.Z();
                        this.z = null;
                        this.x = jjdVarF5;
                        this.y = true;
                        Integer numQ6 = e9e.q(bjdVar6);
                        if (numQ6 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ6;
                        jjdVar6 = jjdVarF5;
                    } catch (Throwable th18) {
                        th6 = th18;
                        jjdVar6 = jjdVarF5;
                        jjdVar6.close();
                        throw th6;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar6 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th19) {
                        th6 = th19;
                        jjdVar6.close();
                        throw th6;
                    }
                }
                return lra.l(jjdVar6, ((Number) obj).intValue());
            default:
                bjd bjdVar7 = (bjd) this.z;
                boolean z7 = this.y;
                if (!z7) {
                    d26.N(obj);
                    jjd jjdVarF6 = bjdVar7.f0("\n        UPDATE watch_history\n        SET runtime = (\n            SELECT e.runtime FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n        )\n        WHERE media_type = 'episode'\n        AND season_number IS NOT NULL\n        AND episode_number IS NOT NULL\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n            AND e.runtime IS NOT NULL\n            AND e.runtime IS NOT watch_history.runtime\n        )\n    ");
                    try {
                        jjdVarF6.Z();
                        this.z = null;
                        this.x = jjdVarF6;
                        this.y = true;
                        Integer numQ7 = e9e.q(bjdVar7);
                        if (numQ7 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ7;
                        jjdVar7 = jjdVarF6;
                    } catch (Throwable th20) {
                        th7 = th20;
                        jjdVar7 = jjdVarF6;
                        jjdVar7.close();
                        throw th7;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar7 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th21) {
                        th7 = th21;
                        jjdVar7.close();
                        throw th7;
                    }
                }
                return lra.l(jjdVar7, ((Number) obj).intValue());
        }
    }
}
