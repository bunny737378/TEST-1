package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hv9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ long C;
    public final /* synthetic */ String D;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ Double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hv9(Integer num, Double d, String str, boolean z, long j, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = num;
        this.z = d;
        this.A = str;
        this.B = z;
        this.C = j;
        this.D = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((hv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((hv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                hv9 hv9Var = new hv9(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 0);
                hv9Var.x = obj;
                return hv9Var;
            default:
                hv9 hv9Var2 = new hv9(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 1);
                hv9Var2.x = obj;
                return hv9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.D;
        long j = this.C;
        boolean z = this.B;
        String str2 = this.A;
        Double d = this.z;
        Integer num = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE movies SET user_rating = ?, user_rating_precise = ?, rated_at = ?,\n              rating_remote_confirmed = ?,\n              updated_at = ? WHERE backend_id = ?");
                try {
                    if (num == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.e(1, num.intValue());
                    }
                    if (d == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.h(d.doubleValue(), 2);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str2);
                    }
                    jjdVarF0.e(4, z ? 1L : 0L);
                    jjdVarF0.e(5, j);
                    jjdVarF0.A(6, str);
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE shows SET\n            user_rating = ?,\n            user_rating_precise = ?,\n            rated_at = ?,\n            rating_remote_confirmed = ?,\n            updated_at = ?\n        WHERE backend_id = ?\n    ");
                try {
                    if (num == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num.intValue());
                    }
                    if (d == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 2);
                    }
                    if (str2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str2);
                    }
                    jjdVarF1.e(4, z ? 1L : 0L);
                    jjdVarF1.e(5, j);
                    jjdVarF1.A(6, str);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
