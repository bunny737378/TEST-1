package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class s1j extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1j(long j, long j2, long j3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = j2;
        this.A = j3;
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
        return ((s1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                s1j s1jVar = new s1j(this.y, this.z, this.A, ja3Var, (byte) 0);
                s1jVar.x = obj;
                return s1jVar;
            default:
                s1j s1jVar2 = new s1j(this.y, this.z, this.A, ja3Var, (byte) 1);
                s1jVar2.x = obj;
                return s1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.A;
        long j2 = this.z;
        long j3 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT DISTINCT media_backend_id FROM watch_history\n        WHERE media_type = 'movie' AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND created_at >= ? AND NOT (pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?)\n    ");
                try {
                    jjdVarF0.e(1, j3);
                    jjdVarF0.e(2, j2);
                    jjdVarF0.e(3, j);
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
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT DISTINCT show_backend_id FROM watch_history\n        WHERE show_backend_id IS NOT NULL AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND created_at >= ? AND NOT (pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?)\n    ");
                try {
                    jjdVarF1.e(1, j3);
                    jjdVarF1.e(2, j2);
                    jjdVarF1.e(3, j);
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
