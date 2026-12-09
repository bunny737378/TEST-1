package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class hb8 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ob8 y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hb8(ob8 ob8Var, wh9 wh9Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ob8Var;
        this.z = wh9Var;
        this.A = str;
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
        return ((hb8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                hb8 hb8Var = new hb8(this.y, this.z, this.A, ja3Var, (byte) 0);
                hb8Var.x = obj;
                return hb8Var;
            default:
                hb8 hb8Var2 = new hb8(this.y, this.z, this.A, ja3Var, (byte) 1);
                hb8Var2.x = obj;
                return hb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.A;
        wh9 wh9Var = this.z;
        ob8 ob8Var = this.y;
        boolean z = false;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT list_local_id FROM local_list_items\n        WHERE media_type = ?\n        AND backend_id = ?\n    ");
                try {
                    hi2 hi2Var = ob8Var.c;
                    jjdVarF0.A(1, hi2.j(wh9Var));
                    jjdVarF0.A(2, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM local_list_items\n            WHERE media_type = ?\n            AND backend_id = ?\n            AND list_local_id NOT IN (SELECT local_id FROM local_lists WHERE list_type IN ('auto', 'recommendations', 'recommendation', 'favorite', 'dynamic', 'external'))\n        )\n    ");
                try {
                    hi2 hi2Var2 = ob8Var.c;
                    jjdVarF1.A(1, wh9Var.name());
                    jjdVarF1.A(2, str);
                    if (jjdVarF1.Z() && ((int) jjdVarF1.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
