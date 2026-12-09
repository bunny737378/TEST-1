package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wda extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ aea y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wda(aea aeaVar, String str, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        switch (b) {
            case 1:
                vh9 vh9Var = wh9.Companion;
                this.y = aeaVar;
                this.z = str;
                this.A = i;
                this.B = i2;
                super(2, ja3Var);
                break;
            default:
                vh9 vh9Var2 = wh9.Companion;
                this.y = aeaVar;
                this.z = str;
                this.A = i;
                this.B = i2;
                break;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((wda) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((wda) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                vh9 vh9Var = wh9.Companion;
                wda wdaVar = new wda(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                wdaVar.x = obj;
                return wdaVar;
            default:
                vh9 vh9Var2 = wh9.Companion;
                wda wdaVar2 = new wda(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                wdaVar2.x = obj;
                return wdaVar2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = this.B;
        int i2 = this.A;
        String str = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM notes\n        WHERE media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n        ");
                try {
                    hi2 hi2Var = this.y.c;
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF0.A(1, "EPISODE");
                    jjdVarF0.A(2, str);
                    jjdVarF0.e(3, i2);
                    jjdVarF0.e(4, i);
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT * FROM notes\n        WHERE media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n        ");
                try {
                    vh9 vh9Var2 = wh9.Companion;
                    jjdVarF1.A(1, "EPISODE");
                    jjdVarF1.A(2, str);
                    jjdVarF1.e(3, i2);
                    jjdVarF1.e(4, i);
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "backend_note_id");
                    int iP3 = dtk.p(jjdVarF1, "media_type");
                    int iP4 = dtk.p(jjdVarF1, "backend_id");
                    int iP5 = dtk.p(jjdVarF1, "season_number");
                    int iP6 = dtk.p(jjdVarF1, "episode_number");
                    int iP7 = dtk.p(jjdVarF1, "note_text");
                    int iP8 = dtk.p(jjdVarF1, "created_at");
                    int iP9 = dtk.p(jjdVarF1, "updated_at");
                    int iP10 = dtk.p(jjdVarF1, "local_updated_at");
                    Object ceaVar = null;
                    if (jjdVarF1.Z()) {
                        ceaVar = new cea(jjdVarF1.getLong(iP), jjdVarF1.isNull(iP2) ? null : jjdVarF1.L(iP2), hi2.o(jjdVarF1.L(iP3)), jjdVarF1.L(iP4), (int) jjdVarF1.getLong(iP5), (int) jjdVarF1.getLong(iP6), jjdVarF1.L(iP7), jjdVarF1.isNull(iP8) ? null : jjdVarF1.L(iP8), jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9), jjdVarF1.getLong(iP10));
                    }
                    return ceaVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
