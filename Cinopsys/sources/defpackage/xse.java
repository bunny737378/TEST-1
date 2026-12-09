package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xse extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Double B;
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;
    public final /* synthetic */ int G;
    public final /* synthetic */ String H;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xse(String str, Integer num, String str2, Integer num2, Double d, int i, int i2, String str3, String str4, int i3, String str5, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = num;
        this.z = str2;
        this.A = num2;
        this.B = d;
        this.C = i;
        this.D = i2;
        this.E = str3;
        this.F = str4;
        this.G = i3;
        this.H = str5;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        xse xseVar = (xse) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        xseVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        xse xseVar = new xse(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
        xseVar.w = obj;
        return xseVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE shows SET\n            title = ?,\n            year = ?,\n            first_aired = COALESCE(?, first_aired),\n            runtime = COALESCE(?, runtime),\n            rating = COALESCE(?, rating),\n            completed_episodes = ?,\n            specials_completed = ?,\n            last_watched_at = ?,\n            backend_last_updated_at = ?,\n            plays = ?\n        WHERE backend_id = ?\n    ");
        try {
            jjdVarF0.A(1, this.x);
            Integer num = this.y;
            if (num == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.e(2, num.intValue());
            }
            String str = this.z;
            if (str == null) {
                jjdVarF0.j(3);
            } else {
                jjdVarF0.A(3, str);
            }
            Integer num2 = this.A;
            if (num2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.e(4, num2.intValue());
            }
            Double d = this.B;
            if (d == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.h(d.doubleValue(), 5);
            }
            jjdVarF0.e(6, this.C);
            jjdVarF0.e(7, this.D);
            String str2 = this.E;
            if (str2 == null) {
                jjdVarF0.j(8);
            } else {
                jjdVarF0.A(8, str2);
            }
            String str3 = this.F;
            if (str3 == null) {
                jjdVarF0.j(9);
            } else {
                jjdVarF0.A(9, str3);
            }
            jjdVarF0.e(10, this.G);
            jjdVarF0.A(11, this.H);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
