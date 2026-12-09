package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class db8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db8(ja3 ja3Var, byte b) {
        super(2, ja3Var);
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
            case 6:
                break;
        }
        return ((db8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                db8 db8Var = new db8(2, ja3Var, (byte) 0);
                db8Var.z = obj;
                return db8Var;
            case 1:
                db8 db8Var2 = new db8(2, ja3Var, (byte) 1);
                db8Var2.z = obj;
                return db8Var2;
            case 2:
                db8 db8Var3 = new db8(2, ja3Var, (byte) 2);
                db8Var3.z = obj;
                return db8Var3;
            case 3:
                db8 db8Var4 = new db8(2, ja3Var, (byte) 3);
                db8Var4.z = obj;
                return db8Var4;
            case 4:
                db8 db8Var5 = new db8(2, ja3Var, (byte) 4);
                db8Var5.z = obj;
                return db8Var5;
            case 5:
                db8 db8Var6 = new db8(2, ja3Var, (byte) 5);
                db8Var6.z = obj;
                return db8Var6;
            case 6:
                db8 db8Var7 = new db8(2, ja3Var, (byte) 6);
                db8Var7.z = obj;
                return db8Var7;
            default:
                db8 db8Var8 = new db8(2, ja3Var, (byte) 7);
                db8Var8.z = obj;
                return db8Var8;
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
        Throwable th8;
        jjd jjdVar8;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        UPDATE local_list_items SET runtime = (\n            SELECT m.runtime FROM movies m WHERE m.backend_id = local_list_items.backend_id\n        )\n        WHERE media_type = 'MOVIE' AND runtime IS NULL AND EXISTS (\n            SELECT 1 FROM movies m WHERE m.backend_id = local_list_items.backend_id AND m.runtime > 0\n        )\n    ");
                    try {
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
                    } catch (Throwable th9) {
                        th = th9;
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
                    } catch (Throwable th10) {
                        th = th10;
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
                    jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE local_list_items SET poster_url = (\n            SELECT mc.poster_url FROM media_cache mc\n            WHERE mc.backend_id = local_list_items.backend_id AND mc.media_type = local_list_items.media_type\n        )\n        WHERE media_type IN ('MOVIE', 'SHOW') AND EXISTS (\n            SELECT 1 FROM media_cache mc\n            WHERE mc.backend_id = local_list_items.backend_id AND mc.media_type = local_list_items.media_type\n              AND mc.poster_url IS NOT NULL AND mc.poster_url != ''\n              AND mc.poster_url IS NOT local_list_items.poster_url\n        )\n    ");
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
                    } catch (Throwable th11) {
                        th2 = th11;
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
                    } catch (Throwable th12) {
                        th2 = th12;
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
                    jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE shows SET last_watched_at = (\n            SELECT \n    COALESCE(\n        MAX(CASE WHEN watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%' THEN watched_at END),\n        CASE WHEN COUNT(*) > 0 THEN 'unknown' END\n    )\n\n            FROM episodes\n            WHERE show_backend_id = shows.backend_id AND is_watched = 1\n        )\n        WHERE last_watched_at IS NULL\n        AND EXISTS (SELECT 1 FROM episodes e\n                    WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1)\n    ");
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
                    } catch (Throwable th13) {
                        th3 = th13;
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
                    } catch (Throwable th14) {
                        th3 = th14;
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
                    jjd jjdVarF3 = bjdVar4.f0("DELETE FROM sync_queue WHERE operation_type = 'REORDER_FAVOURITES'");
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
                    } catch (Throwable th15) {
                        th4 = th15;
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
                    } catch (Throwable th16) {
                        th4 = th16;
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
                    jjd jjdVarF4 = bjdVar5.f0("\n        DELETE FROM watch_history\n        WHERE provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND (\n            (media_type = 'movie' AND EXISTS (\n                SELECT 1 FROM watch_history s\n                WHERE s.provenance IN ('SYNCED','UNKNOWN')\n                AND s.media_type = 'movie'\n                AND s.media_backend_id = watch_history.media_backend_id\n                AND (\n                    substr(s.watched_at, 1, 16) = substr(watch_history.watched_at, 1, 16)\n                    OR (length(watch_history.watched_at) = 10\n                        AND substr(s.watched_at, 1, 10) = watch_history.watched_at)\n                )\n            ))\n            OR (media_type = 'episode' AND EXISTS (\n                SELECT 1 FROM watch_history s\n                WHERE s.provenance IN ('SYNCED','UNKNOWN')\n                AND s.media_type = 'episode'\n                AND s.show_backend_id = watch_history.show_backend_id\n                AND s.season_number = watch_history.season_number\n                AND s.episode_number = watch_history.episode_number\n                AND (\n                    substr(s.watched_at, 1, 16) = substr(watch_history.watched_at, 1, 16)\n                    OR (length(watch_history.watched_at) = 10\n                        AND substr(s.watched_at, 1, 10) = watch_history.watched_at)\n                )\n            ))\n            OR (media_type = 'episode' AND season_number = 1 AND episode_number = 1 AND EXISTS (\n                SELECT 1 FROM watch_history s\n                WHERE s.provenance IN ('SYNCED','UNKNOWN')\n                AND s.media_type = 'movie'\n                AND s.media_backend_id = watch_history.show_backend_id\n                AND (\n                    substr(s.watched_at, 1, 16) = substr(watch_history.watched_at, 1, 16)\n                    OR (length(watch_history.watched_at) = 10\n                        AND substr(s.watched_at, 1, 10) = watch_history.watched_at)\n                )\n            ))\n        )\n    ");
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
                    } catch (Throwable th17) {
                        th5 = th17;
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
                    } catch (Throwable th18) {
                        th5 = th18;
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
                    jjd jjdVarF5 = bjdVar6.f0("\n        UPDATE watch_history\n        SET media_title = (\n            SELECT e.title FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n        )\n        WHERE media_type = 'episode'\n        AND media_title IS NULL\n        AND show_backend_id IS NOT NULL\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n            AND e.title IS NOT NULL AND e.title != ''\n        )\n    ");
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
                    } catch (Throwable th19) {
                        th6 = th19;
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
                    } catch (Throwable th20) {
                        th6 = th20;
                        jjdVar6.close();
                        throw th6;
                    }
                }
                return lra.l(jjdVar6, ((Number) obj).intValue());
            case 6:
                bjd bjdVar7 = (bjd) this.z;
                boolean z7 = this.y;
                if (!z7) {
                    d26.N(obj);
                    jjd jjdVarF6 = bjdVar7.f0("\n        UPDATE watch_history\n        SET media_title = (SELECT m.title FROM movies m WHERE m.backend_id = watch_history.media_backend_id),\n            media_year = COALESCE(media_year,\n                (SELECT m.year FROM movies m WHERE m.backend_id = watch_history.media_backend_id))\n        WHERE media_type = 'movie'\n        AND media_title IS NULL\n        AND EXISTS (\n            SELECT 1 FROM movies m WHERE m.backend_id = watch_history.media_backend_id AND m.title != ''\n        )\n    ");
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
                    } catch (Throwable th21) {
                        th7 = th21;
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
                    } catch (Throwable th22) {
                        th7 = th22;
                        jjdVar7.close();
                        throw th7;
                    }
                }
                return lra.l(jjdVar7, ((Number) obj).intValue());
            default:
                bjd bjdVar8 = (bjd) this.z;
                boolean z8 = this.y;
                if (!z8) {
                    d26.N(obj);
                    jjd jjdVarF7 = bjdVar8.f0("\n        UPDATE watch_history\n        SET show_title = (SELECT s.title FROM shows s WHERE s.backend_id = watch_history.show_backend_id),\n            show_tmdb_id = COALESCE(show_tmdb_id,\n                (SELECT s.tmdb_id FROM shows s WHERE s.backend_id = watch_history.show_backend_id))\n        WHERE media_type = 'episode'\n        AND show_title IS NULL\n        AND EXISTS (\n            SELECT 1 FROM shows s WHERE s.backend_id = watch_history.show_backend_id AND s.title != ''\n        )\n    ");
                    try {
                        jjdVarF7.Z();
                        this.z = null;
                        this.x = jjdVarF7;
                        this.y = true;
                        Integer numQ8 = e9e.q(bjdVar8);
                        if (numQ8 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ8;
                        jjdVar8 = jjdVarF7;
                    } catch (Throwable th23) {
                        th8 = th23;
                        jjdVar8 = jjdVarF7;
                        jjdVar8.close();
                        throw th8;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar8 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th24) {
                        th8 = th24;
                        jjdVar8.close();
                        throw th8;
                    }
                }
                return lra.l(jjdVar8, ((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db8(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
