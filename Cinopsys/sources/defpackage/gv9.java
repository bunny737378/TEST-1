package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gv9 extends ojg implements ut5 {
    public final /* synthetic */ Double A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public final /* synthetic */ String E;
    public /* synthetic */ Object w;
    public final /* synthetic */ Integer x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv9(Integer num, String str, Integer num2, Double d, String str2, String str3, long j, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = num;
        this.y = str;
        this.z = num2;
        this.A = d;
        this.B = str2;
        this.C = str3;
        this.D = j;
        this.E = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        gv9 gv9Var = (gv9) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        gv9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        gv9 gv9Var = new gv9(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
        gv9Var.w = obj;
        return gv9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE movies SET\n            tmdb_id = COALESCE(?, tmdb_id),\n            imdb_id = COALESCE(?, imdb_id),\n            runtime = COALESCE(?, runtime),\n            rating = COALESCE(?, rating),\n            release_date = COALESCE(?, release_date),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END,\n            metadata_refreshed_at = ?\n        WHERE backend_id = ?\n    ");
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
            Double d = this.A;
            if (d == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.h(d.doubleValue(), 4);
            }
            String str2 = this.B;
            if (str2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str2);
            }
            String str3 = this.C;
            if (str3 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str3);
            }
            if (str3 == null) {
                jjdVarF0.j(7);
            } else {
                jjdVarF0.A(7, str3);
            }
            if (str3 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str3);
            }
            jjdVarF0.e(9, this.D);
            jjdVarF0.A(10, this.E);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
