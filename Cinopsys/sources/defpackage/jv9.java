package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jv9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ long B;
    public final /* synthetic */ String C;
    public /* synthetic */ Object w;
    public final /* synthetic */ Double x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv9(Double d, Integer num, String str, String str2, long j, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = d;
        this.y = num;
        this.z = str;
        this.A = str2;
        this.B = j;
        this.C = str3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        jv9 jv9Var = (jv9) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        jv9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        jv9 jv9Var = new jv9(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
        jv9Var.w = obj;
        return jv9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE movies SET\n            rating = COALESCE(?, rating),\n            runtime = COALESCE(?, runtime),\n            release_date = COALESCE(?, release_date),\n            title = CASE WHEN ? IS NOT NULL AND ? != '' THEN ? ELSE title END,\n            metadata_refreshed_at = ?\n        WHERE backend_id = ?\n        ");
        try {
            Double d = this.x;
            if (d == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.h(d.doubleValue(), 1);
            }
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
            String str2 = this.A;
            if (str2 == null) {
                jjdVarF0.j(4);
            } else {
                jjdVarF0.A(4, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(5);
            } else {
                jjdVarF0.A(5, str2);
            }
            if (str2 == null) {
                jjdVarF0.j(6);
            } else {
                jjdVarF0.A(6, str2);
            }
            jjdVarF0.e(7, this.B);
            jjdVarF0.A(8, this.C);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
