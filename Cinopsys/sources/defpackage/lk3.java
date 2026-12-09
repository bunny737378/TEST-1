package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lk3 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ qk3 y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk3(qk3 qk3Var, wh9 wh9Var, int i, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qk3Var;
        this.z = wh9Var;
        this.A = i;
        this.B = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lk3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                ((lk3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 2:
                ((lk3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 3:
                return ((lk3) v(ja3Var, bjdVar)).x(woiVar);
            case 4:
                return ((lk3) v(ja3Var, bjdVar)).x(woiVar);
            default:
                return ((lk3) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lk3 lk3Var = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                lk3Var.x = obj;
                return lk3Var;
            case 1:
                lk3 lk3Var2 = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                lk3Var2.x = obj;
                return lk3Var2;
            case 2:
                lk3 lk3Var3 = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
                lk3Var3.x = obj;
                return lk3Var3;
            case 3:
                lk3 lk3Var4 = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 3);
                lk3Var4.x = obj;
                return lk3Var4;
            case 4:
                lk3 lk3Var5 = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 4);
                lk3Var5.x = obj;
                return lk3Var5;
            default:
                lk3 lk3Var6 = new lk3(this.y, this.z, this.A, this.B, ja3Var, (byte) 5);
                lk3Var6.x = obj;
                return lk3Var6;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        rk3 rk3Var;
        rk3 rk3Var2;
        rk3 rk3Var3;
        byte b = this.w;
        qk3 qk3Var = this.y;
        woi woiVar = woi.a;
        String str = this.B;
        int i = this.A;
        wh9 wh9Var = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id IN (?, '') AND custom_poster_url IS NULL AND custom_backdrop_url IS NULL");
                try {
                    jjdVarF0.A(1, hi2.j(wh9Var));
                    jjdVarF0.e(2, i);
                    jjdVarF0.A(3, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("DELETE FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ? AND custom_poster_url IS NULL AND custom_backdrop_url IS NULL");
                try {
                    jjdVarF1.A(1, hi2.j(wh9Var));
                    jjdVarF1.e(2, i);
                    jjdVarF1.A(3, str);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("DELETE FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ?");
                try {
                    hi2 hi2Var = qk3Var.c;
                    jjdVarF2.A(1, hi2.j(wh9Var));
                    jjdVarF2.e(2, i);
                    jjdVarF2.A(3, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("SELECT * FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ? LIMIT 1");
                try {
                    jjdVarF3.A(1, hi2.j(wh9Var));
                    jjdVarF3.e(2, i);
                    jjdVarF3.A(3, str);
                    int iP = dtk.p(jjdVarF3, "id");
                    int iP2 = dtk.p(jjdVarF3, "media_type");
                    int iP3 = dtk.p(jjdVarF3, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF3, "entity_backend_id");
                    int iP5 = dtk.p(jjdVarF3, "custom_poster_url");
                    int iP6 = dtk.p(jjdVarF3, "custom_backdrop_url");
                    int iP7 = dtk.p(jjdVarF3, "updated_at");
                    if (jjdVarF3.Z()) {
                        rk3Var = new rk3(jjdVarF3.getLong(iP), hi2.o(jjdVarF3.L(iP2)), (int) jjdVarF3.getLong(iP3), jjdVarF3.L(iP4), jjdVarF3.isNull(iP5) ? null : jjdVarF3.L(iP5), jjdVarF3.isNull(iP6) ? null : jjdVarF3.L(iP6), jjdVarF3.getLong(iP7));
                    } else {
                        rk3Var = null;
                    }
                    return rk3Var;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                d26.N(obj);
                jjd jjdVarF4 = bjdVar.f0("SELECT * FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id IN (?, '') ORDER BY entity_backend_id DESC LIMIT 1");
                try {
                    jjdVarF4.A(1, wh9Var.name());
                    jjdVarF4.e(2, i);
                    jjdVarF4.A(3, str);
                    int iP8 = dtk.p(jjdVarF4, "id");
                    int iP9 = dtk.p(jjdVarF4, "media_type");
                    int iP10 = dtk.p(jjdVarF4, "tmdb_id");
                    int iP11 = dtk.p(jjdVarF4, "entity_backend_id");
                    int iP12 = dtk.p(jjdVarF4, "custom_poster_url");
                    int iP13 = dtk.p(jjdVarF4, "custom_backdrop_url");
                    int iP14 = dtk.p(jjdVarF4, "updated_at");
                    if (jjdVarF4.Z()) {
                        rk3Var2 = new rk3(jjdVarF4.getLong(iP8), hi2.o(jjdVarF4.L(iP9)), (int) jjdVarF4.getLong(iP10), jjdVarF4.L(iP11), jjdVarF4.isNull(iP12) ? null : jjdVarF4.L(iP12), jjdVarF4.isNull(iP13) ? null : jjdVarF4.L(iP13), jjdVarF4.getLong(iP14));
                    } else {
                        rk3Var2 = null;
                    }
                    return rk3Var2;
                } finally {
                    jjdVarF4.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF5 = bjdVar.f0("SELECT * FROM custom_media_images WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id IN (?, '') ORDER BY entity_backend_id DESC LIMIT 1");
                try {
                    hi2 hi2Var2 = qk3Var.c;
                    jjdVarF5.A(1, hi2.j(wh9Var));
                    jjdVarF5.e(2, i);
                    jjdVarF5.A(3, str);
                    int iP15 = dtk.p(jjdVarF5, "id");
                    int iP16 = dtk.p(jjdVarF5, "media_type");
                    int iP17 = dtk.p(jjdVarF5, "tmdb_id");
                    int iP18 = dtk.p(jjdVarF5, "entity_backend_id");
                    int iP19 = dtk.p(jjdVarF5, "custom_poster_url");
                    int iP20 = dtk.p(jjdVarF5, "custom_backdrop_url");
                    int iP21 = dtk.p(jjdVarF5, "updated_at");
                    if (jjdVarF5.Z()) {
                        rk3Var3 = new rk3(jjdVarF5.getLong(iP15), hi2.o(jjdVarF5.L(iP16)), (int) jjdVarF5.getLong(iP17), jjdVarF5.L(iP18), jjdVarF5.isNull(iP19) ? null : jjdVarF5.L(iP19), jjdVarF5.isNull(iP20) ? null : jjdVarF5.L(iP20), jjdVarF5.getLong(iP21));
                    } else {
                        rk3Var3 = null;
                    }
                    return rk3Var3;
                } finally {
                    jjdVarF5.close();
                }
        }
    }
}
