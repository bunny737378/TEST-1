package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qu9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ long B;
    public final /* synthetic */ String C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ Double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu9(Integer num, Double d, String str, long j, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = num;
        this.z = d;
        this.A = str;
        this.B = j;
        this.C = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((qu9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((qu9) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                qu9 qu9Var = new qu9(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                qu9Var.x = obj;
                return qu9Var;
            default:
                qu9 qu9Var2 = new qu9(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                qu9Var2.x = obj;
                return qu9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.B;
        String str = this.A;
        Double d = this.z;
        Integer num = this.y;
        String str2 = this.C;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE movies SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = 1, updated_at = ? WHERE backend_id = ? AND NOT EXISTS (SELECT 1 FROM sync_queue q WHERE q.backend_id = ? AND q.media_type = 'MOVIE' AND q.operation_type IN ('ADD_RATING', 'REMOVE_RATING') AND COALESCE(q.last_error, '') != 'error_wetrakr_refused')");
                try {
                    if (num == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.e(1, num.intValue());
                    }
                    if (d == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.h(d.doubleValue(), 2);
                    }
                    if (str == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str);
                    }
                    jjdVarF0.e(4, j);
                    jjdVarF0.A(5, str2);
                    jjdVarF0.A(6, str2);
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("UPDATE shows SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = 1, updated_at = ? WHERE backend_id = ? AND NOT EXISTS (SELECT 1 FROM sync_queue q WHERE q.backend_id = ? AND q.media_type = 'SHOW' AND q.operation_type IN ('ADD_RATING', 'REMOVE_RATING') AND COALESCE(q.last_error, '') != 'error_wetrakr_refused')");
                try {
                    if (num == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num.intValue());
                    }
                    if (d == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 2);
                    }
                    if (str == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str);
                    }
                    jjdVarF1.e(4, j);
                    jjdVarF1.A(5, str2);
                    jjdVarF1.A(6, str2);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
