package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nse extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Double B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;
    public final /* synthetic */ String G;
    public /* synthetic */ Object w;
    public final /* synthetic */ Integer x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nse(Integer num, String str, Integer num2, Integer num3, Double d, String str2, String str3, String str4, String str5, String str6, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = num;
        this.y = str;
        this.z = num2;
        this.A = num3;
        this.B = d;
        this.C = str2;
        this.D = str3;
        this.E = str4;
        this.F = str5;
        this.G = str6;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        nse nseVar = (nse) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        nseVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        nse nseVar = new nse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var);
        nseVar.w = obj;
        return nseVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            tvdb_id = COALESCE(?, tvdb_id),\n            runtime = COALESCE(?, runtime),\n            rating = COALESCE(?, rating),\n            status = COALESCE(?, status),\n            first_aired = COALESCE(?, first_aired),\n            airs_timezone = COALESCE(?, airs_timezone),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END\n        WHERE backend_id = ?\n    ");
        try {
            Integer num = this.x;
            if (num == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.e(1, num.intValue());
            }
            String str = this.y;
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            Integer num2 = this.z;
            if (num2 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.e(3, num2.intValue());
            }
            Integer num3 = this.A;
            if (num3 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.e(4, num3.intValue());
            }
            Double d = this.B;
            if (d == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.h(d.doubleValue(), 5);
            }
            String str2 = this.C;
            if (str2 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str2);
            }
            String str3 = this.D;
            if (str3 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str3);
            }
            String str4 = this.E;
            if (str4 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str4);
            }
            String str5 = this.F;
            if (str5 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.A(9, str5);
            }
            if (str5 == null) {
                jjdVarF0.j(10);
            } else {
                jjdVarF0.A(10, str5);
            }
            if (str5 == null) {
                jjdVarF0.j(11);
            } else {
                jjdVarF0.A(11, str5);
            }
            jjdVarF0.A(12, this.G);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
