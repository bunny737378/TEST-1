package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kv9 extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public final /* synthetic */ String E;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kv9(String str, Integer num, Integer num2, String str2, String str3, long j, String str4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = num;
        this.A = num2;
        this.B = str2;
        this.C = str3;
        this.D = j;
        this.E = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((kv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((kv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                kv9 kv9Var = new kv9(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 0);
                kv9Var.x = obj;
                return kv9Var;
            default:
                kv9 kv9Var2 = new kv9(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var, (byte) 1);
                kv9Var2.x = obj;
                return kv9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.E;
        long j = this.D;
        String str2 = this.C;
        String str3 = this.B;
        Integer num = this.A;
        Integer num2 = this.z;
        String str4 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE movies SET\n        title = CASE WHEN title = '' THEN ? ELSE title END,\n        year = COALESCE(?, year),\n        tmdb_id = COALESCE(?, tmdb_id),\n        imdb_id = COALESCE(?, imdb_id),\n        watch_state = 'WATCHED',\n        watched_at = ?,\n        updated_at = ?\n        WHERE backend_id = ?");
                try {
                    jjdVarF0.A(1, str4);
                    if (num2 == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.e(2, num2.intValue());
                    }
                    if (num == 0) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.e(3, num.intValue());
                    }
                    if (str3 == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.A(4, str3);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(5);
                    } else {
                        jjdVarF0.A(5, str2);
                    }
                    jjdVarF0.e(6, j);
                    jjdVarF0.A(7, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE movies SET\n        title = CASE WHEN title = '' THEN ? ELSE title END,\n        year = COALESCE(?, year),\n        tmdb_id = COALESCE(?, tmdb_id),\n        imdb_id = COALESCE(?, imdb_id),\n        watch_state = CASE WHEN watch_state = 'DEFAULT' THEN 'WATCHLIST' ELSE watch_state END,\n        watchlisted_at = ?,\n        watchlist_remote_confirmed = 1,\n        updated_at = ?\n        WHERE backend_id = ?");
                try {
                    jjdVarF1.A(1, str4);
                    if (num2 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num2.intValue());
                    }
                    if (num == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num.intValue());
                    }
                    if (str3 == 0) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str3);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.A(5, str2);
                    }
                    jjdVarF1.e(6, j);
                    jjdVarF1.A(7, str);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
