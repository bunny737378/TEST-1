package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yse extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ Double E;
    public final /* synthetic */ long F;
    public final /* synthetic */ String G;
    public /* synthetic */ Object w;
    public final /* synthetic */ Integer x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yse(Integer num, String str, Integer num2, Integer num3, String str2, String str3, Integer num4, Double d, long j, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = num;
        this.y = str;
        this.z = num2;
        this.A = num3;
        this.B = str2;
        this.C = str3;
        this.D = num4;
        this.E = d;
        this.F = j;
        this.G = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        yse yseVar = (yse) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        yseVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        yse yseVar = new yse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var);
        yseVar.w = obj;
        return yseVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            tmdb_id = COALESCE(?, tmdb_id),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END,\n            year = COALESCE(?, year),\n            runtime = ?,\n            status = COALESCE(?, status),\n            first_aired = COALESCE(?, first_aired),\n            aired_episodes = COALESCE(?, aired_episodes),\n            rating = COALESCE(?, rating),\n            metadata_refreshed_at = ?\n        WHERE backend_id = ?\n        ");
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
            if (str == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str);
            }
            if (str == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str);
            }
            Integer num2 = this.z;
            if (num2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.e(5, num2.intValue());
            }
            Integer num3 = this.A;
            if (num3 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.e(6, num3.intValue());
            }
            String str2 = this.B;
            if (str2 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str2);
            }
            String str3 = this.C;
            if (str3 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str3);
            }
            Integer num4 = this.D;
            if (num4 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.e(9, num4.intValue());
            }
            Double d = this.E;
            if (d == null) {
                jjdVarF0.j(10);
            } else {
                jjdVarF0.h(d.doubleValue(), 10);
            }
            jjdVarF0.e(11, this.F);
            jjdVarF0.A(12, this.G);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
