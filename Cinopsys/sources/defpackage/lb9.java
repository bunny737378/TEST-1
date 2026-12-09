package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lb9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Integer G;
    public final /* synthetic */ String H;
    public final /* synthetic */ String I;
    public final /* synthetic */ String J;
    public final /* synthetic */ String K;
    public final /* synthetic */ qb9 L;
    public final /* synthetic */ wh9 M;
    public /* synthetic */ Object w;
    public final /* synthetic */ Integer x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb9(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, Integer num3, String str8, String str9, String str10, String str11, qb9 qb9Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = num;
        this.y = str;
        this.z = num2;
        this.A = str2;
        this.B = str3;
        this.C = str4;
        this.D = str5;
        this.E = str6;
        this.F = str7;
        this.G = num3;
        this.H = str8;
        this.I = str9;
        this.J = str10;
        this.K = str11;
        this.L = qb9Var;
        this.M = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        lb9 lb9Var = (lb9) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        lb9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        lb9 lb9Var = new lb9(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, ja3Var);
        lb9Var.w = obj;
        return lb9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE media_cache SET tmdb_id = COALESCE(tmdb_id, ?), imdb_id = COALESCE(imdb_id, ?), year = COALESCE(year, ?), overview = COALESCE(NULLIF(overview, ''), ?), network = COALESCE(NULLIF(network, ''), ?), release_date = COALESCE(NULLIF(release_date, ''), ?), first_aired = COALESCE(NULLIF(first_aired, ''), ?), poster_url = COALESCE(NULLIF(poster_url, ''), ?), fanart_url = COALESCE(NULLIF(fanart_url, ''), ?), runtime = COALESCE(runtime, ?), genres = COALESCE(NULLIF(genres, ''), ?), certification = COALESCE(NULLIF(certification, ''), ?), poster_colors = COALESCE(NULLIF(poster_colors, ''), ?) WHERE backend_id = ? AND media_type = ?");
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
            String str2 = this.A;
            if (str2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str2);
            }
            String str3 = this.B;
            if (str3 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str3);
            }
            String str4 = this.C;
            if (str4 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str4);
            }
            String str5 = this.D;
            if (str5 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str5);
            }
            String str6 = this.E;
            if (str6 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str6);
            }
            String str7 = this.F;
            if (str7 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.A(9, str7);
            }
            Integer num3 = this.G;
            if (num3 == null) {
                jjdVarF0.j(10);
            } else {
                jjdVarF0.e(10, num3.intValue());
            }
            String str8 = this.H;
            if (str8 == null) {
                jjdVarF0.j(11);
            } else {
                jjdVarF0.A(11, str8);
            }
            String str9 = this.I;
            if (str9 == null) {
                jjdVarF0.j(12);
            } else {
                jjdVarF0.A(12, str9);
            }
            String str10 = this.J;
            if (str10 == null) {
                jjdVarF0.j(13);
            } else {
                jjdVarF0.A(13, str10);
            }
            jjdVarF0.A(14, this.K);
            hi2 hi2Var = this.L.c;
            jjdVarF0.A(15, hi2.j(this.M));
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
