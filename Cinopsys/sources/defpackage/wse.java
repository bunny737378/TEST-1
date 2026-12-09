package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wse extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ Double E;
    public final /* synthetic */ String F;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wse(String str, Integer num, String str2, Integer num2, Integer num3, String str3, Integer num4, Double d, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = num;
        this.z = str2;
        this.A = num2;
        this.B = num3;
        this.C = str3;
        this.D = num4;
        this.E = d;
        this.F = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        wse wseVar = (wse) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        wseVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        wse wseVar = new wse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
        wseVar.w = obj;
        return wseVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            title = CASE WHEN title IS NULL OR title = '' THEN ? ELSE title END,\n            year = COALESCE(?, year),\n            first_aired = COALESCE(?, first_aired),\n            aired_episodes = COALESCE(?, aired_episodes),\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            runtime = COALESCE(?, runtime),\n            rating = COALESCE(?, rating)\n        WHERE backend_id = ?\n    ");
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
            String str2 = this.z;
            if (str2 == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str2);
            }
            Integer num2 = this.A;
            if (num2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.e(4, num2.intValue());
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
            Integer num4 = this.D;
            if (num4 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.e(7, num4.intValue());
            }
            Double d = this.E;
            if (d == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.h(d.doubleValue(), 8);
            }
            jjdVarF0.A(9, this.F);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
