package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lv9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv9(String str, String str2, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = str;
        this.A = str2;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            case 1:
                ((lv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((lv9) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lv9 lv9Var = new lv9(this.y, this.z, this.A, ja3Var, (byte) 0);
                lv9Var.x = obj;
                return lv9Var;
            case 1:
                lv9 lv9Var2 = new lv9(this.y, this.z, this.A, ja3Var, (byte) 1);
                lv9Var2.x = obj;
                return lv9Var2;
            default:
                lv9 lv9Var3 = new lv9(this.y, this.A, this.z, ja3Var);
                lv9Var3.x = obj;
                return lv9Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.z;
        String str = this.A;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE movies SET\n            watchlisted_at = ?,\n            updated_at = ?\n        WHERE backend_id = ?\n    ");
                try {
                    if (str2 == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.A(1, str2);
                    }
                    jjdVarF0.e(2, j);
                    jjdVarF0.A(3, str);
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        UPDATE shows SET\n            watchlisted_at = ?,\n            updated_at = ?\n        WHERE backend_id = ?\n    ");
                try {
                    if (str2 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.A(1, str2);
                    }
                    jjdVarF1.e(2, j);
                    jjdVarF1.A(3, str);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("UPDATE watch_history SET media_title = ?, show_title = ? WHERE id = ?");
                try {
                    if (str2 == null) {
                        jjdVarF2.j(1);
                    } else {
                        jjdVarF2.A(1, str2);
                    }
                    if (str == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.A(2, str);
                    }
                    jjdVarF2.e(3, j);
                    jjdVarF2.Z();
                    jjdVarF2.close();
                    return woiVar;
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv9(String str, long j, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j;
        this.A = str2;
    }
}
