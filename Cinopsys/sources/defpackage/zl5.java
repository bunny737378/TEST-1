package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zl5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ am5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl5(am5 am5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = am5Var;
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
        return ((zl5) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        am5 am5Var = this.y;
        switch (b) {
            case 0:
                zl5 zl5Var = new zl5(am5Var, ja3Var, (byte) 0);
                zl5Var.x = obj;
                return zl5Var;
            default:
                zl5 zl5Var2 = new zl5(am5Var, ja3Var, (byte) 1);
                zl5Var2.x = obj;
                return zl5Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM followed_lists");
                try {
                    int iP = dtk.p(jjdVarF0, "list_backend_id");
                    int iP2 = dtk.p(jjdVarF0, "owner_slug");
                    int iP3 = dtk.p(jjdVarF0, "owner_username");
                    int iP4 = dtk.p(jjdVarF0, "list_name");
                    int iP5 = dtk.p(jjdVarF0, "description");
                    int iP6 = dtk.p(jjdVarF0, "privacy");
                    int iP7 = dtk.p(jjdVarF0, "item_count");
                    int iP8 = dtk.p(jjdVarF0, "followed_at");
                    int iP9 = dtk.p(jjdVarF0, "list_updated_at");
                    int iP10 = dtk.p(jjdVarF0, "poster_urls");
                    int iP11 = dtk.p(jjdVarF0, "new_items");
                    int iP12 = dtk.p(jjdVarF0, "locked_reason");
                    int iP13 = dtk.p(jjdVarF0, "list_type");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        String strL = jjdVarF0.L(iP);
                        String strL2 = jjdVarF0.L(iP2);
                        String strL3 = jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3);
                        String strL4 = jjdVarF0.L(iP4);
                        String strL5 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                        int i = iP6;
                        int i2 = iP5;
                        int i3 = iP10;
                        int i4 = iP9;
                        arrayList.add(new bm5(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6), (int) jjdVarF0.getLong(iP7), jjdVarF0.L(iP8), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), hi2.p(jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10)), (int) jjdVarF0.getLong(iP11), jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12), jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13)));
                        iP6 = i;
                        iP9 = i4;
                        iP10 = i3;
                        iP5 = i2;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT * FROM followed_lists ORDER BY followed_at DESC");
                try {
                    int iP14 = dtk.p(jjdVarF1, "list_backend_id");
                    int iP15 = dtk.p(jjdVarF1, "owner_slug");
                    int iP16 = dtk.p(jjdVarF1, "owner_username");
                    int iP17 = dtk.p(jjdVarF1, "list_name");
                    int iP18 = dtk.p(jjdVarF1, "description");
                    int iP19 = dtk.p(jjdVarF1, "privacy");
                    int iP20 = dtk.p(jjdVarF1, "item_count");
                    int iP21 = dtk.p(jjdVarF1, "followed_at");
                    int iP22 = dtk.p(jjdVarF1, "list_updated_at");
                    int iP23 = dtk.p(jjdVarF1, "poster_urls");
                    int iP24 = dtk.p(jjdVarF1, "new_items");
                    int iP25 = dtk.p(jjdVarF1, "locked_reason");
                    int iP26 = dtk.p(jjdVarF1, "list_type");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL6 = jjdVarF1.L(iP14);
                        String strL7 = jjdVarF1.L(iP15);
                        String strL8 = jjdVarF1.isNull(iP16) ? null : jjdVarF1.L(iP16);
                        String strL9 = jjdVarF1.L(iP17);
                        String strL10 = jjdVarF1.isNull(iP18) ? null : jjdVarF1.L(iP18);
                        int i5 = iP19;
                        int i6 = iP18;
                        int i7 = iP23;
                        int i8 = iP22;
                        arrayList2.add(new bm5(strL6, strL7, strL8, strL9, strL10, jjdVarF1.isNull(iP19) ? null : jjdVarF1.L(iP19), (int) jjdVarF1.getLong(iP20), jjdVarF1.L(iP21), jjdVarF1.isNull(iP22) ? null : jjdVarF1.L(iP22), hi2.p(jjdVarF1.isNull(iP23) ? null : jjdVarF1.L(iP23)), (int) jjdVarF1.getLong(iP24), jjdVarF1.isNull(iP25) ? null : jjdVarF1.L(iP25), jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26)));
                        iP19 = i5;
                        iP22 = i8;
                        iP23 = i7;
                        iP18 = i6;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
