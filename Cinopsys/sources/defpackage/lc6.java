package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lc6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ sc6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc6(sc6 sc6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        vh9 vh9Var = wh9.Companion;
        this.y = sc6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((lc6) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((lc6) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                return ((lc6) v(ja3Var, bjdVar)).x(woiVar);
            default:
                ((lc6) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        sc6 sc6Var = this.y;
        switch (b) {
            case 0:
                lc6 lc6Var = new lc6(sc6Var, ja3Var, (byte) 0);
                lc6Var.x = obj;
                return lc6Var;
            case 1:
                vh9 vh9Var = wh9.Companion;
                lc6 lc6Var2 = new lc6(sc6Var, ja3Var);
                lc6Var2.x = obj;
                return lc6Var2;
            case 2:
                lc6 lc6Var3 = new lc6(sc6Var, ja3Var, (byte) 2);
                lc6Var3.x = obj;
                return lc6Var3;
            default:
                lc6 lc6Var4 = new lc6(sc6Var, ja3Var, (byte) 3);
                lc6Var4.x = obj;
                return lc6Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        sc6 sc6Var = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM hidden_items");
                try {
                    int iP = dtk.p(jjdVarF0, "section");
                    int iP2 = dtk.p(jjdVarF0, "media_type");
                    int iP3 = dtk.p(jjdVarF0, "backend_id");
                    int iP4 = dtk.p(jjdVarF0, "season_number");
                    int iP5 = dtk.p(jjdVarF0, "hidden_at");
                    int iP6 = dtk.p(jjdVarF0, "updated_at");
                    int iP7 = dtk.p(jjdVarF0, "rating");
                    int iP8 = dtk.p(jjdVarF0, "remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        String strL = jjdVarF0.L(iP);
                        strL.getClass();
                        arrayList.add(new tc6(de6.valueOf(strL), hi2.o(jjdVarF0.L(iP2)), jjdVarF0.L(iP3), (int) jjdVarF0.getLong(iP4), jjdVarF0.L(iP5), jjdVarF0.getLong(iP6), jjdVarF0.isNull(iP7) ? null : new Double(jjdVarF0.getDouble(iP7)), ((int) jjdVarF0.getLong(iP8)) != 0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT * FROM hidden_items WHERE section = ? AND media_type = ?");
                try {
                    hi2 hi2Var = sc6Var.c;
                    jjdVarF1.A(1, "CALENDAR");
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF1.A(2, "MOVIE");
                    int iP9 = dtk.p(jjdVarF1, "section");
                    int iP10 = dtk.p(jjdVarF1, "media_type");
                    int iP11 = dtk.p(jjdVarF1, "backend_id");
                    int iP12 = dtk.p(jjdVarF1, "season_number");
                    int iP13 = dtk.p(jjdVarF1, "hidden_at");
                    int iP14 = dtk.p(jjdVarF1, "updated_at");
                    int iP15 = dtk.p(jjdVarF1, "rating");
                    int iP16 = dtk.p(jjdVarF1, "remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL2 = jjdVarF1.L(iP9);
                        strL2.getClass();
                        arrayList2.add(new tc6(de6.valueOf(strL2), hi2.o(jjdVarF1.L(iP10)), jjdVarF1.L(iP11), (int) jjdVarF1.getLong(iP12), jjdVarF1.L(iP13), jjdVarF1.getLong(iP14), jjdVarF1.isNull(iP15) ? null : new Double(jjdVarF1.getDouble(iP15)), ((int) jjdVarF1.getLong(iP16)) != 0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("SELECT backend_id || ':' || season_number FROM hidden_items WHERE section = ? AND media_type = 'SEASON' AND remote_confirmed = 1");
                try {
                    jjdVarF2.A(1, "PROGRESS_WATCHED");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList3.add(jjdVarF2.L(0));
                    }
                    jjdVarF2.close();
                    return arrayList3;
                } catch (Throwable th) {
                    jjdVarF2.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("UPDATE hidden_items SET remote_confirmed = 0 WHERE section = ?");
                try {
                    hi2 hi2Var2 = sc6Var.c;
                    jjdVarF3.A(1, "PROGRESS_WATCHED");
                    jjdVarF3.Z();
                    return woi.a;
                } finally {
                    jjdVarF3.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lc6(sc6 sc6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = sc6Var;
    }
}
