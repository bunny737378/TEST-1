package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.data.worker.FollowedPeopleBirthdayWorker;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class hb2 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ CinopsysApp t;

    public /* synthetic */ hb2(CinopsysApp cinopsysApp, byte b) {
        this.q = b;
        this.t = cinopsysApp;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, ja3 ja3Var) {
        xb2 xb2Var;
        if (ja3Var instanceof xb2) {
            xb2Var = (xb2) ja3Var;
            int i = xb2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xb2Var.x = i - Integer.MIN_VALUE;
            } else {
                xb2Var = new xb2(this, ja3Var);
            }
        } else {
            xb2Var = new xb2(this, ja3Var);
        }
        Object obj = xb2Var.v;
        int i2 = xb2Var.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                zj7 zj7Var = this.t.F;
                if (zj7Var == null) {
                    e77.X("iconEntitlementReconciler");
                    throw null;
                }
                os6 os6Var = (os6) zj7Var.getValue();
                xb2Var.x = 1;
                Object objB = os6Var.b(xb2Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0("CinopsysApp", "Failed to reconcile the app icon", e2);
        }
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        CinopsysApp cinopsysApp = this.t;
        switch (b) {
            case 0:
                lpa lpaVar = new lpa(FollowedPeopleBirthdayWorker.class);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                lpaVar.c.j = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(linkedHashSet));
                mpa mpaVar = (mpa) ((lpa) lpaVar.e(k31.t, 30L, TimeUnit.SECONDS)).b();
                gck gckVarE = gck.e(cinopsysApp);
                gckVarE.getClass();
                gckVarE.d("followed_people_birthdays", y05.t, mpaVar);
                return woiVar;
            case 1:
                p37.e(cinopsysApp, (wv0) obj);
                return woiVar;
            case 2:
                return a(((Boolean) obj).booleanValue(), ja3Var);
            default:
                ((Boolean) obj).getClass();
                try {
                    ef8 ef8Var = SyncWorker.i;
                    uug.i(cinopsysApp);
                    break;
                } catch (Exception e) {
                    leg.g0("CinopsysApp", "Failed to schedule periodic sync", e);
                }
                return woiVar;
        }
    }
}
