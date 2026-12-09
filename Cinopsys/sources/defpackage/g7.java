package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class g7 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 0;
    public String x;
    public String y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g7(int i, int i2, ja3 ja3Var, Integer num, String str, String str2, String str3) {
        super(2, ja3Var);
        this.x = str;
        this.y = str2;
        this.D = num;
        this.A = i;
        this.z = i2;
        this.C = str3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((g7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((g7) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        switch (b) {
            case 0:
                String str = this.x;
                String str2 = this.y;
                byte b2 = this.z;
                g7 g7Var = new g7(this.A, b2, ja3Var, (Integer) obj2, str, str2, (String) obj3);
                g7Var.B = obj;
                return g7Var;
            default:
                return new g7((w44) obj3, (y9h) obj2, this.A, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        String str;
        String str2;
        Object objM0;
        Object obj2;
        Collection collection;
        byte b = this.w;
        Object obj3 = this.D;
        Object obj4 = this.C;
        switch (b) {
            case 0:
                Integer num = (Integer) obj3;
                String str3 = this.y;
                bjd bjdVar = (bjd) this.B;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM (\n            SELECT c.person_id \n        FROM credits c\n        INNER JOIN movies m ON c.tmdb_id = m.tmdb_id AND c.media_type = 'movie'\n        WHERE c.credit_type = ? AND (? IS NULL OR c.job = ?)\n        AND (? IS NULL OR c.display_order < ?)\n        AND c.person_id != 0 AND m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     GROUP BY c.person_id\n            HAVING COUNT(DISTINCT c.tmdb_id) = ? AND SUM(CASE WHEN m.backend_id = ? THEN 1 ELSE 0 END) > 0\n        )\n    ");
                try {
                    jjdVarF0.A(1, this.x);
                    if (str3 == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str3);
                    }
                    if (str3 == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str3);
                    }
                    if (num == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.e(4, num.intValue());
                    }
                    if (num == null) {
                        jjdVarF0.j(5);
                    } else {
                        jjdVarF0.e(5, num.intValue());
                    }
                    jjdVarF0.e(6, this.A);
                    jjdVarF0.e(7, this.z);
                    jjdVarF0.A(8, (String) obj4);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                w44 w44Var = (w44) obj4;
                byte b2 = this.z;
                int i = this.A;
                jc3 jc3Var = jc3.q;
                if (b2 != 0) {
                    if (b2 == 1) {
                        String str4 = this.y;
                        String str5 = this.x;
                        d26.N(obj);
                        str2 = str4;
                        str = str5;
                        objM0 = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        collection = (Collection) this.B;
                        d26.N(obj);
                        obj2 = obj;
                    }
                    return ql2.n1(ql2.f1(collection, (Iterable) obj2), new s7(new pk5((byte) 26), (byte) 5));
                }
                d26.N(obj);
                w44Var.getClass();
                k3b k3bVarL = w44.l((y9h) obj3);
                str = (String) k3bVarL.q;
                str2 = (String) k3bVarL.t;
                w1j w1jVar = w44Var.h;
                this.x = str;
                this.y = str2;
                this.z = (byte) 1;
                objM0 = leg.M0(this, new p1j(str, str2, i, null, (byte) 22), w1jVar.a, true, false);
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
                Collection collection2 = (Collection) objM0;
                w1j w1jVar2 = w44Var.h;
                this.x = null;
                this.y = null;
                this.B = collection2;
                this.z = (byte) 2;
                Object objM1 = leg.M0(this, new p1j(str, str2, i, null, (byte) 21), w1jVar2.a, true, false);
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                obj2 = objM1;
                collection = collection2;
                return ql2.n1(ql2.f1(collection, (Iterable) obj2), new s7(new pk5((byte) 26), (byte) 5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(w44 w44Var, y9h y9hVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = w44Var;
        this.D = y9hVar;
        this.A = i;
    }
}
