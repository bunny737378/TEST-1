package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pb9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Integer F;
    public final /* synthetic */ long G;
    public final /* synthetic */ String H;
    public final /* synthetic */ qb9 I;
    public final /* synthetic */ wh9 J;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb9(String str, Integer num, Integer num2, String str2, Integer num3, String str3, String str4, String str5, Integer num4, long j, String str6, qb9 qb9Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = num;
        this.z = num2;
        this.A = str2;
        this.B = num3;
        this.C = str3;
        this.D = str4;
        this.E = str5;
        this.F = num4;
        this.G = j;
        this.H = str6;
        this.I = qb9Var;
        this.J = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        pb9 pb9Var = (pb9) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        pb9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        pb9 pb9Var = new pb9(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, ja3Var);
        pb9Var.w = obj;
        return pb9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE media_cache\n        SET title = CASE WHEN COALESCE(title, '') = '' THEN ? ELSE title END,\n            year = COALESCE(?, year),\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            tvdb_id = COALESCE(?, tvdb_id),\n            first_aired = COALESCE(?, first_aired),\n            release_date = COALESCE(?, release_date),\n            poster_url = COALESCE(?, poster_url),\n            runtime = COALESCE(?, runtime),\n            updated_at = ?\n        WHERE backend_id = ? AND media_type = ?\n        ");
        try {
            String str = this.x;
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            Integer num = this.y;
            if (num == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.e(2, num.intValue());
            }
            Integer num2 = this.z;
            if (num2 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.e(3, num2.intValue());
            }
            String str2 = this.A;
            if (str2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str2);
            }
            Integer num3 = this.B;
            if (num3 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.e(5, num3.intValue());
            }
            String str3 = this.C;
            if (str3 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str3);
            }
            String str4 = this.D;
            if (str4 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str4);
            }
            String str5 = this.E;
            if (str5 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str5);
            }
            Integer num4 = this.F;
            if (num4 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.e(9, num4.intValue());
            }
            jjdVarF0.e(10, this.G);
            jjdVarF0.A(11, this.H);
            jjdVarF0.A(12, hi2.j(this.J));
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
