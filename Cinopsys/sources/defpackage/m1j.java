package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class m1j extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1j(String str, String str2, String str3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = str3;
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
        return ((m1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                m1j m1jVar = new m1j(this.y, this.z, this.A, ja3Var, (byte) 0);
                m1jVar.x = obj;
                return m1jVar;
            default:
                m1j m1jVar2 = new m1j(this.y, this.z, this.A, ja3Var, (byte) 1);
                m1jVar2.x = obj;
                return m1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.A;
        String str2 = this.z;
        String str3 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE media_backend_id = ?\n        AND media_type = ?\n        AND substr(watched_at, 1, 16) = substr(?, 1, 16)\n        AND provenance = 'LOCAL'\n        ORDER BY id\n    ");
                try {
                    jjdVarF0.A(1, str3);
                    jjdVarF0.A(2, str2);
                    jjdVarF0.A(3, str);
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
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE media_backend_id = ?\n        AND media_type = ?\n        AND substr(watched_at, 1, 16) = substr(?, 1, 16)\n        AND provenance IN ('SYNCED','UNKNOWN')\n        ORDER BY id\n    ");
                try {
                    jjdVarF1.A(1, str3);
                    jjdVarF1.A(2, str2);
                    jjdVarF1.A(3, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
