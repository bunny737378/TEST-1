package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jc6 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ int C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ sc6 y;
    public final /* synthetic */ de6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc6(sc6 sc6Var, de6 de6Var, wh9 wh9Var, String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = sc6Var;
        this.z = de6Var;
        this.A = wh9Var;
        this.B = str;
        this.C = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((jc6) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((jc6) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                jc6 jc6Var = new jc6(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                jc6Var.x = obj;
                return jc6Var;
            default:
                jc6 jc6Var2 = new jc6(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                jc6Var2.x = obj;
                return jc6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = this.C;
        String str = this.B;
        wh9 wh9Var = this.A;
        de6 de6Var = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM hidden_items\n        WHERE section = ?\n        AND media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n    ");
                try {
                    jjdVarF0.A(1, hi2.i(de6Var));
                    jjdVarF0.A(2, hi2.j(wh9Var));
                    jjdVarF0.A(3, str);
                    jjdVarF0.e(4, i);
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM hidden_items\n            WHERE section = ?\n            AND media_type = ?\n            AND backend_id = ?\n            AND season_number = ?\n        )\n    ");
                try {
                    jjdVarF1.A(1, de6Var.name());
                    jjdVarF1.A(2, wh9Var.name());
                    jjdVarF1.A(3, str);
                    jjdVarF1.e(4, i);
                    boolean z = false;
                    if (jjdVarF1.Z()) {
                        z = ((int) jjdVarF1.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
