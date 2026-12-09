package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import com.cinopsys.movieshows.data.worker.CleanupWorker;

/* JADX INFO: loaded from: classes.dex */
public final class vb2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb2(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((vb2) v((ja3) obj2, (sg5) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((vb2) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                return new vb2((CinopsysApp) obj2, ja3Var, (byte) 0);
            case 1:
                return new vb2((em1) obj2, ja3Var, (byte) 1);
            case 2:
                return new vb2((x96) obj2, ja3Var, (byte) 2);
            case 3:
                return new vb2((x87) obj2, ja3Var, (byte) 3);
            case 4:
                return new vb2((MainActivity) obj2, ja3Var, (byte) 4);
            case 5:
                return new vb2((x1a) obj2, ja3Var, (byte) 5);
            default:
                return new vb2((g4d) obj2, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                CinopsysApp cinopsysApp = (CinopsysApp) obj2;
                d26.N(obj);
                try {
                    ef8 ef8Var = CleanupWorker.h;
                    zsk.X(cinopsysApp);
                    break;
                } catch (Exception e) {
                    leg.g0("CinopsysApp", "Failed to schedule CleanupWorker", e);
                }
                try {
                    jn4.c0(cinopsysApp);
                    break;
                } catch (Exception e2) {
                    leg.g0("CinopsysApp", "Failed to schedule TokenRefreshWorker", e2);
                }
                try {
                    xe8 xe8Var = BackgroundSyncWorker.i;
                    xe8.B(cinopsysApp);
                    break;
                } catch (Exception e3) {
                    leg.g0("CinopsysApp", "Failed to schedule BackgroundSyncWorker", e3);
                }
                return woiVar;
            case 1:
                d26.N(obj);
                em1 em1Var = (em1) obj2;
                em1Var.a.setValue(Boolean.FALSE);
                em1Var.e = 0.0f;
                return woiVar;
            case 2:
                d26.N(obj);
                x96 x96Var = (x96) obj2;
                if (x96Var.F) {
                    x96Var.x1(true);
                }
                return woiVar;
            case 3:
                d26.N(obj);
                ((x87) obj2).c.incrementAndGet();
                return woiVar;
            case 4:
                d26.N(obj);
                j37 j37Var = ((MainActivity) obj2).n0;
                if (j37Var != null) {
                    j37Var.a();
                    return woiVar;
                }
                e77.X("installReferrerLink");
                throw null;
            case 5:
                d26.N(obj);
                joe joeVar = (joe) ((koe) ((x1a) obj2).i.getValue());
                return new Integer(joeVar.b.nativeGetCounterValue(joeVar.c));
            default:
                d26.N(obj);
                g4d g4dVar = (g4d) obj2;
                return Boolean.valueOf(g4dVar.l && g4dVar.b.d() != null);
        }
    }
}
