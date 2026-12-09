package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eb8 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ ob8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb8(String str, ob8 ob8Var, wh9 wh9Var, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = ob8Var;
        this.A = wh9Var;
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
                return ((eb8) v(ja3Var, bjdVar)).x(woiVar);
            default:
                ((eb8) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                eb8 eb8Var = new eb8(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                eb8Var.x = obj;
                return eb8Var;
            default:
                eb8 eb8Var2 = new eb8(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                eb8Var2.x = obj;
                return eb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.B;
        wh9 wh9Var = this.A;
        String str2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM local_list_items\n            WHERE list_local_id = ?\n            AND media_type = ?\n            AND backend_id = ?\n        )\n    ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, hi2.j(wh9Var));
                    jjdVarF0.A(3, str);
                    boolean z = false;
                    if (jjdVarF0.Z()) {
                        z = ((int) jjdVarF0.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        DELETE FROM local_list_items\n        WHERE list_local_id = ?\n        AND media_type = ?\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.A(2, hi2.j(wh9Var));
                    jjdVarF1.A(3, str);
                    jjdVarF1.Z();
                    return woi.a;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
