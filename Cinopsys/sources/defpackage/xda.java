package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xda extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ aea y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xda(aea aeaVar, String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        switch (b) {
            case 1:
                vh9 vh9Var = wh9.Companion;
                this.y = aeaVar;
                this.z = str;
                this.A = i;
                super(2, ja3Var);
                break;
            case 2:
                vh9 vh9Var2 = wh9.Companion;
                this.y = aeaVar;
                this.z = str;
                this.A = i;
                super(2, ja3Var);
                break;
            default:
                vh9 vh9Var3 = wh9.Companion;
                this.y = aeaVar;
                this.z = str;
                this.A = i;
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
                ((xda) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                return ((xda) v(ja3Var, bjdVar)).x(woiVar);
            default:
                return ((xda) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                vh9 vh9Var = wh9.Companion;
                xda xdaVar = new xda(this.y, this.z, this.A, ja3Var, (byte) 0);
                xdaVar.x = obj;
                return xdaVar;
            case 1:
                vh9 vh9Var2 = wh9.Companion;
                xda xdaVar2 = new xda(this.y, this.z, this.A, ja3Var, (byte) 1);
                xdaVar2.x = obj;
                return xdaVar2;
            default:
                vh9 vh9Var3 = wh9.Companion;
                xda xdaVar3 = new xda(this.y, this.z, this.A, ja3Var, (byte) 2);
                xdaVar3.x = obj;
                return xdaVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        cea ceaVar;
        byte b = this.w;
        aea aeaVar = this.y;
        int i = this.A;
        String str = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM notes\n        WHERE media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = -1\n        ");
                try {
                    hi2 hi2Var = aeaVar.c;
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF0.A(1, "SEASON");
                    jjdVarF0.A(2, str);
                    jjdVarF0.e(3, i);
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT * FROM notes\n        WHERE media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number != -1\n        ");
                try {
                    hi2 hi2Var2 = aeaVar.c;
                    vh9 vh9Var2 = wh9.Companion;
                    jjdVarF1.A(1, "EPISODE");
                    jjdVarF1.A(2, str);
                    jjdVarF1.e(3, i);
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
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new cea(jjdVarF1.getLong(iP), jjdVarF1.isNull(iP2) ? null : jjdVarF1.L(iP2), hi2.o(jjdVarF1.L(iP3)), jjdVarF1.L(iP4), (int) jjdVarF1.getLong(iP5), (int) jjdVarF1.getLong(iP6), jjdVarF1.L(iP7), jjdVarF1.isNull(iP8) ? null : jjdVarF1.L(iP8), jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9), jjdVarF1.getLong(iP10)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT * FROM notes\n        WHERE media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = -1\n        ");
                try {
                    vh9 vh9Var3 = wh9.Companion;
                    jjdVarF2.A(1, "SEASON");
                    jjdVarF2.A(2, str);
                    jjdVarF2.e(3, i);
                    int iP11 = dtk.p(jjdVarF2, "id");
                    int iP12 = dtk.p(jjdVarF2, "backend_note_id");
                    int iP13 = dtk.p(jjdVarF2, "media_type");
                    int iP14 = dtk.p(jjdVarF2, "backend_id");
                    int iP15 = dtk.p(jjdVarF2, "season_number");
                    int iP16 = dtk.p(jjdVarF2, "episode_number");
                    int iP17 = dtk.p(jjdVarF2, "note_text");
                    int iP18 = dtk.p(jjdVarF2, "created_at");
                    int iP19 = dtk.p(jjdVarF2, "updated_at");
                    int iP20 = dtk.p(jjdVarF2, "local_updated_at");
                    if (jjdVarF2.Z()) {
                        ceaVar = new cea(jjdVarF2.getLong(iP11), jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12), hi2.o(jjdVarF2.L(iP13)), jjdVarF2.L(iP14), (int) jjdVarF2.getLong(iP15), (int) jjdVarF2.getLong(iP16), jjdVarF2.L(iP17), jjdVarF2.isNull(iP18) ? null : jjdVarF2.L(iP18), jjdVarF2.isNull(iP19) ? null : jjdVarF2.L(iP19), jjdVarF2.getLong(iP20));
                    } else {
                        ceaVar = null;
                    }
                    return ceaVar;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
