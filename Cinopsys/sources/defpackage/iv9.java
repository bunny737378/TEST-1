package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iv9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ Double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iv9(Integer num, Double d, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = num;
        this.z = d;
        this.A = str;
        this.B = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((iv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((iv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                iv9 iv9Var = new iv9(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                iv9Var.x = obj;
                return iv9Var;
            default:
                iv9 iv9Var2 = new iv9(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                iv9Var2.x = obj;
                return iv9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.B;
        String str2 = this.A;
        Double d = this.z;
        Integer num = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE movies SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = ? WHERE backend_id = ?");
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
                    jjdVarF0.e(4, 0L);
                    jjdVarF0.A(5, str);
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("UPDATE shows SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = ? WHERE backend_id = ?");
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
                    jjdVarF1.e(4, 0L);
                    jjdVarF1.A(5, str);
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
