package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ob9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ qb9 E;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob9(String str, String str2, String str3, String str4, Integer num, String str5, String str6, qb9 qb9Var, ja3 ja3Var) {
        super(2, ja3Var);
        vh9 vh9Var = wh9.Companion;
        this.x = str;
        this.y = str2;
        this.z = str3;
        this.A = str4;
        this.B = num;
        this.C = str5;
        this.D = str6;
        this.E = qb9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        ob9 ob9Var = (ob9) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        ob9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        vh9 vh9Var = wh9.Companion;
        ob9 ob9Var = new ob9(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
        ob9Var.w = obj;
        return ob9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE media_cache\n        SET overview = COALESCE(?, overview),\n            fanart_url = COALESCE(?, fanart_url),\n            genres = COALESCE(?, genres),\n            network = COALESCE(?, network),\n            runtime = COALESCE(?, runtime),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END\n        WHERE backend_id = ? AND media_type = ?\n        ");
        try {
            String str = this.x;
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            String str2 = this.y;
            if (str2 == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str2);
            }
            String str3 = this.z;
            if (str3 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str3);
            }
            String str4 = this.A;
            if (str4 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str4);
            }
            Integer num = this.B;
            if (num == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.e(5, num.intValue());
            }
            String str5 = this.C;
            if (str5 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str5);
            }
            if (str5 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str5);
            }
            if (str5 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str5);
            }
            jjdVarF0.A(9, this.D);
            hi2 hi2Var = this.E.c;
            vh9 vh9Var = wh9.Companion;
            jjdVarF0.A(10, "SHOW");
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
