package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lmg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mmg y;
    public final /* synthetic */ skg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lmg(mmg mmgVar, skg skgVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mmgVar;
        this.z = skgVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lmg) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((lmg) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        skg skgVar = this.z;
        mmg mmgVar = this.y;
        switch (b) {
            case 0:
                lmg lmgVar = new lmg(mmgVar, skgVar, ja3Var, (byte) 0);
                lmgVar.x = obj;
                return lmgVar;
            default:
                lmg lmgVar2 = new lmg(mmgVar, skgVar, ja3Var, (byte) 1);
                lmgVar2.x = obj;
                return lmgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        skg skgVar = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM sync_metadata WHERE category = ?");
                try {
                    skgVar.getClass();
                    jjdVarF0.A(1, skgVar.name());
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT * FROM sync_metadata WHERE category = ?");
                try {
                    skgVar.getClass();
                    jjdVarF1.A(1, skgVar.name());
                    int iP = dtk.p(jjdVarF1, "category");
                    int iP2 = dtk.p(jjdVarF1, "last_pulled_remote_activity_at");
                    int iP3 = dtk.p(jjdVarF1, "last_sync_attempt_at");
                    nmg nmgVar = null;
                    if (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(iP);
                        strL.getClass();
                        nmgVar = new nmg(skg.valueOf(strL), jjdVarF1.isNull(iP2) ? null : jjdVarF1.L(iP2), jjdVarF1.isNull(iP3) ? null : new Long(jjdVarF1.getLong(iP3)));
                    }
                    return nmgVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
