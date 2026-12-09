package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ht7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jt7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht7(jt7 jt7Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = jt7Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ht7) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        jt7 jt7Var = this.y;
        switch (b) {
            case 0:
                ht7 ht7Var = new ht7(jt7Var, ja3Var, (byte) 0);
                ht7Var.x = obj;
                return ht7Var;
            default:
                ht7 ht7Var2 = new ht7(jt7Var, ja3Var, (byte) 1);
                ht7Var2.x = obj;
                return ht7Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM liked_lists");
                try {
                    int iP = dtk.p(jjdVarF0, "list_backend_id");
                    int iP2 = dtk.p(jjdVarF0, "owner_slug");
                    int iP3 = dtk.p(jjdVarF0, "owner_username");
                    int iP4 = dtk.p(jjdVarF0, "list_name");
                    int iP5 = dtk.p(jjdVarF0, "list_slug");
                    int iP6 = dtk.p(jjdVarF0, "description");
                    int iP7 = dtk.p(jjdVarF0, "privacy");
                    int iP8 = dtk.p(jjdVarF0, "item_count");
                    int iP9 = dtk.p(jjdVarF0, "liked_at");
                    int iP10 = dtk.p(jjdVarF0, "list_updated_at");
                    int iP11 = dtk.p(jjdVarF0, "poster_urls");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new lt7(jjdVarF0.L(iP), jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3), jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6), jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7), (int) jjdVarF0.getLong(iP8), jjdVarF0.L(iP9), jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10), hi2.p(jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11))));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT * FROM liked_lists ORDER BY liked_at DESC");
                try {
                    int iP12 = dtk.p(jjdVarF1, "list_backend_id");
                    int iP13 = dtk.p(jjdVarF1, "owner_slug");
                    int iP14 = dtk.p(jjdVarF1, "owner_username");
                    int iP15 = dtk.p(jjdVarF1, "list_name");
                    int iP16 = dtk.p(jjdVarF1, "list_slug");
                    int iP17 = dtk.p(jjdVarF1, "description");
                    int iP18 = dtk.p(jjdVarF1, "privacy");
                    int iP19 = dtk.p(jjdVarF1, "item_count");
                    int iP20 = dtk.p(jjdVarF1, "liked_at");
                    int iP21 = dtk.p(jjdVarF1, "list_updated_at");
                    int iP22 = dtk.p(jjdVarF1, "poster_urls");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new lt7(jjdVarF1.L(iP12), jjdVarF1.L(iP13), jjdVarF1.isNull(iP14) ? null : jjdVarF1.L(iP14), jjdVarF1.L(iP15), jjdVarF1.isNull(iP16) ? null : jjdVarF1.L(iP16), jjdVarF1.isNull(iP17) ? null : jjdVarF1.L(iP17), jjdVarF1.isNull(iP18) ? null : jjdVarF1.L(iP18), (int) jjdVarF1.getLong(iP19), jjdVarF1.L(iP20), jjdVarF1.isNull(iP21) ? null : jjdVarF1.L(iP21), hi2.p(jjdVarF1.isNull(iP22) ? null : jjdVarF1.L(iP22))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
