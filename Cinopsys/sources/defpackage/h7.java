package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h7 extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h7(String str, String str2, Integer num, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = num;
        this.B = i;
        this.C = i2;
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
        return ((h7) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                h7 h7Var = new h7(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                h7Var.x = obj;
                return h7Var;
            default:
                h7 h7Var2 = new h7(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                h7Var2.x = obj;
                return h7Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        byte b2 = this.C;
        String str = this.z;
        Integer num = this.A;
        String str2 = this.y;
        int i = this.B;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM (SELECT c.person_id \n        FROM credits c\n        INNER JOIN movies m ON c.tmdb_id = m.tmdb_id AND c.media_type = 'movie'\n        WHERE c.credit_type = ? AND (? IS NULL OR c.job = ?)\n        AND (? IS NULL OR c.display_order < ?)\n        AND c.person_id != 0 AND m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     GROUP BY c.person_id HAVING COUNT(DISTINCT c.tmdb_id) >= ?)");
                try {
                    jjdVarF0.A(1, str2);
                    if (str == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str);
                    }
                    if (str == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str);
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
                    jjdVarF0.e(6, i);
                    jjdVarF0.e(7, b2);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT c.person_id AS entity_id, MAX(c.person_name) AS name, COALESCE(MIN((SELECT MIN(datetime(wh.watched_at, 'localtime')) FROM watch_history wh WHERE wh.media_type = 'movie' AND wh.media_backend_id = m.backend_id AND date(datetime(wh.watched_at, 'localtime')) >= '1971-01-01')), '') AS day\n        \n        FROM credits c\n        INNER JOIN movies m ON c.tmdb_id = m.tmdb_id AND c.media_type = 'movie'\n        WHERE c.credit_type = ? AND (? IS NULL OR c.job = ?)\n        AND (? IS NULL OR c.display_order < ?)\n        AND c.person_id != 0 AND m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n    \n        AND c.person_id IN (SELECT c.person_id \n        FROM credits c\n        INNER JOIN movies m ON c.tmdb_id = m.tmdb_id AND c.media_type = 'movie'\n        WHERE c.credit_type = ? AND (? IS NULL OR c.job = ?)\n        AND (? IS NULL OR c.display_order < ?)\n        AND c.person_id != 0 AND m.watch_state = 'WATCHED'\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n     GROUP BY c.person_id HAVING COUNT(DISTINCT c.tmdb_id) >= ?)\n        GROUP BY c.person_id, c.tmdb_id\n        ORDER BY c.person_id, day\n    ");
                try {
                    jjdVarF1.A(1, str2);
                    if (str == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str);
                    }
                    if (str == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str);
                    }
                    if (num == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.e(4, num.intValue());
                    }
                    if (num == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.e(5, num.intValue());
                    }
                    long j = i;
                    jjdVarF1.e(6, j);
                    jjdVarF1.A(7, str2);
                    if (str == null) {
                        jjdVarF1.j(8);
                    } else {
                        jjdVarF1.A(8, str);
                    }
                    if (str == null) {
                        jjdVarF1.j(9);
                    } else {
                        jjdVarF1.A(9, str);
                    }
                    if (num == null) {
                        jjdVarF1.j(10);
                    } else {
                        jjdVarF1.e(10, num.intValue());
                    }
                    if (num == null) {
                        jjdVarF1.j(11);
                    } else {
                        jjdVarF1.e(11, num.intValue());
                    }
                    jjdVarF1.e(12, j);
                    jjdVarF1.e(13, b2);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new is4((int) jjdVarF1.getLong(0), jjdVarF1.L(1), jjdVarF1.L(2)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
