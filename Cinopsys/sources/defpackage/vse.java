package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vse extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Double B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ String E;
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ Object x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vse(Integer num, String str, Integer num2, Double d, String str2, Integer num3, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = num;
        this.z = str;
        this.A = num2;
        this.B = d;
        this.C = str2;
        this.D = num3;
        this.E = str3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((vse) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((vse) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                vse vseVar = new vse(this.z, this.y, this.A, this.C, this.D, this.B, this.E, ja3Var);
                vseVar.x = obj;
                return vseVar;
            default:
                vse vseVar2 = new vse(this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
                vseVar2.x = obj;
                return vseVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.E;
        Integer num = this.D;
        String str2 = this.C;
        Double d = this.B;
        Integer num2 = this.A;
        String str3 = this.z;
        Integer num3 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            title = CASE WHEN title = '' AND ? != '' THEN ? ELSE title END,\n            year = CASE WHEN year IS NULL THEN ? ELSE year END,\n            tmdb_id = COALESCE(tmdb_id, ?),\n            imdb_id = COALESCE(imdb_id, ?),\n            tvdb_id = COALESCE(tvdb_id, ?),\n            rating = COALESCE(rating, ?)\n        WHERE backend_id = ?\n    ");
                try {
                    jjdVarF0.A(1, str3);
                    jjdVarF0.A(2, str3);
                    if (num3 == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.e(3, num3.intValue());
                    }
                    if (num2 == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.e(4, num2.intValue());
                    }
                    if (str2 == null) {
                        jjdVarF0.j(5);
                    } else {
                        jjdVarF0.A(5, str2);
                    }
                    if (num == null) {
                        jjdVarF0.j(6);
                    } else {
                        jjdVarF0.e(6, num.intValue());
                    }
                    if (d == null) {
                        jjdVarF0.j(7);
                    } else {
                        jjdVarF0.h(d.doubleValue(), 7);
                    }
                    jjdVarF0.A(8, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE shows SET\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            runtime = COALESCE(?, runtime),\n            rating = COALESCE(?, rating),\n            first_aired = COALESCE(?, first_aired),\n            aired_episodes = COALESCE(?, aired_episodes)\n        WHERE backend_id = ?\n    ");
                try {
                    if (num3 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num3.intValue());
                    }
                    if (str3 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str3);
                    }
                    if (num2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num2.intValue());
                    }
                    if (d == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 4);
                    }
                    if (str2 == 0) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.A(5, str2);
                    }
                    if (num == null) {
                        jjdVarF1.j(6);
                    } else {
                        jjdVarF1.e(6, num.intValue());
                    }
                    jjdVarF1.A(7, str);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF1.close();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vse(String str, Integer num, Integer num2, String str2, Integer num3, Double d, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = str;
        this.y = num;
        this.A = num2;
        this.C = str2;
        this.D = num3;
        this.B = d;
        this.E = str3;
    }
}
