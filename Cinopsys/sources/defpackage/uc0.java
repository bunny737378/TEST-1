package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import com.cinopsys.movieshows.data.worker.CleanupWorker;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import com.cinopsys.movieshows.data.worker.FollowedPeopleBirthdayWorker;
import com.cinopsys.movieshows.data.worker.LocalBackupWorker;
import com.cinopsys.movieshows.data.worker.MirrorWorker;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import com.cinopsys.movieshows.data.worker.TokenRefreshWorker;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uc0 extends qt {
    public final ew0 i;

    public uc0(ew0 ew0Var) {
        ew0Var.getClass();
        this.i = ew0Var;
    }

    @Override // defpackage.qt
    public final o78 n(Context context, String str, WorkerParameters workerParameters) {
        Object next;
        et5 et5Var;
        f31 f31Var;
        o78 driveBackupWorker;
        o78 notificationCheckWorker;
        str.getClass();
        workerParameters.getClass();
        Iterator it = ((zy0) this.i.o.getValue()).c.m3.q.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!ual.G((kg2) ((Map.Entry) next).getKey()).getName().equals(str));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (et5Var = (et5) entry.getValue()) == null || (f31Var = (f31) et5Var.b()) == null) {
            return null;
        }
        switch (f31Var.a) {
            case 0:
                workerParameters.getClass();
                g31 g31Var = (g31) f31Var.b;
                ew0 ew0Var = (ew0) g31Var.a.getValue();
                p41 p41Var = (p41) g31Var.b.getValue();
                ew0Var.getClass();
                p41Var.getClass();
                return new BackgroundSyncWorker(context, workerParameters, ew0Var, p41Var);
            case 1:
                workerParameters.getClass();
                ih2 ih2Var = (ih2) ((kh2) f31Var.b).a.getValue();
                ih2Var.getClass();
                return new CleanupWorker(context, workerParameters, ih2Var);
            case 2:
                workerParameters.getClass();
                t12 t12Var = (t12) f31Var.b;
                c46 c46Var = (c46) t12Var.a.getValue();
                g71 g71Var = (g71) t12Var.b.getValue();
                n61 n61Var = (n61) t12Var.c.getValue();
                c46Var.getClass();
                g71Var.getClass();
                n61Var.getClass();
                driveBackupWorker = new DriveBackupWorker(context, workerParameters, c46Var, g71Var, n61Var);
                return driveBackupWorker;
            case 3:
                workerParameters.getClass();
                jm5 jm5Var = (jm5) ((kh2) f31Var.b).a.getValue();
                jm5Var.getClass();
                return new FollowedPeopleBirthdayWorker(context, workerParameters, jm5Var);
            case 4:
                workerParameters.getClass();
                gy0 gy0Var = (gy0) f31Var.b;
                s98 s98Var = (s98) ((ne4) gy0Var.t).getValue();
                l98 l98Var = (l98) ((ne4) gy0Var.u).getValue();
                g71 g71Var2 = (g71) ((ne4) gy0Var.v).getValue();
                n61 n61Var2 = (n61) ((ne4) gy0Var.w).getValue();
                s98Var.getClass();
                l98Var.getClass();
                g71Var2.getClass();
                n61Var2.getClass();
                driveBackupWorker = new LocalBackupWorker(context, workerParameters, s98Var, l98Var, g71Var2, n61Var2);
                return driveBackupWorker;
            case 5:
                workerParameters.getClass();
                pq6 pq6Var = (pq6) f31Var.b;
                hn9 hn9Var = (hn9) ((ne4) pq6Var.t).getValue();
                ip9 ip9Var = (ip9) ((v94) pq6Var.u).b();
                hn9Var.getClass();
                return new MirrorWorker(context, workerParameters, hn9Var, ip9Var);
            case 6:
                workerParameters.getClass();
                z23 z23Var = (z23) f31Var.b;
                wv0 wv0Var = (wv0) ((n37) z23Var.a).q;
                jga jgaVar = (jga) ((ne4) z23Var.b).getValue();
                jha jhaVar = (jha) ((ne4) z23Var.c).getValue();
                l0f l0fVar = (l0f) ((ne4) z23Var.d).getValue();
                jk3 jk3Var = (jk3) ((da0) z23Var.e).b();
                fha fhaVar = (fha) ((ne4) z23Var.f).getValue();
                ms0 ms0Var = (ms0) ((ne4) z23Var.g).getValue();
                fhb fhbVar = (fhb) ((ne4) z23Var.h).getValue();
                wv0Var.getClass();
                jgaVar.getClass();
                jhaVar.getClass();
                l0fVar.getClass();
                jk3Var.getClass();
                fhaVar.getClass();
                ms0Var.getClass();
                fhbVar.getClass();
                notificationCheckWorker = new NotificationCheckWorker(wv0Var, context, workerParameters, jgaVar, jhaVar, l0fVar, jk3Var, fhaVar, ms0Var, fhbVar);
                return notificationCheckWorker;
            case 7:
                workerParameters.getClass();
                y9e y9eVar = (y9e) f31Var.b;
                wv0 wv0Var2 = (wv0) ((n37) y9eVar.t).q;
                pug pugVar = (pug) ((hug) y9eVar.u).b();
                wv0Var2.getClass();
                notificationCheckWorker = new SyncWorker(wv0Var2, context, workerParameters, pugVar);
                return notificationCheckWorker;
            default:
                workerParameters.getClass();
                nph nphVar = (nph) ((kh2) f31Var.b).a.getValue();
                nphVar.getClass();
                return new TokenRefreshWorker(context, workerParameters, nphVar);
        }
    }
}
