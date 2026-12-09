package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bu4 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bu4(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return ((bu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                bu4 bu4Var = new bu4(this.A, ja3Var, (byte) 0);
                bu4Var.z = obj;
                return bu4Var;
            case 1:
                bu4 bu4Var2 = new bu4(this.A, ja3Var, (byte) 1);
                bu4Var2.z = obj;
                return bu4Var2;
            case 2:
                bu4 bu4Var3 = new bu4(this.A, ja3Var, (byte) 2);
                bu4Var3.z = obj;
                return bu4Var3;
            case 3:
                bu4 bu4Var4 = new bu4(this.A, ja3Var, (byte) 3);
                bu4Var4.z = obj;
                return bu4Var4;
            case 4:
                bu4 bu4Var5 = new bu4(this.A, ja3Var, (byte) 4);
                bu4Var5.z = obj;
                return bu4Var5;
            case 5:
                bu4 bu4Var6 = new bu4(this.A, ja3Var, (byte) 5);
                bu4Var6.z = obj;
                return bu4Var6;
            case 6:
                bu4 bu4Var7 = new bu4(this.A, ja3Var, (byte) 6);
                bu4Var7.z = obj;
                return bu4Var7;
            case 7:
                bu4 bu4Var8 = new bu4(this.A, ja3Var, (byte) 7);
                bu4Var8.z = obj;
                return bu4Var8;
            case 8:
                bu4 bu4Var9 = new bu4(this.A, ja3Var, (byte) 8);
                bu4Var9.z = obj;
                return bu4Var9;
            case 9:
                bu4 bu4Var10 = new bu4(this.A, ja3Var, (byte) 9);
                bu4Var10.z = obj;
                return bu4Var10;
            case 10:
                bu4 bu4Var11 = new bu4(this.A, ja3Var, (byte) 10);
                bu4Var11.z = obj;
                return bu4Var11;
            case 11:
                bu4 bu4Var12 = new bu4(this.A, ja3Var, (byte) 11);
                bu4Var12.z = obj;
                return bu4Var12;
            case 12:
                bu4 bu4Var13 = new bu4(this.A, ja3Var, (byte) 12);
                bu4Var13.z = obj;
                return bu4Var13;
            default:
                bu4 bu4Var14 = new bu4(this.A, ja3Var, (byte) 13);
                bu4Var14.z = obj;
                return bu4Var14;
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
        Throwable th9;
        jjd jjdVar9;
        Throwable th10;
        jjd jjdVar10;
        Throwable th11;
        jjd jjdVar11;
        Throwable th12;
        jjd jjdVar12;
        Throwable th13;
        jjd jjdVar13;
        Throwable th14;
        jjd jjdVar14;
        byte b = this.w;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        UPDATE episodes SET plays = (\n            SELECT COUNT(*) FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND wh.show_backend_id = episodes.show_backend_id\n            AND wh.season_number = episodes.season_number\n            AND wh.episode_number = episodes.episode_number\n            AND wh.provenance = 'SYNCED'\n        )\n        WHERE show_backend_id = ? AND is_watched = 1\n        AND EXISTS (\n            SELECT 1 FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND wh.show_backend_id = episodes.show_backend_id\n            AND wh.season_number = episodes.season_number\n            AND wh.episode_number = episodes.episode_number\n            AND wh.provenance = 'SYNCED'\n        )\n    ");
                    try {
                        jjdVarF0.A(1, str);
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
                    } catch (Throwable th15) {
                        th = th15;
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
                    } catch (Throwable th16) {
                        th = th16;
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
                    jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE episodes SET plays = plays + 1\n        WHERE show_backend_id = ? AND is_watched = 1\n    ");
                    try {
                        jjdVarF1.A(1, str);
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
                    } catch (Throwable th17) {
                        th2 = th17;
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
                    } catch (Throwable th18) {
                        th2 = th18;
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
                    jjd jjdVarF2 = bjdVar3.f0("\n        DELETE FROM movies\n        WHERE backend_id = ?\n        AND watch_state = 'DEFAULT'\n        AND user_rating IS NULL\n        AND NOT EXISTS (SELECT 1 FROM collected_items ci\n                        WHERE ci.backend_id = movies.backend_id AND ci.item_media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi\n                        WHERE fi.backend_id = movies.backend_id AND fi.item_media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM notes n\n                        WHERE n.backend_id = movies.backend_id AND n.media_type = 'MOVIE')\n        AND NOT EXISTS (SELECT 1 FROM hidden_items h\n                        WHERE h.backend_id = movies.backend_id AND h.media_type = 'MOVIE')\n    ");
                    try {
                        jjdVarF2.A(1, str);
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
                    } catch (Throwable th19) {
                        th3 = th19;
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
                    } catch (Throwable th20) {
                        th3 = th20;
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
                    jjd jjdVarF3 = bjdVar4.f0("\n        DELETE FROM shows\n        WHERE backend_id = ?\n        AND \n        is_in_watchlist = 0\n        AND user_rating IS NULL\n        AND last_watched_at IS NULL\n        AND IFNULL(completed_episodes, 0) = 0\n        AND plays = 0\n        AND NOT EXISTS (SELECT 1 FROM collected_items ci\n                        WHERE ci.backend_id = shows.backend_id AND ci.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi\n                        WHERE fi.backend_id = shows.backend_id AND fi.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN seasons fs ON fs.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN episodes fe ON fe.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM notes n\n                        WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n        AND NOT EXISTS (SELECT 1 FROM hidden_items h\n                        WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n        AND NOT EXISTS (SELECT 1 FROM seasons s\n                        WHERE s.show_backend_id = shows.backend_id AND s.user_rating IS NOT NULL)\n        AND NOT EXISTS (SELECT 1 FROM episodes e\n                        WHERE e.show_backend_id = shows.backend_id\n                        AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n\n    ");
                    try {
                        jjdVarF3.A(1, str);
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
                    } catch (Throwable th21) {
                        th4 = th21;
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
                    } catch (Throwable th22) {
                        th4 = th22;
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
                    jjd jjdVarF4 = bjdVar5.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type = 'CREATE_LIST'\n        AND payload LIKE '%' || ? || '%'\n    ");
                    try {
                        jjdVarF4.A(1, str);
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
                    } catch (Throwable th23) {
                        th5 = th23;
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
                    } catch (Throwable th24) {
                        th5 = th24;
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
                    jjd jjdVarF5 = bjdVar6.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type IN ('ADD_LIST_ITEM', 'REMOVE_LIST_ITEM')\n        AND payload LIKE '%\"listLocalId\":\"' || ? || '\"%'\n    ");
                    try {
                        jjdVarF5.A(1, str);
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
                    } catch (Throwable th25) {
                        th6 = th25;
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
                    } catch (Throwable th26) {
                        th6 = th26;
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
                    jjd jjdVarF6 = bjdVar7.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type = 'REORDER_LIST'\n        AND payload LIKE '%\"listLocalId\":\"' || ? || '\"%'\n    ");
                    try {
                        jjdVarF6.A(1, str);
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
                    } catch (Throwable th27) {
                        th7 = th27;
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
                    } catch (Throwable th28) {
                        th7 = th28;
                        jjdVar7.close();
                        throw th7;
                    }
                }
                return lra.l(jjdVar7, ((Number) obj).intValue());
            case 7:
                bjd bjdVar8 = (bjd) this.z;
                boolean z8 = this.y;
                if (!z8) {
                    d26.N(obj);
                    jjd jjdVarF7 = bjdVar8.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type IN ('CREATE_SMART_LIST', 'UPDATE_SMART_LIST', 'DELETE_SMART_LIST')\n        AND payload LIKE '%\"localId\":\"' || ? || '\"%'\n        ");
                    try {
                        jjdVarF7.A(1, str);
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
                    } catch (Throwable th29) {
                        th8 = th29;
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
                    } catch (Throwable th30) {
                        th8 = th30;
                        jjdVar8.close();
                        throw th8;
                    }
                }
                return lra.l(jjdVar8, ((Number) obj).intValue());
            case 8:
                bjd bjdVar9 = (bjd) this.z;
                boolean z9 = this.y;
                if (!z9) {
                    d26.N(obj);
                    jjd jjdVarF8 = bjdVar9.f0("DELETE FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie'");
                    try {
                        jjdVarF8.A(1, str);
                        jjdVarF8.Z();
                        this.z = null;
                        this.x = jjdVarF8;
                        this.y = true;
                        Integer numQ9 = e9e.q(bjdVar9);
                        if (numQ9 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ9;
                        jjdVar9 = jjdVarF8;
                    } catch (Throwable th31) {
                        th9 = th31;
                        jjdVar9 = jjdVarF8;
                        jjdVar9.close();
                        throw th9;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar9 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th32) {
                        th9 = th32;
                        jjdVar9.close();
                        throw th9;
                    }
                }
                return lra.l(jjdVar9, ((Number) obj).intValue());
            case 9:
                bjd bjdVar10 = (bjd) this.z;
                boolean z10 = this.y;
                if (!z10) {
                    d26.N(obj);
                    jjd jjdVarF9 = bjdVar10.f0("DELETE FROM watch_history WHERE show_backend_id = ?");
                    try {
                        jjdVarF9.A(1, str);
                        jjdVarF9.Z();
                        this.z = null;
                        this.x = jjdVarF9;
                        this.y = true;
                        Integer numQ10 = e9e.q(bjdVar10);
                        if (numQ10 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ10;
                        jjdVar10 = jjdVarF9;
                    } catch (Throwable th33) {
                        th10 = th33;
                        jjdVar10 = jjdVarF9;
                        jjdVar10.close();
                        throw th10;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar10 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th34) {
                        th10 = th34;
                        jjdVar10.close();
                        throw th10;
                    }
                }
                return lra.l(jjdVar10, ((Number) obj).intValue());
            case 10:
                bjd bjdVar11 = (bjd) this.z;
                boolean z11 = this.y;
                if (!z11) {
                    d26.N(obj);
                    jjd jjdVarF10 = bjdVar11.f0("DELETE FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie' AND provenance IN ('SYNCED','UNKNOWN')");
                    try {
                        jjdVarF10.A(1, str);
                        jjdVarF10.Z();
                        this.z = null;
                        this.x = jjdVarF10;
                        this.y = true;
                        Integer numQ11 = e9e.q(bjdVar11);
                        if (numQ11 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ11;
                        jjdVar11 = jjdVarF10;
                    } catch (Throwable th35) {
                        th11 = th35;
                        jjdVar11 = jjdVarF10;
                        jjdVar11.close();
                        throw th11;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar11 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th36) {
                        th11 = th36;
                        jjdVar11.close();
                        throw th11;
                    }
                }
                return lra.l(jjdVar11, ((Number) obj).intValue());
            case 11:
                bjd bjdVar12 = (bjd) this.z;
                boolean z12 = this.y;
                if (!z12) {
                    d26.N(obj);
                    jjd jjdVarF11 = bjdVar12.f0("DELETE FROM watch_history WHERE show_backend_id = ? AND provenance IN ('SYNCED','UNKNOWN')");
                    try {
                        jjdVarF11.A(1, str);
                        jjdVarF11.Z();
                        this.z = null;
                        this.x = jjdVarF11;
                        this.y = true;
                        Integer numQ12 = e9e.q(bjdVar12);
                        if (numQ12 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ12;
                        jjdVar12 = jjdVarF11;
                    } catch (Throwable th37) {
                        th12 = th37;
                        jjdVar12 = jjdVarF11;
                        jjdVar12.close();
                        throw th12;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar12 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th38) {
                        th12 = th38;
                        jjdVar12.close();
                        throw th12;
                    }
                }
                return lra.l(jjdVar12, ((Number) obj).intValue());
            case 12:
                bjd bjdVar13 = (bjd) this.z;
                boolean z13 = this.y;
                if (!z13) {
                    d26.N(obj);
                    jjd jjdVarF12 = bjdVar13.f0("\n        UPDATE watch_history\n        SET still_url = (\n            SELECT e.still_url FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n        )\n        WHERE media_type = 'episode'\n        AND still_url IS NULL\n        AND show_backend_id = ?\n        AND season_number IS NOT NULL\n        AND episode_number IS NOT NULL\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n            AND e.still_url IS NOT NULL\n        )\n    ");
                    try {
                        jjdVarF12.A(1, str);
                        jjdVarF12.Z();
                        this.z = null;
                        this.x = jjdVarF12;
                        this.y = true;
                        Integer numQ13 = e9e.q(bjdVar13);
                        if (numQ13 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ13;
                        jjdVar13 = jjdVarF12;
                    } catch (Throwable th39) {
                        th13 = th39;
                        jjdVar13 = jjdVarF12;
                        jjdVar13.close();
                        throw th13;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar13 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th40) {
                        th13 = th40;
                        jjdVar13.close();
                        throw th13;
                    }
                }
                return lra.l(jjdVar13, ((Number) obj).intValue());
            default:
                bjd bjdVar14 = (bjd) this.z;
                boolean z14 = this.y;
                if (!z14) {
                    d26.N(obj);
                    jjd jjdVarF13 = bjdVar14.f0("\n        UPDATE watch_history\n        SET runtime = (\n            SELECT e.runtime FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n        )\n        WHERE media_type = 'episode'\n        AND show_backend_id = ?\n        AND season_number IS NOT NULL\n        AND episode_number IS NOT NULL\n        AND EXISTS (\n            SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = watch_history.show_backend_id\n            AND e.season_number = watch_history.season_number\n            AND e.episode_number = watch_history.episode_number\n            AND e.runtime IS NOT NULL\n            AND e.runtime IS NOT watch_history.runtime\n        )\n    ");
                    try {
                        jjdVarF13.A(1, str);
                        jjdVarF13.Z();
                        this.z = null;
                        this.x = jjdVarF13;
                        this.y = true;
                        Integer numQ14 = e9e.q(bjdVar14);
                        if (numQ14 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ14;
                        jjdVar14 = jjdVarF13;
                    } catch (Throwable th41) {
                        th14 = th41;
                        jjdVar14 = jjdVarF13;
                        jjdVar14.close();
                        throw th14;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar14 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th42) {
                        th14 = th42;
                        jjdVar14.close();
                        throw th14;
                    }
                }
                return lra.l(jjdVar14, ((Number) obj).intValue());
        }
    }
}
