package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zse extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public Object F;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zse(String str, Integer num, String str2, Integer num2, boolean z, String str3, long j, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.B = num;
        this.D = str2;
        this.C = num2;
        this.x = z;
        this.E = str3;
        this.z = j;
        this.F = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((zse) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((zse) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                zse zseVar = new zse(this.A, this.B, this.D, this.C, this.x, this.E, this.z, (String) this.F, ja3Var);
                zseVar.y = obj;
                return zseVar;
            default:
                zse zseVar2 = new zse(this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
                zseVar2.y = obj;
                return zseVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        jjd jjdVar;
        Object objQ;
        byte b = this.w;
        String str = this.E;
        String str2 = this.A;
        long j = this.z;
        Integer num = this.B;
        Integer num2 = this.C;
        String str3 = this.D;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            title = CASE WHEN title = '' THEN ? ELSE title END,\n            year = COALESCE(?, year),\n            first_aired = COALESCE(?, first_aired),\n            aired_episodes = COALESCE(?, aired_episodes),\n            is_in_watchlist = ?,\n            watchlisted_at = ?,\n            watchlist_remote_confirmed = 1,\n            updated_at = ?\n        WHERE backend_id = ?\n    ");
                try {
                    jjdVarF0.A(1, str2);
                    if (num == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.e(2, num.intValue());
                    }
                    if (str3 == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str3);
                    }
                    if (num2 == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.e(4, num2.intValue());
                    }
                    jjdVarF0.e(5, this.x ? 1L : 0L);
                    if (str == null) {
                        jjdVarF0.j(6);
                    } else {
                        jjdVarF0.A(6, str);
                    }
                    jjdVarF0.e(7, j);
                    jjdVarF0.A(8, (String) this.F);
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("UPDATE watch_history SET pushed_at = ? WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'episode' AND show_backend_id = ? AND (? IS NULL OR season_number = ?) AND (? IS NULL OR episode_number = ?) AND (? IS NULL OR substr(watched_at, 1, 16) = substr(?, 1, 16) OR (length(watched_at) = 10 AND watched_at = ?))");
                    try {
                        jjdVarF1.e(1, j);
                        jjdVarF1.A(2, str2);
                        if (num == null) {
                            jjdVarF1.j(3);
                        } else {
                            jjdVarF1.e(3, num.intValue());
                        }
                        if (num == null) {
                            jjdVarF1.j(4);
                        } else {
                            jjdVarF1.e(4, num.intValue());
                        }
                        if (num2 == null) {
                            jjdVarF1.j(5);
                        } else {
                            jjdVarF1.e(5, num2.intValue());
                        }
                        if (num2 == null) {
                            jjdVarF1.j(6);
                        } else {
                            jjdVarF1.e(6, num2.intValue());
                        }
                        if (str3 == null) {
                            jjdVarF1.j(7);
                        } else {
                            jjdVarF1.A(7, str3);
                        }
                        if (str3 == null) {
                            jjdVarF1.j(8);
                        } else {
                            jjdVarF1.A(8, str3);
                        }
                        if (str == null) {
                            jjdVarF1.j(9);
                        } else {
                            jjdVarF1.A(9, str);
                        }
                        jjdVarF1.Z();
                        this.y = null;
                        this.F = jjdVarF1;
                        this.x = true;
                        objQ = e9e.q(bjdVar2);
                        jc3 jc3Var = jc3.q;
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF1;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF1;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.F;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zse(long j, String str, Integer num, Integer num2, String str2, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = j;
        this.A = str;
        this.B = num;
        this.C = num2;
        this.D = str2;
        this.E = str3;
    }
}
