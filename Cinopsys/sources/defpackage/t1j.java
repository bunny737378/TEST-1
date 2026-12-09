package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class t1j extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1j(String str, long j, long j2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j;
        this.A = j2;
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
        return ((t1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                t1j t1jVar = new t1j(this.y, this.z, this.A, ja3Var, (byte) 0);
                t1jVar.x = obj;
                return t1jVar;
            default:
                t1j t1jVar2 = new t1j(this.y, this.z, this.A, ja3Var, (byte) 1);
                t1jVar2.x = obj;
                return t1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.A;
        long j2 = this.z;
        String str = this.y;
        boolean z = false;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT DISTINCT season_number || ':' || episode_number FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND season_number IS NOT NULL AND episode_number IS NOT NULL AND provenance IN ('LOCAL','UNBOUND','RESTORED') AND pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?");
                try {
                    jjdVarF0.A(1, str);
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
                jjd jjdVarF1 = bjdVar.f0("SELECT EXISTS(SELECT 1 FROM watch_history WHERE media_type = 'movie' AND media_backend_id = ? AND provenance IN ('LOCAL','UNBOUND','RESTORED') AND pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?)");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.e(2, j2);
                    jjdVarF1.e(3, j);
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
