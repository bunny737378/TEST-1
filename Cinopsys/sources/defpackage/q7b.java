package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.SQLException;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q7b {
    public static jw6 a = null;
    public static jw6 b = null;
    public static jw6 c = null;
    public static final String d = "stats";
    public static jw6 e;
    public static jw6 f;

    public static final boolean A(IOException iOException) {
        if ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }

    public static final boolean B(jmb jmbVar) {
        return (jmbVar.q() || jmbVar.h || !jmbVar.d) ? false : true;
    }

    public static final boolean C(jmb jmbVar) {
        return !jmbVar.h && jmbVar.d;
    }

    public static final boolean D(jmb jmbVar) {
        return (jmbVar.q() || !jmbVar.h || jmbVar.d) ? false : true;
    }

    public static final boolean E(jmb jmbVar) {
        return jmbVar.h && !jmbVar.d;
    }

    public static int F(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, ry.n(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final void G(gt5 gt5Var, th9 th9Var, t3c t3cVar, et5 et5Var) {
        gt5Var.getClass();
        th9Var.getClass();
        t3cVar.getClass();
        if (et5Var != null && (t3cVar.d || t3cVar.e)) {
            et5Var.b();
        }
        pw7 pw7VarW = bn1.w();
        if (!t3cVar.f.isEmpty()) {
            pw7VarW.add(i0c.a);
        }
        if (!t3cVar.h.isEmpty()) {
            pw7VarW.add(new zzb(th9Var));
        }
        if (!t3cVar.g.isEmpty()) {
            pw7VarW.add(new e0c(th9Var));
        }
        ListIterator listIterator = bn1.n(pw7VarW).listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                return;
            } else {
                gt5Var.j(ow7Var.next());
            }
        }
    }

    public static final String H(String str) {
        return lra.p("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", str, "')");
    }

    public static final String I(ev1 ev1Var) {
        return lra.n(ev1Var.i, ev1Var.j, ev1Var.a, "_", "_");
    }

    public static final k3c J(lcc lccVar, th9 th9Var, a1a a1aVar, i1f i1fVar, et5 et5Var) {
        boolean z;
        t3c t3cVar;
        boolean z2;
        u3c u3cVar;
        lccVar.getClass();
        a1aVar.getClass();
        i1fVar.getClass();
        et5Var.getClass();
        boolean z3 = th9Var == th9.u;
        int i = th9Var == null ? -1 : l3c.a[th9Var.ordinal()];
        if (i != -1) {
            if (i == 1) {
                a1a a1aVar2 = a1a.t;
                t3c t3cVar2 = a1aVar == a1aVar2 ? lccVar.J0 : lccVar.K0;
                a1a a1aVar3 = a1a.q;
                u3c u3cVar2 = a1aVar == a1aVar3 ? u3c.q : null;
                z = a1aVar == a1aVar3 || a1aVar == a1aVar2;
                t3cVar = t3cVar2;
                z2 = false;
                u3cVar = u3cVar2;
            } else if (i == 2 || i == 3) {
                int iOrdinal = i1fVar.ordinal();
                if (iOrdinal == 0) {
                    t3cVar = z3 ? lccVar.O0 : lccVar.L0;
                } else if (iOrdinal != 1) {
                    t3cVar = z3 ? lccVar.Q0 : lccVar.N0;
                } else {
                    t3cVar = z3 ? lccVar.P0 : lccVar.M0;
                }
                int iOrdinal2 = i1fVar.ordinal();
                if (iOrdinal2 != 0) {
                    u3cVar = (iOrdinal2 != 1 || z3) ? null : u3c.v;
                } else {
                    u3cVar = z3 ? u3c.u : u3c.t;
                }
                i1f i1fVar2 = i1f.q;
                i1f i1fVar3 = i1f.u;
                z = i1fVar == i1fVar2 || i1fVar == i1f.t || i1fVar == i1fVar3;
                z2 = i1fVar == i1fVar3 && lccVar.I0;
            } else if (i != 4) {
                qp3.c();
                return null;
            }
            boolean z4 = th9Var == th9.q;
            List list = mp4.q;
            List list2 = z2 ? (List) et5Var.b() : list;
            List list3 = z4 ? lccVar.p1 : lccVar.q1;
            if (!z) {
                list3 = null;
            }
            if (list3 == null) {
                list3 = list;
            }
            mx6 mx6Var = z ? z4 ? lccVar.n1 : lccVar.l1 : null;
            if (mx6Var != null) {
                list = mx6Var;
            }
            return new k3c(th9Var, t3cVar, u3cVar, list2, list3, list, z);
        }
        return null;
    }

    public static final boolean K(t3c t3cVar) {
        return (!t3cVar.d && !t3cVar.e && t3cVar.f.isEmpty() && t3cVar.g.isEmpty() && t3cVar.h.isEmpty()) ? false : true;
    }

    public static final jw6 L(c1e c1eVar) {
        c1eVar.getClass();
        switch (c1eVar.ordinal()) {
            case 0:
                return rqh.z();
            case 1:
                return wj7.G();
            case 2:
                return wj7.G();
            case 3:
                return rqh.z();
            case 4:
                return wj7.G();
            case 5:
                return wj7.G();
            case 6:
                return dr4.J();
            case 7:
                return rqh.z();
            case 8:
                return wj7.G();
            case 9:
                return rqh.z();
            case 10:
                return wj7.G();
            default:
                qp3.c();
                return null;
        }
    }

    public static final int M(cyb cybVar) {
        cybVar.getClass();
        switch (cybVar.ordinal()) {
            case 0:
            case 1:
                return R.string.statistics;
            case 2:
                return R.string.streak_sheet_title;
            case 3:
                return R.string.screen_time;
            case 4:
                return R.string.stats_month_in_review;
            case 5:
                return R.string.profile_watch_history;
            case 6:
                return R.string.friends_activity;
            case 7:
                return R.string.profile_watched;
            case 8:
                return R.string.watchlist;
            case 9:
                return R.string.collection;
            case 10:
                return R.string.ratings;
            case 11:
                return R.string.favourites;
            case 12:
                return R.string.achievements_title;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return R.string.lists;
            case 14:
                return R.string.liked_lists;
            case 15:
                return R.string.notes;
            case 16:
                return R.string.comments;
            case 17:
                return R.string.followed_people_title;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final jw6 N() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Place", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 12.0f);
        q6bVarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        q6bVarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        q6bVarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        q6bVarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 10.2f);
        q6bVarI.d(18.0f, 6.57f, 15.35f, 4.0f, 12.0f, 4.0f);
        q6bVarI.m(-6.0f, 2.57f, -6.0f, 6.2f);
        q6bVarI.e(0.0f, 2.34f, 1.95f, 5.44f, 6.0f, 9.14f);
        q6bVarI.e(4.05f, -3.7f, 6.0f, -6.8f, 6.0f, -9.14f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 2.0f);
        q6bVarI.e(4.2f, 0.0f, 8.0f, 3.22f, 8.0f, 8.2f);
        q6bVarI.e(0.0f, 3.32f, -2.67f, 7.25f, -8.0f, 11.8f);
        q6bVarI.e(-5.33f, -4.55f, -8.0f, -8.48f, -8.0f, -11.8f);
        q6bVarI.d(4.0f, 5.22f, 7.8f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 O() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.PlayCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 2.0f);
        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 20.0f);
        q6bVarI.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        q6bVarI.m(3.59f, -8.0f, 8.0f, -8.0f);
        q6bVarI.m(8.0f, 3.59f, 8.0f, 8.0f);
        q6bVarI.l(16.41f, 20.0f, 12.0f, 20.0f);
        q6bVarI.c();
        q6bVarI.j(9.5f, 16.5f);
        q6bVarI.i(7.0f, -4.5f);
        q6bVarI.i(-7.0f, -4.5f);
        q6bVarI.n(16.5f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 P() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(17.65f, 6.35f);
        q6bVarI.e(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
        q6bVarI.e(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
        q6bVarI.d(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
        q6bVarI.e(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
        q6bVarI.e(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
        q6bVarI.e(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
        q6bVarI.e(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
        q6bVarI.e(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
        q6bVarI.d(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
        q6bVarI.e(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        q6bVarI.i(-1.51f, 1.51f);
        q6bVarI.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        q6bVarI.f(19.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.n(6.41f);
        q6bVarI.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        q6bVarI.i(-0.64f, 0.65f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 Q() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(15.5f, 14.0f);
        q6bVar.g(-0.79f);
        q6bVar.i(-0.28f, -0.27f);
        q6bVar.d(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        q6bVar.d(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        q6bVar.l(3.0f, 5.91f, 3.0f, 9.5f);
        q6bVar.l(5.91f, 16.0f, 9.5f, 16.0f);
        q6bVar.e(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        q6bVar.i(0.27f, 0.28f);
        q6bVar.o(0.79f);
        q6bVar.i(5.0f, 4.99f);
        q6bVar.h(20.49f, 19.0f);
        q6bVar.i(-4.99f, -5.0f);
        q6bVar.c();
        q6bVar.j(9.5f, 14.0f);
        q6bVar.d(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        q6bVar.l(7.01f, 5.0f, 9.5f, 5.0f);
        q6bVar.l(14.0f, 7.01f, 14.0f, 9.5f);
        q6bVar.l(11.99f, 14.0f, 9.5f, 14.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final int R(c1e c1eVar) {
        c1eVar.getClass();
        switch (c1eVar.ordinal()) {
            case 0:
                return R.string.profile_watched_shows;
            case 1:
                return R.string.profile_watched_movies;
            case 2:
                return R.string.watchlist_movies;
            case 3:
                return R.string.watchlist_shows;
            case 4:
                return R.string.collection;
            case 5:
                return R.string.profile_your_lists;
            case 6:
                return R.string.profile_watch_history;
            case 7:
                return R.string.watched;
            case 8:
                return R.string.watchlist;
            case 9:
                return R.string.watched;
            case 10:
                return R.string.watchlist;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final et5 S(et5 et5Var, boolean z, boolean z2, boolean z3) {
        if (!z) {
            return null;
        }
        if (z2 || z3) {
            return et5Var;
        }
        return null;
    }

    public static final boolean T(long j, jmb jmbVar) {
        long j2 = jmbVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat > ((float) ((int) (j >> 32)))) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) ((int) (j & 4294967295L))));
    }

    public static final boolean U(jmb jmbVar, long j, long j2) {
        int i = jmbVar.i == 1 ? 1 : 0;
        long j3 = jmbVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f2 = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f2;
        float f3 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f2;
        return (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat > f3) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((float) ((int) (j & 4294967295L))) + fIntBitsToFloat4);
    }

    public static final boolean V(vx5 vx5Var) {
        return vx5Var.b(new jac((byte) 29));
    }

    public static final String W(int i) {
        return (i == 404 || i == 405) ? "This list is no longer available. It may have been deleted or made private." : tb2.k(i, "Failed to load list (", ")");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:16:0x0044->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b7 -> B:55:0x0103). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x005b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object X(defpackage.w1j r18, java.util.List r19, long r20, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7b.X(w1j, java.util.List, long, la3):java.lang.Object");
    }

    public static /* synthetic */ Object Y(w1j w1jVar, List list, la3 la3Var) {
        gu3 gu3Var = gu3.a;
        return X(w1jVar, list, gu3.A(), la3Var);
    }

    public static final Double Z(src srcVar) {
        int iD = srcVar.d();
        Double dE = srcVar.e();
        if (dE == null) {
            dE = Double.valueOf(iD);
        }
        if (dE.doubleValue() > 0.0d) {
            return dE;
        }
        return null;
    }

    public static final void a(uc ucVar, Integer num, boolean z, String str, boolean z2, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        long jC;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1445044616);
        int i2 = i | (uu5Var2.e(ucVar.ordinal()) ? 4 : 2) | (uu5Var2.g(num) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.g(str) ? 2048 : 1024) | (uu5Var2.h(z2) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536) | (uu5Var2.g(sr9Var) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (i2 & 599187) != 599186)) {
            boolean z3 = str == null;
            float f2 = (z2 && z3) ? 1.0f : 0.45f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            float f3 = f2;
            rs6.a(cz1.h0(), ual.d0(R.string.cd_drag_handle, uu5Var2), ttf.p(sr9Var, 24.0f), wl2.c(0.4f, akd.n(uu5Var2).q), uu5Var2, 0, 0);
            sr9 sr9VarK = h8e.k(ttf.p(pr9Var, 36.0f), f3);
            jhd jhdVar = khd.a;
            if (z) {
                uu5Var2.i0(-1112764071);
                jC = wl2.c(0.5f, akd.n(uu5Var2).c);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1112665925);
                jC = wl2.c(0.5f, akd.n(uu5Var2).r);
                uu5Var2.r(false);
            }
            gjg.a(sr9VarK, jhdVar, jC, 0L, 0.0f, 0.0f, null, ul8.N(685101575, new uh(ucVar, z, (byte) 7), uu5Var2), uu5Var, 12582912, 120);
            sr9 sr9VarK2 = h8e.k(new xj7(1.0f, true), f3);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            r4h.b(k0(ucVar, uu5Var), null, akd.n(uu5Var).q, null, 0L, null, z ? po5.y : po5.x, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).j, uu5Var, 0, 0, 131002);
            uu5Var2 = uu5Var;
            if (str != null) {
                uu5Var2.i0(1965274505);
                r4h.b(str, null, wl2.c(0.6f, akd.n(uu5Var2).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, (i2 >> 9) & 14, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1965495008);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (num != null) {
                uu5Var2.i0(-1111313271);
                r4h.b(String.valueOf(num.intValue()), null, wl2.c(0.35f, akd.n(uu5Var2).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).n, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1111106346);
                uu5Var2.r(false);
            }
            lt4.g(z2 && z3, gt5Var, null, z3, uu5Var2, (i2 >> 12) & 112, 4);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(ucVar, num, z, str, z2, gt5Var, sr9Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02bd A[PHI: r14 r15
      0x02bd: PHI (r14v4 java.util.List) = (r14v3 java.util.List), (r14v5 java.util.List) binds: [B:101:0x0271, B:114:0x02bb] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:101:0x0271, B:114:0x02bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x02c1 A[LOOP:3: B:100:0x0263->B:117:0x02c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:176:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:183:0x03da  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:188:0x03eb A[LOOP:5: B:187:0x03e9->B:188:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x042d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0443  */
    /* JADX WARN: Code duplicated, block: B:225:0x02c9 A[EDGE_INSN: B:225:0x02c9->B:119:0x02c9 BREAK  A[LOOP:3: B:100:0x0263->B:117:0x02c1], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:188:0x03eb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [int] */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r41v0, types: [android.view.ViewStructure] */
    public static final void a0(ViewStructure viewStructure, ci7 ci7Var, AutofillId autofillId, String str, c1d c1dVar) {
        ?? r38;
        long j;
        long j2;
        char c2;
        long j3;
        boolean zBooleanValue;
        cu cuVar;
        b40 b40Var;
        yu yuVar;
        poh pohVar;
        hgd hgdVar;
        boolean z;
        p83 p83Var;
        Boolean bool;
        boolean z2;
        Integer num;
        Object obj;
        List list;
        Integer numValueOf;
        int i;
        int i2;
        int i3;
        int i4;
        ?? r15;
        String strF0;
        int size;
        String str2;
        int i5;
        String[] strArrD;
        String[] strArrD2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        cu cuVar2;
        poh pohVar2;
        b40 b40Var2;
        yu yuVar2;
        hgd hgdVar2;
        boolean z4;
        k8e k8eVar = i8e.a;
        k8e k8eVar2 = u7e.a;
        w7e w7eVarX = ci7Var.x();
        boolean z5 = true;
        if (w7eVarX != null) {
            y3a y3aVar = w7eVarX.q;
            j = 128;
            Object[] objArr = y3aVar.b;
            Object[] objArr2 = y3aVar.c;
            long[] jArr = y3aVar.a;
            j2 = 255;
            int length = jArr.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i9 = 0;
                cuVar2 = null;
                z = false;
                pohVar2 = null;
                b40Var2 = null;
                yuVar2 = null;
                p83Var = null;
                bool = null;
                hgdVar2 = null;
                z2 = false;
                num = null;
                obj = null;
                c2 = 7;
                while (true) {
                    long j4 = jArr[i9];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j4 & 255) < 128) {
                                int i12 = (i9 << 3) + i11;
                                Object obj2 = objArr[i12];
                                Object obj3 = objArr2[i12];
                                k8e k8eVar3 = (k8e) obj2;
                                if (e77.i(k8eVar3, i8e.s)) {
                                    obj3.getClass();
                                    cuVar2 = (cu) obj3;
                                } else if (e77.i(k8eVar3, i8e.a)) {
                                    obj3.getClass();
                                    String str3 = (String) ql2.M0((List) obj3);
                                    if (str3 != null) {
                                        viewStructure.setContentDescription(str3);
                                    }
                                } else if (e77.i(k8eVar3, i8e.r)) {
                                    obj3.getClass();
                                    p83Var = (p83) obj3;
                                } else if (e77.i(k8eVar3, i8e.t)) {
                                    obj3.getClass();
                                    yuVar2 = (yu) obj3;
                                } else if (e77.i(k8eVar3, i8e.H)) {
                                    obj3.getClass();
                                    b40Var2 = (b40) obj3;
                                } else if (e77.i(k8eVar3, i8e.l)) {
                                    obj3.getClass();
                                    viewStructure.setFocused(((Boolean) obj3).booleanValue());
                                } else if (e77.i(k8eVar3, i8e.T)) {
                                    obj3.getClass();
                                    num = (Integer) obj3;
                                } else if (e77.i(k8eVar3, i8e.O)) {
                                    z2 = z5;
                                } else if (e77.i(k8eVar3, i8e.o)) {
                                    obj3.getClass();
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                } else if (e77.i(k8eVar3, i8e.A)) {
                                    obj3.getClass();
                                    hgdVar2 = (hgd) obj3;
                                } else if (e77.i(k8eVar3, i8e.L)) {
                                    obj3.getClass();
                                    bool = (Boolean) obj3;
                                } else if (e77.i(k8eVar3, i8e.M)) {
                                    obj3.getClass();
                                    pohVar2 = (poh) obj3;
                                } else if (e77.i(k8eVar3, u7e.b)) {
                                    viewStructure.setClickable(z5);
                                } else if (e77.i(k8eVar3, u7e.c)) {
                                    viewStructure.setLongClickable(z5);
                                } else if (e77.i(k8eVar3, u7e.w)) {
                                    viewStructure.setFocusable(z5);
                                } else if (e77.i(k8eVar3, u7e.k)) {
                                    z = z5;
                                }
                                z4 = z5;
                                if (Build.VERSION.SDK_INT >= 34 && e77.i(k8eVar3, d26.e)) {
                                    obj = obj3;
                                }
                            } else {
                                z4 = z5;
                            }
                            j4 >>= 8;
                            i11++;
                            z5 = z4;
                        }
                        z3 = z5;
                        z3 = z3;
                        if (i10 != 8) {
                            break;
                        }
                    } else {
                        z3 = z5 ? 1 : 0;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    z5 = z3 ? 1 : 0;
                }
            } else {
                z3 = true;
                c2 = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                cuVar2 = null;
                z = false;
                pohVar2 = null;
                b40Var2 = null;
                yuVar2 = null;
                p83Var = null;
                bool = null;
                hgdVar2 = null;
                z2 = false;
                num = null;
                obj = null;
            }
            cuVar = cuVar2;
            pohVar = pohVar2;
            b40Var = b40Var2;
            yuVar = yuVar2;
            hgdVar = hgdVar2;
            r38 = z3;
        } else {
            r38 = 1;
            j = 128;
            j2 = 255;
            c2 = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            cuVar = null;
            b40Var = null;
            yuVar = null;
            pohVar = null;
            hgdVar = null;
            z = false;
            p83Var = null;
            bool = null;
            z2 = false;
            num = null;
            obj = null;
        }
        w7e w7eVarX2 = ci7Var.x();
        if (w7eVarX2 != null && w7eVarX2.u && !w7eVarX2.v) {
            w7e w7eVar = new w7e();
            w7eVar.u = w7eVarX2.u;
            w7eVar.v = w7eVarX2.v;
            w7eVar.q.j(w7eVarX2.q);
            p3a p3aVar = new p3a(((g4a) ci7Var.o()).q.u);
            p3aVar.d(ci7Var.o());
            while (p3aVar.k()) {
                ci7 ci7Var2 = (ci7) p3aVar.m(p3aVar.b - 1);
                w7e w7eVarX3 = ci7Var2.x();
                if (w7eVarX3 != null && !w7eVarX3.u) {
                    w7eVar.f(w7eVarX3);
                    if (!w7eVarX3.v) {
                        p3aVar.d(ci7Var2.o());
                    }
                }
            }
            w7eVarX2 = w7eVar;
        }
        if (w7eVarX2 != null) {
            y3a y3aVar2 = w7eVarX2.q;
            Object[] objArr3 = y3aVar2.b;
            Object[] objArr4 = y3aVar2.c;
            long[] jArr2 = y3aVar2.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i13 = 8;
                list = null;
                int i14 = 0;
                while (true) {
                    long j5 = jArr2[i14];
                    long[] jArr3 = jArr2;
                    Object[] objArr5 = objArr3;
                    if ((((~j5) << c2) & j5 & j3) == j3) {
                        i6 = i14;
                        if (i6 != length2) {
                            break;
                            break;
                        } else {
                            i14 = i6 + 1;
                            objArr3 = objArr5;
                            jArr2 = jArr3;
                        }
                    } else {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j5 & j2) < j) {
                                int i17 = (i14 << 3) + i16;
                                Object obj4 = objArr5[i17];
                                Object obj5 = objArr4[i17];
                                i8 = i13;
                                k8e k8eVar4 = (k8e) obj4;
                                i7 = i16;
                                if (e77.i(k8eVar4, i8e.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (e77.i(k8eVar4, i8e.D)) {
                                    obj5.getClass();
                                    list = (List) obj5;
                                }
                            } else {
                                i7 = i16;
                                i8 = i13;
                            }
                            j5 >>= i8;
                            i16 = i7 + 1;
                            i13 = i8;
                        }
                        if (i15 != i13) {
                            break;
                        }
                        i6 = i14;
                        if (i6 != length2) {
                            break;
                        }
                        i14 = i6 + 1;
                        objArr3 = objArr5;
                        jArr2 = jArr3;
                    }
                }
            } else {
                list = null;
            }
        } else {
            list = null;
        }
        Integer numValueOf2 = Integer.valueOf(ci7Var.t);
        if (ci7Var.v() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        bs.H(viewStructure, autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (cuVar != null) {
            numValueOf = Integer.valueOf(cuVar.a);
        } else if (z) {
            numValueOf = Integer.valueOf((int) r38);
        } else {
            numValueOf = pohVar != null ? 2 : null;
        }
        if (numValueOf != null) {
            bs.I(viewStructure, numValueOf.intValue());
        }
        if (b40Var != null) {
            bs.J(viewStructure, bs.m(b40Var.t));
        }
        if (yuVar != null) {
            bs.J(viewStructure, yuVar.a);
        }
        if (p83Var != null && (strArrD2 = jz1.D(p83Var)) != null) {
            bs.G(viewStructure, strArrD2);
        }
        ci7 ci7Var3 = (ci7) c1dVar.a.b(ci7Var.t);
        if (ci7Var3 == null || ci7Var3.y == -4) {
            i = 0;
        } else {
            px6 px6Var = c1dVar.c;
            int iD = c1dVar.d(ci7Var3);
            long[] jArr4 = (long[]) px6Var.c;
            long j6 = jArr4[iD];
            long j7 = jArr4[iD + 1];
            int i18 = (int) (j6 >> 32);
            int i19 = (int) j6;
            i = 0;
            viewStructure.setDimens(i18, i19, 0, 0, ((int) (j7 >> 32)) - i18, ((int) j7) - i19);
        }
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (pohVar != null) {
            viewStructure.setCheckable(r38);
            viewStructure.setChecked(pohVar == poh.q ? 1 : i);
        } else if (bool != null && (hgdVar == null || hgdVar.a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        p83.a.getClass();
        String str4 = (String) ze0.N0(jz1.D(l83.b));
        if (p83Var != null && (strArrD = jz1.D(p83Var)) != null) {
            boolean zV0 = ze0.v0(strArrD, str4);
            i2 = 1;
            if (zV0) {
                i3 = 1;
            }
            if (z2 && i3 == 0) {
                i4 = i;
            } else {
                i4 = i2;
            }
            if (i4 == 0 || zBooleanValue) {
                r15 = i2;
            } else {
                r15 = i;
            }
            bs.L(viewStructure, r15);
            viewStructure.setVisibility(((gca) ci7Var.Y.e).z1() ? 4 : i);
            if (list != null) {
                size = list.size();
                str2 = "";
                for (i5 = i; i5 < size; i5++) {
                    str2 = ((Object) str2) + ((b40) list.get(i5)).t + "\n";
                }
                viewStructure.setText(str2);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((g4a) ci7Var.o()).isEmpty() && hgdVar != null && (strF0 = ick.F0(hgdVar.a)) != null) {
                viewStructure.setClassName(strF0);
            }
            if (z) {
                viewStructure.setClassName("android.widget.EditText");
                if (Build.VERSION.SDK_INT >= 28 && num != null) {
                    l50.z(viewStructure, num.intValue());
                }
                if (i4 != 0) {
                    bs.O(viewStructure);
                }
            }
            if (Build.VERSION.SDK_INT >= 35 || obj == null) {
            }
            w46.o();
            return;
        }
        i2 = 1;
        i3 = i;
        if (z2) {
            i4 = i2;
        } else {
            i4 = i2;
        }
        if (i4 == 0) {
            r15 = i2;
        } else {
            r15 = i2;
        }
        bs.L(viewStructure, r15);
        viewStructure.setVisibility(((gca) ci7Var.Y.e).z1() ? 4 : i);
        if (list != null) {
            size = list.size();
            str2 = "";
            while (i5 < size) {
                str2 = ((Object) str2) + ((b40) list.get(i5)).t + "\n";
            }
            viewStructure.setText(str2);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((g4a) ci7Var.o()).isEmpty()) {
            viewStructure.setClassName(strF0);
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28) {
                l50.z(viewStructure, num.intValue());
            }
            if (i4 != 0) {
                bs.O(viewStructure);
            }
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static final void b(int i, uu5 uu5Var, String str) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1361830589);
        int i2 = i | (uu5Var.g(str) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarF0 = leg.F0(ttf.d(pr9.q, 1.0f), 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, i2 & 14, 0, 130042);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 15);
        }
    }

    public static final long b0(jmb jmbVar) {
        return d0(jmbVar, false);
    }

    public static final void c(et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2 = et5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(986350758);
        int i2 = i | (uu5Var2.i(et5Var2) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            String strD0 = ual.d0(R.string.error_generic, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
            et5Var2 = et5Var;
            rpe.j(et5Var2, null, false, null, null, null, null, null, null, pyk.U, uu5Var2, (i2 & 14) | 805306368, 510);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var2, i, (byte) 26);
        }
    }

    public static final long c0(jmb jmbVar) {
        return d0(jmbVar, true);
    }

    public static final void d(t3c t3cVar, float f2, et5 et5Var, uu5 uu5Var, int i) {
        cz2 cz2VarN;
        uu5Var.k0(121664619);
        int i2 = (uu5Var.g(t3cVar) ? 4 : 2) | i | (uu5Var.d(f2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zK = K(t3cVar);
            String strD0 = ual.d0(zK ? R.string.smart_list_no_results : R.string.no_results_found, uu5Var);
            if (zK) {
                uu5Var.i0(-441382366);
                cz2VarN = ul8.N(1408857756, new a6(et5Var, (byte) 19), uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-441263109);
                uu5Var.r(false);
                cz2VarN = null;
            }
            up4.a(strD0, f2, null, cz2VarN, uu5Var, i2 & 112, 4);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hm((Object) t3cVar, f2, (Object) et5Var, i, (byte) 3);
        }
    }

    public static final long d0(jmb jmbVar, boolean z) {
        long jH = rma.h(jmbVar.c, jmbVar.g);
        if (z || !jmbVar.q()) {
            return jH;
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x036b  */
    /* JADX WARN: Code duplicated, block: B:159:0x036d  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d2 A[PHI: r13
      0x03d2: PHI (r13v28 int) = (r13v6 int), (r13v6 int), (r13v29 int), (r13v30 int), (r13v33 int) binds: [B:196:0x03d5, B:198:0x03df, B:193:0x03d1, B:191:0x03ce, B:170:0x0389] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:199:0x03e1 A[PHI: r13
      0x03e1: PHI (r13v7 int) = (r13v6 int), (r13v30 int), (r13v33 int) binds: [B:198:0x03df, B:191:0x03ce, B:170:0x0389] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:219:0x0438  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(final a1a a1aVar, final s4c s4cVar, lcc lccVar, final do7 do7Var, final ml7 ml7Var, final float f2, final et5 et5Var, final ut5 ut5Var, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final et5 et5Var2, final gt5 gt5Var4, uu5 uu5Var, final int i) {
        final lcc lccVar2;
        byte b2;
        boolean z;
        int i2;
        int i3;
        t3c t3cVar;
        final boolean z2;
        boolean zIsEmpty;
        uu5 uu5Var2 = uu5Var;
        s4cVar.getClass();
        lccVar.getClass();
        t3c t3cVar2 = lccVar.K0;
        deb debVar = lccVar.u1;
        t3c t3cVar3 = lccVar.J0;
        Object obj = lccVar.E;
        Object obj2 = lccVar.c;
        boolean z3 = lccVar.a;
        Object obj3 = lccVar.b;
        boolean z4 = lccVar.y0;
        v2 v2Var = lccVar.n;
        do7Var.getClass();
        ml7Var.getClass();
        et5Var.getClass();
        ut5Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        et5Var2.getClass();
        gt5Var4.getClass();
        uu5Var2.k0(-1042428080);
        int i4 = i | (uu5Var2.e(a1aVar.ordinal()) ? 4 : 2) | (uu5Var2.e(s4cVar.ordinal()) ? 32 : 16) | (uu5Var2.g(lccVar) ? 256 : 128) | (uu5Var2.g(do7Var) ? 2048 : 1024) | (uu5Var2.g(ml7Var) ? 16384 : 8192) | (uu5Var2.d(f2) ? 131072 : 65536) | (uu5Var2.i(et5Var) ? 1048576 : 524288) | (uu5Var2.i(ut5Var) ? 8388608 : 4194304) | (uu5Var2.i(gt5Var) ? 67108864 : 33554432) | (uu5Var2.i(gt5Var2) ? 536870912 : 268435456);
        int i5 = (uu5Var2.i(gt5Var3) ? (char) 4 : (char) 2) | (uu5Var2.i(et5Var2) ? ' ' : (char) 16) | (uu5Var2.i(gt5Var4) ? (char) 256 : (char) 128);
        if (uu5Var2.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            final boolean z5 = ((a3g) uu5Var2.k(zc8.a)).d;
            whc whcVarO0 = leg.O0(uu5Var2);
            boolean z6 = lccVar.m0 == th9.q && lccVar.o0 == a1aVar;
            byte b3 = 0;
            final wch wchVarA0 = h6e.A0(ech.q, (do7Var.i.a() || ml7Var.g.a()) ? false : true, z6, null, uu5Var, 6, 8);
            final kpi kpiVarE = jpi.e(0, 2, uu5Var, z6 && a1aVar != a1a.u);
            m9 m9VarA = kpiVarE.a();
            boolean zG = uu5Var.g(kpiVarE) | ((i4 & 3670016) == 1048576);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            ja3 ja3Var = null;
            if (zG || objT == jy1Var) {
                objT = new lac(kpiVarE, et5Var, ja3Var, b3);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, m9VarA);
            if (s4cVar == s4c.q) {
                uu5Var.i0(1935174042);
                b2 = 9;
                h6e.x(wchVarA0.a(), do7Var, uu5Var, (i4 >> 6) & 112);
                uu5Var.r(false);
            } else {
                b2 = 9;
                uu5Var.i0(1935235546);
                h6e.w(wchVarA0.a(), ml7Var, uu5Var, (i4 >> 9) & 112);
                uu5Var.r(false);
            }
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            boolean z7 = (i5 & 896) == 256;
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == jy1Var) {
                objT2 = new n9c(gt5Var4, b3);
                uu5Var.t0(objT2);
            }
            final gt5 gt5Var5 = (gt5) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new mzf();
                uu5Var.t0(objT3);
            }
            final mzf mzfVar = (mzf) objT3;
            boolean zG2 = uu5Var.g(obj3) | uu5Var.g(t3cVar3) | uu5Var.g(lccVar.T0) | uu5Var.g(debVar) | uu5Var.h(z3);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == jy1Var) {
                objT4 = gzf.a(new u9c(lccVar, (byte) 6));
                uu5Var.t0(objT4);
            }
            final d5g d5gVar = (d5g) objT4;
            boolean zG3 = uu5Var.g(obj2) | uu5Var.g(t3cVar2) | uu5Var.g(lccVar.U0) | uu5Var.g(debVar) | uu5Var.h(z3);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == jy1Var) {
                objT5 = gzf.a(new u9c(lccVar, (byte) 7));
                uu5Var.t0(objT5);
            }
            final d5g d5gVar2 = (d5g) objT5;
            boolean zG4 = uu5Var.g(v2Var) | uu5Var.g(lccVar.q);
            Object objT6 = uu5Var.T();
            if (zG4 || objT6 == jy1Var) {
                objT6 = gzf.a(new u9c(lccVar, (byte) 8));
                uu5Var.t0(objT6);
            }
            final d5g d5gVar3 = (d5g) objT6;
            boolean zG5 = uu5Var.g(obj) | uu5Var.g(lccVar.L) | uu5Var.h(z3);
            Object objT7 = uu5Var.T();
            if (zG5 || objT7 == jy1Var) {
                objT7 = gzf.a(new u9c(lccVar, b2));
                uu5Var.t0(objT7);
            }
            final d5g d5gVar4 = (d5g) objT7;
            int iOrdinal = a1aVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        if (r1 != 0 && !lccVar.p.f()) {
                            if (!r1.isEmpty() && !r1.isEmpty()) {
                                Iterator<E> it = v2Var.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!((k0) ((xw1) it.next()).b).isEmpty()) {
                                        }
                                    } else if (z4) {
                                    }
                                }
                            } else if (z4) {
                            }
                            z = false;
                        }
                        z = true;
                    } else if (iOrdinal != 3) {
                        qp3.c();
                        return;
                    } else if (obj == null || (((k0) obj).isEmpty() && z4)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (r2 == 0 || (((k0) obj3).isEmpty() && z4)) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (obj2 == null || (((k0) obj2).isEmpty() && z4)) {
                z = true;
            } else {
                z = false;
            }
            int iOrdinal2 = a1aVar.ordinal();
            if (iOrdinal2 == 0) {
                i2 = 1;
                if (obj2 == null || !((k0) obj2).isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = i2;
                }
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 == 2) {
                    if (r1 != 0) {
                        if (!r1.isEmpty() && !r1.isEmpty()) {
                            Iterator<E> it2 = r1.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!((k0) ((xw1) it2.next()).b).isEmpty()) {
                                    }
                                }
                            }
                        }
                        i3 = 1;
                    }
                    i2 = 1;
                } else if (iOrdinal2 != 3) {
                    qp3.c();
                    return;
                } else if (obj != null) {
                    i2 = 1;
                    if (((k0) obj).isEmpty()) {
                        i3 = i2;
                    } else {
                        i3 = 0;
                    }
                }
                i3 = 0;
                i2 = 1;
            } else {
                if (r2 != 0) {
                    i2 = 1;
                    if (r2.isEmpty()) {
                        i3 = i2;
                    }
                } else {
                    i2 = 1;
                }
                i3 = 0;
            }
            int iOrdinal3 = a1aVar.ordinal();
            if (iOrdinal3 != 0) {
                t3cVar = iOrdinal3 != i2 ? new t3c(null, null, false, null, null, null, 255) : t3cVar3;
            } else {
                t3cVar = t3cVar2;
            }
            if (i3 != 0 || (t3cVar.c.length() <= 0 && !K(t3cVar))) {
                z2 = false;
            } else {
                int iOrdinal4 = a1aVar.ordinal();
                if (iOrdinal4 != 0) {
                    zIsEmpty = iOrdinal4 != 1 ? false : ((List) d5gVar.getValue()).isEmpty();
                } else {
                    zIsEmpty = ((List) d5gVar2.getValue()).isEmpty();
                }
                if (zIsEmpty) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            final boolean z8 = i3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarN0 = leg.N0(ttf.d(pr9Var, 1.0f), lccVar.c0, whcVarO0, false, et5Var2, 12);
            rg1 rg1Var = xe8.u;
            boolean z9 = z;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            final t3c t3cVar4 = t3cVar;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarN0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z10 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z10) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            Boolean boolValueOf = Boolean.valueOf(z9);
            tji tjiVarO0 = ayc.o0(300, 0, null, 6);
            lccVar2 = lccVar;
            vt5 vt5Var = new vt5() { // from class: hac
                @Override // defpackage.vt5
                public final Object g(Object obj4, Object obj5, Object obj6) {
                    boolean z11;
                    int i6;
                    int i7;
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    uu5 uu5Var3 = (uu5) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.h(zBooleanValue) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        pr9 pr9Var2 = pr9.q;
                        final float f3 = f2;
                        final a1a a1aVar2 = a1aVar;
                        s4c s4cVar2 = s4cVar;
                        jy1 jy1Var2 = a13.a;
                        if (zBooleanValue) {
                            uu5Var3.i0(-216245697);
                            sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                            WeakHashMap weakHashMap = mak.w;
                            s1b s1bVarM = leg.M(0.0f, f3 + 8.0f + 0.0f, 0.0f, nal.c(e9e.j(uu5Var3).e, uu5Var3).a() + 80.0f + 0.0f, 5);
                            boolean zE = uu5Var3.e(a1aVar2.ordinal()) | uu5Var3.e(s4cVar2.ordinal());
                            Object objT8 = uu5Var3.T();
                            if (zE || objT8 == jy1Var2) {
                                objT8 = new xva(a1aVar2, s4cVar2, (byte) 12);
                                uu5Var3.t0(objT8);
                            }
                            gk7.b(sr9VarD, null, s1bVarM, null, null, null, false, null, null, (gt5) objT8, uu5Var3, 12582918, 0, 890);
                            uu5Var3.r(false);
                        } else if (z2) {
                            uu5Var3.i0(-1392412086);
                            gt5 gt5Var6 = gt5Var4;
                            boolean zG6 = uu5Var3.g(gt5Var6);
                            t3c t3cVar5 = t3cVar4;
                            boolean zG7 = zG6 | uu5Var3.g(t3cVar5) | uu5Var3.e(a1aVar2.ordinal());
                            Object objT9 = uu5Var3.T();
                            if (zG7 || objT9 == jy1Var2) {
                                objT9 = new zi9(gt5Var6, t3cVar5, a1aVar2, (byte) 24);
                                uu5Var3.t0(objT9);
                            }
                            q7b.d(t3cVar5, f3, (et5) objT9, uu5Var3, 0);
                            uu5Var3.r(false);
                        } else if (z8) {
                            uu5Var3.i0(-1392396017);
                            int iOrdinal5 = a1aVar2.ordinal();
                            if (iOrdinal5 == 0) {
                                i6 = -1392390205;
                                i7 = R.string.empty_movie_watchlist;
                            } else if (iOrdinal5 == 1) {
                                i6 = -1392393246;
                                i7 = R.string.empty_watched_movies;
                            } else if (iOrdinal5 == 2) {
                                i6 = -1392387165;
                                i7 = R.string.empty_calendar_movies;
                            } else {
                                if (iOrdinal5 != 3) {
                                    throw q8k.g(-1392394897, uu5Var3, false);
                                }
                                i6 = -1392384162;
                                i7 = R.string.no_dropped_items;
                            }
                            up4.a(cg5.l(uu5Var3, i6, i7, uu5Var3, false), f3, null, a1aVar2 != a1a.v ? f81.O : null, uu5Var3, 0, 4);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-212871192);
                            int iOrdinal6 = s4cVar2.ordinal();
                            final kpi kpiVar = kpiVarE;
                            final wch wchVar = wchVarA0;
                            final d5g d5gVar5 = d5gVar;
                            final lcc lccVar3 = lccVar2;
                            final gt5 gt5Var7 = gt5Var5;
                            final a6a a6aVar2 = a6aVar;
                            final ut5 ut5Var2 = ut5Var;
                            final gt5 gt5Var8 = gt5Var;
                            final d5g d5gVar6 = d5gVar2;
                            final d5g d5gVar7 = d5gVar3;
                            final gt5 gt5Var9 = gt5Var2;
                            final d5g d5gVar8 = d5gVar4;
                            final gt5 gt5Var10 = gt5Var3;
                            final mzf mzfVar2 = mzfVar;
                            if (iOrdinal6 != 0) {
                                if (iOrdinal6 != 1 && iOrdinal6 != 2) {
                                    throw q8k.g(-1392340134, uu5Var3, false);
                                }
                                uu5Var3.i0(-1392354023);
                                ggc ggcVarA = f4c.b.a(Boolean.valueOf(s4cVar2 == s4c.u));
                                final ml7 ml7Var2 = ml7Var;
                                ick.c(ggcVarA, ul8.N(-1963650034, new ut5() { // from class: y9c
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj7, Object obj8) {
                                        uu5 uu5Var4 = (uu5) obj7;
                                        int iIntValue2 = ((Integer) obj8).intValue();
                                        if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            v56 v56Var = new v56(v8k.e(uu5Var4));
                                            sr9 sr9VarD2 = ttf.d(pr9.q, 1.0f);
                                            float f4 = f3 + 8.0f + 0.0f;
                                            WeakHashMap weakHashMap2 = mak.w;
                                            s1b s1bVar = new s1b(16.0f, f4, 16.0f, nal.c(e9e.j(uu5Var4).e, uu5Var4).a() + 80.0f + 0.0f);
                                            ee0 ee0Var = new ee0(12.0f, true, new ds());
                                            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                                            final kpi kpiVar2 = kpiVar;
                                            boolean zG8 = uu5Var4.g(kpiVar2);
                                            final wch wchVar2 = wchVar;
                                            boolean zG9 = zG8 | uu5Var4.g(wchVar2);
                                            final a1a a1aVar3 = a1aVar2;
                                            boolean zE2 = zG9 | uu5Var4.e(a1aVar3.ordinal());
                                            final d5g d5gVar9 = d5gVar5;
                                            boolean zG10 = zE2 | uu5Var4.g(d5gVar9);
                                            final lcc lccVar4 = lccVar3;
                                            boolean zG11 = zG10 | uu5Var4.g(lccVar4);
                                            final gt5 gt5Var11 = gt5Var7;
                                            boolean zG12 = zG11 | uu5Var4.g(gt5Var11);
                                            final a6a a6aVar3 = a6aVar2;
                                            boolean zI = zG12 | uu5Var4.i(a6aVar3);
                                            final ut5 ut5Var3 = ut5Var2;
                                            boolean zG13 = zI | uu5Var4.g(ut5Var3);
                                            final gt5 gt5Var12 = gt5Var8;
                                            boolean zG14 = zG13 | uu5Var4.g(gt5Var12);
                                            final d5g d5gVar10 = d5gVar6;
                                            boolean zG15 = zG14 | uu5Var4.g(d5gVar10);
                                            final d5g d5gVar11 = d5gVar7;
                                            boolean zG16 = zG15 | uu5Var4.g(d5gVar11);
                                            final gt5 gt5Var13 = gt5Var9;
                                            boolean zG17 = zG16 | uu5Var4.g(gt5Var13);
                                            final d5g d5gVar12 = d5gVar8;
                                            boolean zG18 = zG17 | uu5Var4.g(d5gVar12);
                                            final gt5 gt5Var14 = gt5Var10;
                                            boolean zG19 = zG18 | uu5Var4.g(gt5Var14);
                                            Object objT10 = uu5Var4.T();
                                            if (zG19 || objT10 == a13.a) {
                                                final mzf mzfVar3 = mzfVar2;
                                                gt5 gt5Var15 = new gt5() { // from class: aac
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // defpackage.gt5
                                                    public final Object j(Object obj9) {
                                                        nk7 nk7Var = (nk7) obj9;
                                                        nk7Var.getClass();
                                                        kpi kpiVar3 = kpiVar2;
                                                        byte b4 = 21;
                                                        byte b5 = 3;
                                                        if (kpiVar3.a() != null) {
                                                            nk7.s0(nk7Var, "unlock_slot", new i8c((byte) 21), new cz2(-2044731936, true, new ty9(kpiVar3, (byte) 3)), 4);
                                                        }
                                                        wch wchVar3 = wchVar2;
                                                        if (wchVar3.a() != null) {
                                                            nk7.s0(nk7Var, "tip_slot", new i8c((byte) 25), new cz2(1505911049, true, new p9c(wchVar3, b5)), 4);
                                                        }
                                                        int iOrdinal7 = a1aVar3.ordinal();
                                                        lcc lccVar5 = lccVar4;
                                                        gt5 gt5Var16 = gt5Var11;
                                                        a6a a6aVar4 = a6aVar3;
                                                        ut5 ut5Var4 = ut5Var3;
                                                        gt5 gt5Var17 = gt5Var12;
                                                        if (iOrdinal7 == 0) {
                                                            i8c i8cVar = new i8c((byte) 28);
                                                            d5g d5gVar13 = d5gVar10;
                                                            nk7.s0(nk7Var, "watchlist_all_header", i8cVar, new cz2(-981025254, true, new bac(lccVar5, gt5Var16, d5gVar13, (byte) 7)), 4);
                                                            if (!lccVar5.k1.contains(y0e.t)) {
                                                                List list = (List) d5gVar13.getValue();
                                                                nk7Var.t0(list.size(), new uib(new i8c((byte) 29), list, b4), null, new w7a(list, (byte) 28), new cz2(-1117249557, true, new rac(list, lccVar5, a6aVar4, ut5Var4, gt5Var17, (byte) 0)));
                                                            }
                                                        } else if (iOrdinal7 == 1) {
                                                            i8c i8cVar2 = new i8c((byte) 26);
                                                            d5g d5gVar14 = d5gVar9;
                                                            nk7.s0(nk7Var, "watched_header", i8cVar2, new cz2(1822896035, true, new bac(lccVar5, gt5Var16, d5gVar14, (byte) 6)), 4);
                                                            if (!lccVar5.k1.contains(y0e.q)) {
                                                                List list2 = (List) d5gVar14.getValue();
                                                                nk7Var.t0(list2.size(), new uib(new i8c((byte) 27), list2, (byte) 20), null, new w7a(list2, (byte) 27), new cz2(-1117249557, true, new rac(list2, lccVar5, a6aVar4, ut5Var4, gt5Var17, (byte) 1)));
                                                            }
                                                        } else if (iOrdinal7 == 2) {
                                                            a6a a6aVar5 = a6aVar4;
                                                            List<xw1> list3 = (List) d5gVar11.getValue();
                                                            if (list3 != null) {
                                                                for (xw1 xw1Var : list3) {
                                                                    String strName = xw1Var.a.name();
                                                                    Boolean bool = Boolean.TRUE;
                                                                    mzf mzfVar4 = mzfVar3;
                                                                    boolean zBooleanValue2 = ((Boolean) mzfVar4.getOrDefault(strName, bool)).booleanValue();
                                                                    byte b6 = 22;
                                                                    nk7.s0(nk7Var, bjb.p("calendar_section_", strName), new i8c((byte) 22), new cz2(138942683, true, new cac(xw1Var, zBooleanValue2, strName, mzfVar4, (byte) 2)), 4);
                                                                    if (zBooleanValue2) {
                                                                        mx6 mx6Var = xw1Var.b;
                                                                        bj9 bj9Var = new bj9(strName, (byte) 12);
                                                                        nk7Var.t0(((k0) mx6Var).b(), new uib(bj9Var, mx6Var, b6), null, new nv1(mx6Var, (byte) 16), new cz2(-1117249557, true, new ov1((List) mx6Var, (Object) a6aVar5, (Object) ut5Var4, gt5Var13, (byte) 17)));
                                                                    }
                                                                    a6aVar5 = a6aVar5;
                                                                }
                                                            }
                                                        } else {
                                                            if (iOrdinal7 != 3) {
                                                                qp3.c();
                                                                return null;
                                                            }
                                                            i8c i8cVar3 = new i8c((byte) 23);
                                                            d5g d5gVar15 = d5gVar12;
                                                            nk7.s0(nk7Var, "dropped_movies_header", i8cVar3, new cz2(-1189349220, true, new bac(lccVar5, gt5Var16, d5gVar15, (byte) 5)), 4);
                                                            if (!lccVar5.k1.contains(y0e.u)) {
                                                                List list4 = (List) d5gVar15.getValue();
                                                                i8c i8cVar4 = new i8c((byte) 24);
                                                                nk7Var.t0(list4.size(), new uib(i8cVar4, list4, (byte) 19), null, new w7a(list4, (byte) 26), new cz2(-1117249557, true, new ov1(list4, (Object) a6aVar4, (Object) ut5Var4, gt5Var14, (byte) 16)));
                                                            }
                                                        }
                                                        return woi.a;
                                                    }
                                                };
                                                uu5Var4.t0(gt5Var15);
                                                objT10 = gt5Var15;
                                            }
                                            jn4.n(v56Var, sr9VarD2, ml7Var2, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT10, uu5Var4, 1769520, 1936);
                                        } else {
                                            uu5Var4.b0();
                                        }
                                        return woi.a;
                                    }
                                }, uu5Var3), uu5Var3, 56);
                                z11 = false;
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-195927367);
                                sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                                WeakHashMap weakHashMap2 = mak.w;
                                s1b s1bVarM2 = leg.M(0.0f, f3 + 8.0f + 0.0f, 0.0f, nal.c(e9e.j(uu5Var3).e, uu5Var3).a() + 80.0f + 0.0f, 5);
                                boolean zG8 = uu5Var3.g(kpiVar) | uu5Var3.g(wchVar) | uu5Var3.e(a1aVar2.ordinal()) | uu5Var3.g(d5gVar5) | uu5Var3.g(lccVar3) | uu5Var3.g(gt5Var7) | uu5Var3.i(a6aVar2) | uu5Var3.g(ut5Var2) | uu5Var3.g(gt5Var8) | uu5Var3.g(d5gVar6);
                                final boolean z12 = z5;
                                boolean zH = zG8 | uu5Var3.h(z12) | uu5Var3.g(d5gVar7) | uu5Var3.g(gt5Var9) | uu5Var3.g(d5gVar8) | uu5Var3.g(gt5Var10);
                                Object objT10 = uu5Var3.T();
                                if (zH || objT10 == jy1Var2) {
                                    gt5 gt5Var11 = new gt5() { // from class: z9c
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj7) {
                                            mn7 mn7Var = (mn7) obj7;
                                            mn7Var.getClass();
                                            kpi kpiVar2 = kpiVar;
                                            byte b4 = 2;
                                            byte b5 = 1;
                                            if (kpiVar2.a() != null) {
                                                mn7.t0(mn7Var, "unlock_slot", new cz2(-1089333291, true, new ty9(kpiVar2, (byte) 1)), 2);
                                            }
                                            wch wchVar2 = wchVar;
                                            if (wchVar2.a() != null) {
                                                mn7.t0(mn7Var, "tip_slot", new cz2(1266448894, true, new p9c(wchVar2, b5)), 2);
                                            }
                                            int iOrdinal7 = a1aVar2.ordinal();
                                            lcc lccVar4 = lccVar3;
                                            gt5 gt5Var12 = gt5Var7;
                                            a6a a6aVar3 = a6aVar2;
                                            ut5 ut5Var3 = ut5Var2;
                                            gt5 gt5Var13 = gt5Var8;
                                            boolean z13 = z12;
                                            if (iOrdinal7 == 0) {
                                                d5g d5gVar9 = d5gVar6;
                                                mn7.t0(mn7Var, "watchlist_all_header", new cz2(-1412248561, true, new bac(lccVar4, gt5Var12, d5gVar9, b5)), 2);
                                                if (!lccVar4.k1.contains(y0e.t)) {
                                                    List list = (List) d5gVar9.getValue();
                                                    mn7Var.u0(list.size(), new uib(new i8c((byte) 13), list, (byte) 25), new sac(list, (byte) 1), new cz2(802480018, true, new y08(list, lccVar4, a6aVar3, ut5Var3, gt5Var13, z13, (byte) 3)));
                                                }
                                            } else if (iOrdinal7 == 1) {
                                                d5g d5gVar10 = d5gVar5;
                                                mn7.t0(mn7Var, "watched_header", new cz2(-839525864, true, new bac(lccVar4, gt5Var12, d5gVar10, (byte) 0)), 2);
                                                if (!lccVar4.k1.contains(y0e.q)) {
                                                    List list2 = (List) d5gVar10.getValue();
                                                    mn7Var.u0(list2.size(), new uib(new i8c((byte) 12), list2, (byte) 24), new sac(list2, (byte) 0), new cz2(802480018, true, new rac(list2, lccVar4, a6aVar3, ut5Var3, gt5Var13, (byte) 3)));
                                                }
                                            } else if (iOrdinal7 == 2) {
                                                List<xw1> list3 = (List) d5gVar7.getValue();
                                                if (list3 != null) {
                                                    for (xw1 xw1Var : list3) {
                                                        String strName = xw1Var.a.name();
                                                        Boolean bool = Boolean.TRUE;
                                                        mzf mzfVar3 = mzfVar2;
                                                        boolean zBooleanValue2 = ((Boolean) mzfVar3.getOrDefault(strName, bool)).booleanValue();
                                                        mn7.t0(mn7Var, bjb.p("calendar_section_", strName), new cz2(-2136119366, true, new cac(xw1Var, zBooleanValue2, strName, mzfVar3, (byte) 0)), b4);
                                                        if (zBooleanValue2) {
                                                            mx6 mx6Var = xw1Var.b;
                                                            bj9 bj9Var = new bj9(strName, (byte) 10);
                                                            mn7Var.u0(((k0) mx6Var).b(), new uib(bj9Var, mx6Var, (byte) 26), new nv1(mx6Var, (byte) 17), new cz2(802480018, true, new y08(mx6Var, lccVar4, a6aVar3, ut5Var3, gt5Var9, z13, (byte) 4)));
                                                        }
                                                        b4 = 2;
                                                    }
                                                }
                                            } else {
                                                if (iOrdinal7 != 3) {
                                                    qp3.c();
                                                    return null;
                                                }
                                                d5g d5gVar11 = d5gVar8;
                                                mn7.t0(mn7Var, "dropped_movies_header", new cz2(-636191215, true, new bac(lccVar4, gt5Var12, d5gVar11, b4)), 2);
                                                if (!lccVar4.k1.contains(y0e.u)) {
                                                    List list4 = (List) d5gVar11.getValue();
                                                    i8c i8cVar = new i8c((byte) 14);
                                                    mn7Var.u0(list4.size(), new uib(i8cVar, list4, (byte) 23), new w7a(list4, (byte) 29), new cz2(802480018, true, new rac(list4, lccVar4, a6aVar3, ut5Var3, gt5Var10, (byte) 2)));
                                                }
                                            }
                                            return woi.a;
                                        }
                                    };
                                    uu5Var3.t0(gt5Var11);
                                    objT10 = gt5Var11;
                                }
                                gk7.b(sr9VarD2, do7Var, s1bVarM2, null, null, null, false, null, null, (gt5) objT10, uu5Var3, 6, 0, 1016);
                                z11 = false;
                                uu5Var3.r(false);
                            }
                            uu5Var3.r(z11);
                        }
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            };
            uu5Var2 = uu5Var;
            v76.d(boolValueOf, null, tjiVarO0, "moviesLoading", ul8.N(-354521195, vt5Var, uu5Var2), uu5Var2, 27648, 2);
            sr9 sr9VarJ0 = leg.J0(yn1.a.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            mhc.a.a(whcVarO0, lccVar2.c0, null, 0L, 0L, 0.0f, uu5Var2, 1572864, 60);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            lccVar2 = lccVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final lcc lccVar3 = lccVar2;
            f0dVarW.d = new ut5(s4cVar, lccVar3, do7Var, ml7Var, f2, et5Var, ut5Var, gt5Var, gt5Var2, gt5Var3, et5Var2, gt5Var4, i) { // from class: iac
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ s4c t;
                public final /* synthetic */ lcc u;
                public final /* synthetic */ do7 v;
                public final /* synthetic */ ml7 w;
                public final /* synthetic */ float x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ ut5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(1);
                    q7b.e(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj4, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean e0(jmb jmbVar) {
        return !rma.c(d0(jmbVar, false), 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(pgb pgbVar, et5 et5Var, fj3 fj3Var, gt5 gt5Var, vgb vgbVar, uu5 uu5Var, int i) {
        int i2;
        vgb vgbVar2;
        boolean z;
        vgb vgbVar3;
        int i3;
        boolean z2;
        boolean z3;
        String strE0;
        String strG;
        String strE;
        String str;
        String str2;
        String str3;
        String strM;
        vgb vgbVar4;
        snc sncVar;
        String str4;
        teb tebVar;
        vgb vgbVar5;
        vgb vgbVar6;
        vgb vgbVar7;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        fj3Var.getClass();
        uu5Var2.k0(-394360152);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(pgbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.i(fj3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                z = false;
                vgbVar3 = (vgb) d26.R(r1d.a(vgb.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
                i3 = i2 & (-57345);
            } else {
                uu5Var2.b0();
                i3 = i2 & (-57345);
                vgbVar3 = vgbVar;
                z = false;
            }
            uu5Var2.s();
            boolean zI = uu5Var2.i(vgbVar3) | ((i3 & 14) == 4 ? true : z);
            Object objT = uu5Var2.T();
            ja3 ja3Var = null;
            jy1 jy1Var = a13.a;
            byte b2 = 6;
            if (zI || objT == jy1Var) {
                objT = new t6a(b2, ja3Var, vgbVar3, pgbVar);
                uu5Var2.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var2, pgbVar);
            e4a e4aVarB = zsk.B(vgbVar3.l, uu5Var2);
            Context context = (Context) uu5Var2.k(st.b);
            teb tebVar2 = ((rgb) e4aVarB.getValue()).a;
            String str5 = ((rgb) e4aVarB.getValue()).f;
            Integer num = ((rgb) e4aVarB.getValue()).e;
            String str6 = pgbVar.b;
            if (str6 == null) {
                str6 = tebVar2 != null ? tebVar2.k : null;
            }
            String strS = e77.S(pgbVar, str6, uu5Var2);
            of9 of9Var = (of9) uu5Var2.k(pf9.a);
            ArrayList arrayList = (ArrayList) ze0.M0(new reb[]{str5 != null ? (reb) of9Var.o.get(str5) : null, num != null ? (reb) of9Var.o.get(qgl.V(num.intValue())) : null});
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = z;
                while (true) {
                    if (i4 >= size) {
                        z2 = false;
                        break;
                    }
                    Object obj = arrayList.get(i4);
                    i4++;
                    if (((reb) obj).b) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = z;
            }
            String strD = tebVar2 != null ? dbb.D(tebVar2) : null;
            if (strD == null) {
                uu5Var2.i0(-1611130074);
                uu5Var2.r(false);
                strE0 = null;
            } else {
                uu5Var2.i0(-1611130073);
                Integer numB = dbb.B(tebVar2);
                if (numB == null) {
                    z3 = false;
                    uu5Var2.i0(-1199851043);
                    strE0 = ual.e0(R.string.person_born, new Object[]{strD}, uu5Var2);
                    uu5Var2.r(false);
                } else if (tebVar2.f == null) {
                    uu5Var2.i0(-1199856405);
                    strE0 = ual.e0(R.string.person_born_with_age, new Object[]{strD, numB}, uu5Var2);
                    z3 = false;
                    uu5Var2.r(false);
                } else {
                    z3 = false;
                    uu5Var2.i0(-1199853590);
                    strE0 = ual.e0(R.string.person_born_died_at, new Object[]{strD, numB}, uu5Var2);
                    uu5Var2.r(false);
                }
                uu5Var2.r(z3);
            }
            boolean zG = uu5Var2.g(tebVar2) | uu5Var2.g(strE0);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                pw7 pw7VarW = bn1.w();
                if (tebVar2 != null) {
                    strG = dbb.G(tebVar2);
                    strE = dbb.E(tebVar2);
                } else {
                    strG = null;
                    strE = null;
                }
                String strR0 = ql2.R0(ze0.M0(new String[]{strG, strE}), " • ", null, null, null, 62);
                if (strR0.length() <= 0) {
                    strR0 = null;
                }
                if (strR0 != null) {
                    pw7VarW.add(strR0);
                }
                if (strE0 != null) {
                    pw7VarW.add(strE0);
                }
                if (tebVar2 != null && (str = tebVar2.g) != null) {
                    pw7VarW.add(str);
                }
                objT2 = bn1.n(pw7VarW);
                uu5Var2.t0(objT2);
            }
            List list = (List) objT2;
            rgb rgbVar = (rgb) e4aVarB.getValue();
            teb tebVar3 = rgbVar.a;
            String str7 = rgbVar.f;
            if (str7 == null && (str7 = pgbVar.c) == null) {
                str7 = "";
            }
            String str8 = str7;
            wh9 wh9Var = wh9.z;
            if (tebVar3 == null || (str2 = tebVar3.b) == null) {
                str2 = pgbVar.a;
            }
            String str9 = str2;
            String str10 = tebVar3 != null ? tebVar3.c : null;
            Integer num2 = rgbVar.e;
            if (tebVar3 != null) {
                String strF = dbb.F(tebVar3);
                strM = dbb.M(tebVar3);
                str3 = strF;
            } else {
                str3 = null;
                strM = null;
            }
            snc sncVar2 = new snc(str8, wh9Var, str9, null, null, null, null, null, mp4.q, str10, strS, null, null, null, null, false, num2, str3, strM, null, null, null, null, null, null, jsh.q, null, d3j.q, null, false, null, rgbVar.k, rgbVar.c, rgbVar.d, rgbVar.b, list, rgbVar.g, z2, false, -1611104248, 33554430, 63);
            wv0 wv0Var = ((rgb) e4aVarB.getValue()).m;
            boolean zI2 = uu5Var2.i(vgbVar3);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                vgb vgbVar8 = vgbVar3;
                objT3 = new ut7(0, vgbVar8, vgb.class, "toggleNotify", "toggleNotify()V", 0, (byte) 27);
                vgbVar4 = vgbVar8;
                uu5Var2.t0(objT3);
            } else {
                vgbVar4 = vgbVar3;
            }
            et5 et5VarS = S((et5) ((fu5) objT3), true, ((rgb) e4aVarB.getValue()).b, num2 != null);
            boolean zI3 = uu5Var2.i(fj3Var) | uu5Var2.g(str5) | uu5Var2.i(sncVar2) | uu5Var2.g(tebVar2);
            Object objT4 = uu5Var2.T();
            if (zI3 || objT4 == jy1Var) {
                sncVar = sncVar2;
                str4 = str5;
                tebVar = tebVar2;
                t01 t01Var = new t01((Object) fj3Var, (Object) str4, (Object) sncVar, (Object) tebVar, (byte) 8);
                uu5Var2.t0(t01Var);
                objT4 = t01Var;
            } else {
                sncVar = sncVar2;
                str4 = str5;
                tebVar = tebVar2;
            }
            et5 et5VarS2 = S((et5) objT4, ((rgb) e4aVarB.getValue()).h, ((rgb) e4aVarB.getValue()).b, str4 != null);
            boolean zI4 = uu5Var2.i(vgbVar4);
            Object objT5 = uu5Var2.T();
            if (zI4 || objT5 == jy1Var) {
                objT5 = new ogb(0, vgbVar4, vgb.class, "toggleFavourite", "toggleFavourite()V", 0, (byte) 0);
                uu5Var2.t0(objT5);
            }
            et5 et5VarS3 = S((et5) ((fu5) objT5), ((rgb) e4aVarB.getValue()).j, ((rgb) e4aVarB.getValue()).b, str4 != null);
            boolean zI5 = uu5Var2.i(vgbVar4);
            Object objT6 = uu5Var2.T();
            if (zI5 || objT6 == jy1Var) {
                objT6 = new ogb(0, vgbVar4, vgb.class, "openNoteSheet", "openNoteSheet()V", 0, (byte) 1);
                uu5Var2.t0(objT6);
            }
            et5 et5VarS4 = S((et5) ((fu5) objT6), ((rgb) e4aVarB.getValue()).i, ((rgb) e4aVarB.getValue()).b, str4 != null);
            boolean zI6 = uu5Var2.i(sncVar) | ((i3 & 7168) == 2048);
            Object objT7 = uu5Var2.T();
            if (zI6 || objT7 == jy1Var) {
                objT7 = new ly9((Object) sncVar, (Object) gt5Var, (byte) 11);
                uu5Var2.t0(objT7);
            }
            et5 et5VarS5 = S((et5) objT7, gt5Var != null, ((rgb) e4aVarB.getValue()).b, num2 != null);
            boolean zI7 = uu5Var2.i(vgbVar4);
            Object objT8 = uu5Var2.T();
            if (zI7 || objT8 == jy1Var) {
                objT8 = new wfb(1, vgbVar4, vgb.class, "saveNote", "saveNote(Ljava/lang/String;)V", 0, (byte) 1);
                uu5Var2.t0(objT8);
            }
            qt5 qt5Var = (fu5) objT8;
            boolean zI8 = uu5Var2.i(vgbVar4);
            Object objT9 = uu5Var2.T();
            if (zI8 || objT9 == jy1Var) {
                objT9 = new ogb(0, vgbVar4, vgb.class, "deleteNote", "deleteNote()V", 0, (byte) 2);
                uu5Var2.t0(objT9);
            }
            qt5 qt5Var2 = (fu5) objT9;
            boolean zI9 = uu5Var2.i(vgbVar4);
            Object objT10 = uu5Var2.T();
            if (zI9 || objT10 == jy1Var) {
                vgb vgbVar9 = vgbVar4;
                objT10 = new ogb(0, vgbVar9, vgb.class, "dismissNoteSheet", "dismissNoteSheet()V", 0, (byte) 3);
                vgbVar5 = vgbVar9;
                uu5Var2.t0(objT10);
            } else {
                vgbVar5 = vgbVar4;
            }
            qt5 qt5Var3 = (fu5) objT10;
            Object objT11 = uu5Var2.T();
            if (objT11 == jy1Var) {
                objT11 = new ngb((byte) 5);
                uu5Var2.t0(objT11);
            }
            et5 et5Var2 = (et5) objT11;
            Object objT12 = uu5Var2.T();
            if (objT12 == jy1Var) {
                objT12 = new ngb((byte) 6);
                uu5Var2.t0(objT12);
            }
            et5 et5Var3 = (et5) objT12;
            Object objT13 = uu5Var2.T();
            if (objT13 == jy1Var) {
                objT13 = new ngb((byte) 7);
                uu5Var2.t0(objT13);
            }
            et5 et5Var4 = (et5) objT13;
            Object objT14 = uu5Var2.T();
            if (objT14 == jy1Var) {
                objT14 = new ngb((byte) 8);
                uu5Var2.t0(objT14);
            }
            et5 et5Var5 = (et5) objT14;
            Object objT15 = uu5Var2.T();
            if (objT15 == jy1Var) {
                objT15 = new ngb((byte) 0);
                uu5Var2.t0(objT15);
            }
            et5 et5Var6 = (et5) objT15;
            Object objT16 = uu5Var2.T();
            if (objT16 == jy1Var) {
                objT16 = new adb((byte) 9);
                uu5Var2.t0(objT16);
            }
            ut5 ut5Var = (ut5) objT16;
            Object objT17 = uu5Var2.T();
            if (objT17 == jy1Var) {
                objT17 = new ngb((byte) 1);
                uu5Var2.t0(objT17);
            }
            et5 et5Var7 = (et5) objT17;
            Object objT18 = uu5Var2.T();
            if (objT18 == jy1Var) {
                objT18 = new ngb((byte) 2);
                uu5Var2.t0(objT18);
            }
            et5 et5Var8 = (et5) objT18;
            Object objT19 = uu5Var2.T();
            if (objT19 == jy1Var) {
                objT19 = new ngb((byte) 3);
                uu5Var2.t0(objT19);
            }
            et5 et5Var9 = (et5) objT19;
            Object objT20 = uu5Var2.T();
            if (objT20 == jy1Var) {
                objT20 = new ngb((byte) 4);
                uu5Var2.t0(objT20);
            }
            et5 et5Var10 = (et5) objT20;
            gt5 gt5Var2 = (gt5) qt5Var;
            et5 et5Var11 = (et5) qt5Var2;
            et5 et5Var12 = (et5) qt5Var3;
            boolean zI10 = uu5Var2.i(context) | uu5Var2.i(sncVar) | uu5Var2.g(tebVar);
            Object objT21 = uu5Var2.T();
            if (zI10 || objT21 == jy1Var) {
                objT21 = new zi9(context, sncVar, tebVar, (byte) 10);
                uu5Var2.t0(objT21);
            }
            n7b.w(sncVar, new qmc(et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, null, null, ut5Var, et5Var7, null, null, null, null, et5VarS2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, et5Var8, et5Var9, et5Var10, et5Var, null, et5VarS3, et5VarS4, gt5Var2, et5Var11, et5Var12, null, et5VarS, (et5) objT21, et5VarS5, null, null, null, 2147475040, 57864), null, null, null, wv0Var, false, uu5Var, 0, 92);
            uu5Var2 = uu5Var;
            if (((rgb) e4aVarB.getValue()).l) {
                uu5Var2.i0(-1643910037);
                wv0 wv0Var2 = ((rgb) e4aVarB.getValue()).m;
                boolean zI11 = uu5Var2.i(vgbVar5);
                Object objT22 = uu5Var2.T();
                if (zI11 || objT22 == jy1Var) {
                    vgb vgbVar10 = vgbVar5;
                    objT22 = new ut7(0, vgbVar10, vgb.class, "dismissRemoveFavouriteSheet", "dismissRemoveFavouriteSheet()V", 0, (byte) 28);
                    vgbVar7 = vgbVar10;
                    uu5Var2.t0(objT22);
                } else {
                    vgbVar7 = vgbVar5;
                }
                qt5 qt5Var4 = (fu5) objT22;
                boolean zI12 = uu5Var2.i(vgbVar7);
                Object objT23 = uu5Var2.T();
                if (zI12 || objT23 == jy1Var) {
                    vgbVar6 = vgbVar7;
                    objT23 = new ut7(0, vgbVar6, vgb.class, "confirmUnfavourite", "confirmUnfavourite()V", 0, (byte) 29);
                    uu5Var2.t0(objT23);
                } else {
                    vgbVar6 = vgbVar7;
                }
                f5d.b((et5) qt5Var4, (et5) ((fu5) objT23), wv0Var2, null, null, null, false, null, null, uu5Var, 0, 504);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                vgbVar6 = vgbVar5;
                uu5Var2.i0(-1643705158);
                uu5Var2.r(false);
            }
            vgbVar2 = vgbVar6;
        } else {
            uu5Var2.b0();
            vgbVar2 = vgbVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((byte) 4, i, et5Var, (Object) pgbVar, (Object) fj3Var, (Object) gt5Var, (Object) vgbVar2);
        }
    }

    public static final boolean f0(jmb jmbVar) {
        return !rma.c(d0(jmbVar, true), 0L);
    }

    public static final void g(boolean z, ut5 ut5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-642000585);
        byte b2 = 2;
        byte b3 = 4;
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objA = sb8.a(uu5Var);
            if (objA == null) {
                uu5Var.i0(1512740606);
                objA = tb8.a(uu5Var);
            } else {
                uu5Var.i0(1512737723);
            }
            uu5Var.r(false);
            if (objA == null) {
                ds.r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = uu5Var.g(objA);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                d6a d6aVar = objA instanceof d6a ? (d6a) objA : null;
                c6a navigationEventDispatcher = d6aVar != null ? d6aVar.getNavigationEventDispatcher() : null;
                ioa ioaVar = objA instanceof ioa ? (ioa) objA : null;
                objT = new xu0(navigationEventDispatcher, ioaVar != null ? ioaVar.b() : null);
                uu5Var.t0(objT);
            }
            Object obj2 = (xu0) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            long j = uu5Var.U;
            boolean zG2 = uu5Var.g(obj2) | uu5Var.f(j);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                objT3 = new k03(hc3Var, new kpb(j, objA));
                uu5Var.t0(objT3);
            }
            k03 k03Var = (k03) objT3;
            uu5Var.i0(-348514256);
            boolean zI = uu5Var.i(k03Var) | uu5Var.i(ut5Var);
            Object objT4 = uu5Var.T();
            if (zI || objT4 == obj) {
                objT4 = new ly9(k03Var, ut5Var);
                uu5Var.t0(objT4);
            }
            jn4.p((et5) objT4, uu5Var);
            int i3 = i2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i3 & 14;
            boolean zI2 = uu5Var.i(k03Var) | (i4 == 4);
            Object objT5 = uu5Var.T();
            if (zI2 || objT5 == obj) {
                objT5 = new h97(k03Var, z, b2);
                uu5Var.t0(objT5);
            }
            qgl.c(boolValueOf, k03Var, null, (gt5) objT5, uu5Var, i4);
            boolean zI3 = uu5Var.i(obj2) | uu5Var.i(k03Var);
            Object objT6 = uu5Var.T();
            if (zI3 || objT6 == obj) {
                objT6 = new xva(obj2, k03Var, (byte) 6);
                uu5Var.t0(objT6);
            }
            jn4.d(obj2, k03Var, (gt5) objT6, uu5Var);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50(z, ut5Var, i, b3);
        }
    }

    public static final h9d g0(do7 do7Var, s1b s1bVar, wt5 wt5Var, uu5 uu5Var, int i) {
        p8d p8dVar;
        do7Var.getClass();
        wt5Var.getClass();
        uu5Var.i0(-645045624);
        s1b s1bVar2 = (i & 2) != 0 ? new s1b(0.0f, 0.0f, 0.0f, 0.0f) : s1bVar;
        uu5Var.i0(1347434050);
        boolean zG = uu5Var.g(do7Var);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        byte b2 = 0;
        if (zG || objT == obj) {
            objT = new f9d(do7Var, b2);
            uu5Var.t0(objT);
        }
        uu5Var.r(false);
        grd grdVarQ = fcb.Q(do7Var, (et5) objT, uu5Var);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        float fY0 = w04Var.y0(48.0f);
        Object objT2 = uu5Var.T();
        if (objT2 == obj) {
            Object y13Var = new y13(jn4.B(uu5Var));
            uu5Var.t0(y13Var);
            objT2 = y13Var;
        }
        hc3 hc3Var = ((y13) objT2).q;
        e4a e4aVarN = tl8.N(wt5Var, uu5Var);
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        s sVar = new s(w04Var.y0(leg.U(s1bVar2, eh7Var)), w04Var.y0(leg.T(s1bVar2, eh7Var)), w04Var.y0(s1bVar2.b), w04Var.y0(s1bVar2.d));
        uu5Var.i0(1347465600);
        boolean zG2 = uu5Var.g(do7Var);
        Object objT3 = uu5Var.T();
        byte b3 = 1;
        if (zG2 || objT3 == obj) {
            objT3 = new f9d(do7Var, b3);
            uu5Var.t0(objT3);
        }
        uu5Var.r(false);
        m14 m14VarA = gzf.a((et5) objT3);
        Object obj2 = (dsa) m14VarA.getValue();
        uu5Var.i0(1347468268);
        boolean zG3 = uu5Var.g(hc3Var) | uu5Var.g(do7Var) | uu5Var.d(48.0f) | uu5Var.g(s1bVar2) | uu5Var.g(grdVarQ) | uu5Var.g(obj2);
        Object objT4 = uu5Var.T();
        if (zG3 || objT4 == obj) {
            int iOrdinal = ((dsa) m14VarA.getValue()).ordinal();
            if (iOrdinal == 0) {
                p8dVar = p8d.v;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                p8dVar = p8d.w;
            }
            p8d p8dVar2 = p8dVar;
            grdVarQ.getClass();
            eh7Var.getClass();
            Object h9dVar = new h9d(new z8a(do7Var, (byte) 5), hc3Var, e4aVarN, fY0, sVar, grdVarQ, null, eh7Var, p8dVar2, 320);
            uu5Var.t0(h9dVar);
            objT4 = h9dVar;
        }
        h9d h9dVar2 = (h9d) objT4;
        uu5Var.r(false);
        uu5Var.r(false);
        return h9dVar2;
    }

    public static final void h(qgc qgcVar, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        long j;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(-893173696);
        int i2 = i | (uu5Var2.i(qgcVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            hc2 hc2Var = (hc2) uu5Var2.k(p6h.g);
            zk4 zk4Var = sl8.a;
            long jG = qf2.g(((pl8) uu5Var2.k(zk4Var)).a.r, uu5Var2);
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, ayc.o0(200, 0, null, 6), "providerSelected", null, uu5Var2, 3072, 20);
            if (z) {
                uu5Var2.i0(653556208);
                uu5Var2.r(false);
                j = hc2Var.k;
            } else {
                uu5Var2.i0(653557744);
                j = ((pl8) uu5Var2.k(zk4Var)).a.s;
                uu5Var2.r(false);
            }
            zz zzVarA = lsf.a(j, ayc.o0(200, 0, null, 6), "providerLabel", uu5Var2, 384, 8);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, 0.0f, uu5Var2, 6, 2);
            vm1 vm1VarE0 = qgl.e0(z, et5Var, uu5Var);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            float fFloatValue = ((Number) c30VarB0.t.getValue()).floatValue();
            sr9 sr9VarG = dtk.g(i0(sr9VarF, fFloatValue, fFloatValue), z3gVar);
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(v76.w(sr9VarG, jG, dl6Var), wl2.c(((Number) zzVarB.getValue()).floatValue(), hc2Var.j), dl6Var);
            fgd fgdVarA = sfd.a(false, 0.0f, 0L, null, 255);
            hgd hgdVar = new hgd(1);
            boolean zG = uu5Var2.g(vm1VarE0);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new o69((Object) vm1VarE0, (byte) 26);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarG0 = leg.G0(o7g.u0(sr9VarW, z, c3aVar, fgdVarA, false, hgdVar, (gt5) objT2, 8), 4.0f, 12.0f);
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            i(qgcVar.c, z, uu5Var2, i2 & 112);
            r4h.b(qgcVar.b, null, ((wl2) zzVarA.getValue()).a, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 2, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.o, 0L, 0L, null, null, qt.D(0), null, 0L, null, null, 0, 16777087), uu5Var, 0, 221568, 76794);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) qgcVar, z, (Object) et5Var, i, (byte) 11);
        }
    }

    public static final sr9 h0(sr9 sr9Var, float f2) {
        return i0(sr9Var, f2, f2);
    }

    public static final void i(String str, boolean z, uu5 uu5Var, int i) {
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1672270459);
        int i2 = (uu5Var2.g(str) ? 4 : 2) | i | (uu5Var2.h(z) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            qgl.a(str, null, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.p(pr9Var, 48.0f)), null, uu5Var2, (i2 & 14) | 48, 2040);
            z2 = z;
            ul8.d(z2, tl8.F(yn1.a.a(pr9Var, xe8.w), 6.0f, -6.0f), qr4.f(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.h(ayc.e0(1.0f, 1500.0f, null, 4), 0.0f, 6)), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.i(ayc.e0(1.0f, 1500.0f, null, 4), 0.0f, 6)), null, d77.X, uu5Var, ((i2 >> 3) & 14) | 196608, 16);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            z2 = z;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c11((byte) 9, i, str, z2);
        }
    }

    public static final sr9 i0(sr9 sr9Var, float f2, float f3) {
        return (f2 == 1.0f && f3 == 1.0f) ? sr9Var : ick.a0(sr9Var, f2, f3, 0.0f, 0.0f, 0.0f, null, false, 1048572);
    }

    public static final void j(Double d2, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        int i4;
        uu5Var.k0(529868762);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(d2) ? 4 : 2);
        } else {
            i2 = i;
        }
        byte b2 = 16;
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            if (d2 != null) {
                i3 = -1897225056;
                i4 = R.string.update_rating;
            } else {
                i3 = -1897223657;
                i4 = R.string.rate;
            }
            String strL = cg5.l(uu5Var, i3, i4, uu5Var, false);
            yk6 yk6Var = x57.a;
            boolean zG = uu5Var.g(strL);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new bj9(strL, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(lm9.q, false, (gt5) objT);
            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            egc egcVar = p6h.g;
            gjg.c(et5Var, sr9VarB, false, z3gVar, ((hc2) uu5Var.k(egcVar)).j, ((hc2) uu5Var.k(egcVar)).k, 0.0f, 0.0f, null, null, ul8.N(501931631, new om5(d2, (byte) 22), uu5Var), uu5Var, (i2 >> 3) & 14, 964);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) d2, (Object) et5Var, i, (byte) 18);
        }
    }

    public static final void j0(int i, String str) {
        throw new SQLException(bjb.C(i, "Error code: ").concat(", message: ".concat(str)));
    }

    public static final void k(src srcVar, boolean z, uu5 uu5Var, int i) {
        int i2;
        Double dB;
        String strJ0;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-854868198);
        int i3 = i & 6;
        yn1 yn1Var = yn1.a;
        if (i3 == 0) {
            i2 = (uu5Var2.g(yn1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(srcVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.h(z) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarG = tl8.G(leg.J0(yn1Var.a(pr9.q, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1);
            Double d2 = null;
            if (srcVar instanceof orc) {
                uu5Var2.i0(-1189576081);
                r9g.d(((orc) srcVar).c, true, sr9VarG, z ? Z(srcVar) : null, false, uu5Var2, 48, 16);
                uu5Var2.r(false);
            } else if (srcVar instanceof qrc) {
                uu5Var2.i0(-1189568784);
                r9g.d(((qrc) srcVar).c, false, sr9VarG, z ? Z(srcVar) : null, false, uu5Var2, 48, 16);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1778293648);
                of9 of9Var = (of9) uu5Var2.k(pf9.a);
                if (z) {
                    dB = Z(srcVar);
                } else {
                    dB = srcVar.b();
                    if (dB == null || dB.doubleValue() <= 0.0d) {
                        dB = null;
                    }
                }
                if (srcVar instanceof prc) {
                    prc prcVar = (prc) srcVar;
                    strJ0 = qgl.j0(prcVar.d, -1, prcVar.c);
                } else if (!(srcVar instanceof nrc)) {
                    qp3.c();
                    return;
                } else {
                    nrc nrcVar = (nrc) srcVar;
                    strJ0 = qgl.j0(nrcVar.d, nrcVar.e, nrcVar.c);
                }
                boolean zContainsKey = of9Var.m.containsKey(strJ0);
                boolean zContainsKey2 = of9Var.n.containsKey(strJ0);
                Integer numValueOf = dB != null ? Integer.valueOf(ul8.Q(dB.doubleValue())) : null;
                if (dB != null && dB.doubleValue() % 1.0d != 0.0d) {
                    d2 = dB;
                }
                r9g.c(jsh.q, false, sr9VarG, false, zContainsKey, zContainsKey2, false, numValueOf, d2, null, uu5Var, 54, 584);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50((Object) srcVar, z, i, (byte) 5);
        }
    }

    public static final String k0(uc ucVar, uu5 uu5Var) {
        int i;
        int i2;
        switch (ucVar.ordinal()) {
            case 0:
                i = R.string.pin_short;
                i2 = -2007133403;
                break;
            case 1:
                i = R.string.rate;
                i2 = -2007131424;
                break;
            case 2:
                i = R.string.lists;
                i2 = -2007129599;
                break;
            case 3:
                i = R.string.collect;
                i2 = -2007127645;
                break;
            case 4:
                i = R.string.favourite;
                i2 = -2007125563;
                break;
            case 5:
                i = R.string.check_in;
                i2 = -2007123452;
                break;
            case 6:
                i = R.string.note;
                i2 = -2007121504;
                break;
            case 7:
                i = R.string.action_hold;
                i2 = -2007119673;
                break;
            case 8:
                i = R.string.action_drop;
                i2 = -2007117625;
                break;
            case 9:
                i = R.string.action_hide_recommendation;
                i2 = -2007115082;
                break;
            case 10:
                i = R.string.comments;
                i2 = -2007112444;
                break;
            case 11:
                i = R.string.links;
                i2 = -2007110463;
                break;
            case 12:
                i = R.string.custom_images_action;
                i2 = -2007108528;
                break;
            default:
                throw q8k.g(-2007133853, uu5Var, false);
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void l(src srcVar, boolean z, et5 et5Var, et5 et5Var2, wv0 wv0Var, et5 et5Var3, sr9 sr9Var, uu5 uu5Var, int i) {
        et5 et5Var4;
        uu5 uu5Var2;
        sr9 sr9Var2;
        qg1 qg1Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        String strP;
        jw6 jw6VarG;
        Double dB;
        uu5 uu5Var3 = uu5Var;
        srcVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var3.k0(-402263719);
        int i2 = i | (uu5Var3.g(srcVar) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.i(et5Var) ? 256 : 128) | (uu5Var3.i(et5Var2) ? 2048 : 1024) | (uu5Var3.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 16384 : 8192) | (uu5Var3.i(et5Var3) ? 131072 : 65536) | 1572864;
        if (uu5Var3.Y(i2 & 1, (i2 & 599187) != 599186)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.s(ttf.f(pr9Var, 1.0f), false, null, null, null, et5Var2, et5Var, 239), 16.0f, 8.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            qg1 qg1Var2 = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var2, uu5Var3, 54);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarG0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z2 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var3, sr9VarF0);
            if (srcVar instanceof orc) {
                uu5Var3.i0(1192893374);
                qg1Var = qg1Var2;
                wh9 wh9Var = wh9.t;
                orc orcVar = (orc) srcVar;
                e00Var = e00Var7;
                e00Var2 = e00Var6;
                e00Var3 = e00Var4;
                strP = e77.P(wh9Var, orcVar.i, orcVar.g, orcVar.c, uu5Var3, 6);
                uu5Var3 = uu5Var;
                String strR = e77.R(wh9Var, orcVar.i, orcVar.f, orcVar.c, uu5Var3, 6);
                if (strP == null) {
                    strP = strR;
                }
                uu5Var3.r(false);
            } else {
                qg1Var = qg1Var2;
                e00Var = e00Var7;
                e00Var2 = e00Var6;
                e00Var3 = e00Var4;
                if (srcVar instanceof qrc) {
                    uu5Var3.i0(1193207776);
                    wh9 wh9Var2 = wh9.u;
                    qrc qrcVar = (qrc) srcVar;
                    strP = e77.P(wh9Var2, qrcVar.i, qrcVar.g, qrcVar.c, uu5Var3, 6);
                    uu5Var3 = uu5Var;
                    String strR2 = e77.R(wh9Var2, qrcVar.i, qrcVar.f, qrcVar.c, uu5Var3, 6);
                    if (strP == null) {
                        strP = strR2;
                    }
                    uu5Var3.r(false);
                } else if (srcVar instanceof prc) {
                    uu5Var3.i0(1193523480);
                    wh9 wh9Var3 = wh9.u;
                    prc prcVar = (prc) srcVar;
                    strP = e77.P(wh9Var3, prcVar.i, prcVar.g, prcVar.c, uu5Var3, 6);
                    uu5Var3 = uu5Var;
                    String strR3 = e77.R(wh9Var3, prcVar.i, prcVar.f, prcVar.c, uu5Var3, 6);
                    if (strP == null) {
                        strP = strR3;
                    }
                    uu5Var3.r(false);
                } else {
                    if (!(srcVar instanceof nrc)) {
                        throw q8k.g(731216429, uu5Var3, false);
                    }
                    uu5Var3.i0(731248729);
                    uu5Var3.r(false);
                    nrc nrcVar = (nrc) srcVar;
                    String str = nrcVar.j;
                    strP = (str == null && (str = nrcVar.i) == null) ? nrcVar.h : str;
                }
            }
            qg1 qg1Var3 = qg1Var;
            int i3 = i2 << 3;
            int i4 = (i3 & 112) | 24576;
            int i5 = i3 & 896;
            uu5 uu5Var4 = uu5Var3;
            m(strP, srcVar, z, srcVar.g(), ttf.t(pr9Var, 120.0f), uu5Var4, i4 | i5);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var4, 6);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, xj7Var);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var8 = e00Var3;
            tl8.P(e00Var8, uu5Var4, bo2VarA);
            tl8.P(e00Var5, uu5Var4, scbVarM2);
            e00 e00Var9 = e00Var2;
            tb2.x(iHashCode2, uu5Var4, e00Var9, uu5Var4);
            e00 e00Var10 = e00Var;
            tl8.P(e00Var10, uu5Var4, sr9VarF1);
            xhd xhdVarA2 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var3, uu5Var4, 54);
            int iHashCode3 = Long.hashCode(uu5Var4.U);
            scb scbVarM3 = uu5Var4.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var8, uu5Var4, xhdVarA2);
            tl8.P(e00Var5, uu5Var4, scbVarM3);
            tb2.x(iHashCode3, uu5Var4, e00Var9, uu5Var4);
            tl8.P(e00Var10, uu5Var4, sr9VarF2);
            if (srcVar.i() == bsc.q) {
                jw6VarG = wj7.G();
            } else {
                jw6VarG = ((srcVar instanceof qrc) && ((qrc) srcVar).l) ? wj7.G() : rqh.z();
            }
            rs6.a(jw6VarG, null, ttf.p(pr9Var, 16.0f), ((hc2) uu5Var4.k(p6h.g)).i, uu5Var4, 432, 0);
            String strG = srcVar.g();
            zk4 zk4Var = sl8.a;
            r4h.b(strG, null, ((pl8) uu5Var4.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var4.k(zk4Var)).b.k, uu5Var4, 1572864, 24960, 110522);
            uu5 uu5Var5 = uu5Var4;
            uu5Var5.r(true);
            String strF = srcVar.f();
            if (strF == null) {
                uu5Var5.i0(180202326);
                uu5Var5.r(false);
            } else {
                uu5Var5.i0(180202327);
                r4h.b(strF, null, ((pl8) uu5Var5.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.o, uu5Var, 0, 24960, 110586);
                uu5Var5 = uu5Var;
                uu5Var5.r(false);
            }
            uu5 uu5Var6 = uu5Var5;
            n(srcVar.h(), Z(srcVar), z, srcVar.c(), wv0Var, null, uu5Var6, i5 | (i2 & 57344));
            uu5Var2 = uu5Var6;
            uu5Var2.r(true);
            if (et5Var3 != null) {
                uu5Var2.i0(-1895927875);
                if (z) {
                    dB = Z(srcVar);
                } else {
                    dB = srcVar.b();
                    if (dB == null || dB.doubleValue() <= 0.0d) {
                        dB = null;
                    }
                }
                et5Var4 = et5Var3;
                j(dB, et5Var4, uu5Var2, (i2 >> 12) & 112);
                uu5Var2.r(false);
            } else {
                et5Var4 = et5Var3;
                uu5Var2.i0(-1895635731);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            et5Var4 = et5Var3;
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(srcVar, z, et5Var, et5Var2, wv0Var, et5Var4, sr9Var2, i);
        }
    }

    public static final List l0(uc ucVar, uu5 uu5Var) {
        int i;
        int i2;
        String strL;
        String strK0 = k0(ucVar, uu5Var);
        int iOrdinal = ucVar.ordinal();
        if (iOrdinal == 0) {
            i = -2132589241;
            i2 = R.string.pinned;
        } else if (iOrdinal == 3) {
            i = -2132587126;
            i2 = R.string.collected;
        } else if (iOrdinal == 4) {
            i = -2132584853;
            i2 = R.string.favourited;
        } else if (iOrdinal == 6) {
            i = -2132582714;
            i2 = R.string.noted;
        } else {
            if (iOrdinal != 7) {
                if (iOrdinal != 8) {
                    uu5Var.i0(-1685369003);
                    uu5Var.r(false);
                    strL = null;
                } else {
                    i = -2132578481;
                    i2 = R.string.action_restore;
                }
                return ze0.M0(new String[]{strK0, strL});
            }
            i = -2132580722;
            i2 = R.string.action_resume;
        }
        strL = cg5.l(uu5Var, i, i2, uu5Var, false);
        return ze0.M0(new String[]{strK0, strL});
    }

    public static final void m(String str, src srcVar, boolean z, String str2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        uu5Var.k0(-1719360577);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(srcVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            sr9 sr9VarF = d26.f(1.7777778f, sr9Var, false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            int i3 = i2;
            gjg.a(ttf.d(pr9.q, 1.0f), new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1143027202, new hz0(str, str2, b2), uu5Var), uu5Var, 12582918, 120);
            uu5Var2 = uu5Var;
            k(srcVar, z, uu5Var2, 6 | (i3 & 112) | (i3 & 896));
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(str, srcVar, z, str2, sr9Var, i);
        }
    }

    public static final wtc m0(ntc ntcVar, int i, boolean z) {
        k3b k3bVar;
        ntcVar.getClass();
        xtc xtcVar = ntcVar.a;
        switch (xtcVar.ordinal()) {
            case 0:
                k3bVar = new k3b(new wl2(-5317083613102080L), Integer.valueOf(i));
                break;
            case 1:
                k3bVar = new k3b(new wl2(-2879517873930240L), Integer.valueOf(R.drawable.ic_imdb));
                break;
            case 2:
                k3bVar = new k3b(new wl2(-59019988882685952L), Integer.valueOf(R.drawable.ic_mal));
                break;
            case 3:
                k3bVar = new k3b(new wl2(-43122626998042624L), Integer.valueOf(R.drawable.ic_metacritic_m));
                break;
            case 4:
                k3bVar = new k3b(new wl2(-1633831329202176L), Integer.valueOf(R.drawable.ic_rotten_tomatoes));
                break;
            case 5:
                k3bVar = new k3b(new wl2(-1477631958581248L), Integer.valueOf(R.drawable.ic_rt_popcorn));
                break;
            case 6:
                k3bVar = new k3b(new wl2(-71577227715674112L), Integer.valueOf(R.drawable.ic_tmdb));
                break;
            case 7:
                k3bVar = new k3b(new wl2(-140737488355328L), Integer.valueOf(R.drawable.ic_letterboxd));
                break;
            case 8:
                k3bVar = new k3b(new wl2(-5317083613102080L), Integer.valueOf(R.drawable.ic_trakt_icon_red));
                break;
            case 9:
                k3bVar = new k3b(new wl2(-8246242719039488L), Integer.valueOf(R.drawable.ic_roger_ebert));
                break;
            default:
                qp3.c();
                return null;
        }
        return new wtc(xtcVar, ntcVar.b, ntcVar.c, ((wl2) k3bVar.q).a, ((Number) k3bVar.t).intValue(), ntcVar.d, ntcVar.e, xtcVar == xtc.v && z, ntcVar.f, ntcVar.g, ntcVar.h, ntcVar.i);
    }

    public static final void n(Double d2, Double d3, boolean z, String str, wv0 wv0Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        long j;
        boolean z2;
        boolean z3;
        long j2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-975570649);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(d2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(d3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            fw0 fw0VarO = e77.O(wv0Var);
            long j3 = akd.n(uu5Var2).j;
            long jC = wl2.c(0.7f, akd.n(uu5Var2).s);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (d2 == null) {
                uu5Var2.i0(-1727857080);
                uu5Var2.r(false);
                z2 = false;
                z3 = false;
                j = j3;
            } else {
                uu5Var2.i0(-1727857079);
                double dDoubleValue = d2.doubleValue();
                rs6.b(ck7.O(fw0VarO.a, 0, uu5Var2), null, ttf.p(pr9Var, 12.0f), e77.G(fw0VarO, uu5Var2), uu5Var2, 440);
                j = j3;
                z2 = false;
                r4h.b(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1)), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z3 = true;
            }
            String str2 = " · ";
            if (z || d3 == null) {
                str2 = " · ";
                uu5Var2.i0(-1726600897);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(-1727300505);
                if (z3) {
                    uu5Var2.i0(-1727266281);
                    r4h.b(" · ", null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 6, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(z2);
                } else {
                    uu5Var2.i0(-1727090945);
                    uu5Var2.r(z2);
                }
                rs6.a(a7e.T0(), null, ttf.p(pr9Var, 12.0f), j, uu5Var2, 432, 0);
                double dDoubleValue2 = d3.doubleValue();
                pr9Var = pr9Var;
                r4h.b(dDoubleValue2 % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue2) : String.valueOf(dDoubleValue2), null, j, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                uu5Var2.r(z2);
                z3 = true;
            }
            if (z3) {
                uu5Var2.i0(-1726552537);
                j2 = jC;
                r4h.b(str2, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 6, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(z2);
            } else {
                j2 = jC;
                uu5Var2.i0(-1726396545);
                uu5Var2.r(z2);
            }
            r4h.b(jz1.A(str, ual.d0(R.string.watch_date_unknown, uu5Var2)), null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(d2, d3, z, str, wv0Var, sr9Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [tdb] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [tdb] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r15v23, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [tdb] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object, pw7] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [tdb] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r9v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v11, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v12, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v14, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    public static final void o(tuc tucVar, boolean z, sr9 sr9Var, Integer num, Double d2, uu5 uu5Var, int i) {
        Object obj;
        ?? r9;
        wcb wcbVar;
        k3b k3bVar;
        String str;
        Double d3;
        boolean z2;
        fw0 fw0Var;
        ?? r0;
        pw7 pw7Var;
        List list;
        uu5 uu5Var2;
        ?? r10;
        String str2 = tucVar.m;
        wv0 wv0Var = tucVar.a;
        uu5Var.k0(-1495963055);
        int i2 = i | (uu5Var.i(tucVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | 384 | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.g(d2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            fw0 fw0VarO = e77.o(wv0Var);
            boolean z3 = fw0VarO.f;
            int i3 = fw0VarO.c;
            int i4 = fw0VarO.a;
            String strD0 = ual.d0(R.string.rating_source_mal, uu5Var);
            String strD1 = ual.d0(R.string.rating_qualifier_users, uu5Var);
            String strD2 = ual.d0(i3, uu5Var);
            ouc oucVar = (ouc) uu5Var.k(wc8.a);
            mx6 mx6Var = oucVar.a;
            wcb wcbVar2 = oucVar.b.u;
            Double d4 = tucVar.C;
            strD2.getClass();
            strD0.getClass();
            strD1.getClass();
            mx6Var.getClass();
            Integer num2 = tucVar.l;
            boolean z4 = tucVar.r;
            Integer num3 = tucVar.j;
            pw7 pw7VarW = bn1.w();
            Double d5 = tucVar.b;
            if (d5 != null) {
                pw7VarW.add(new ntc(xtc.v, strD2, p7b.P(d5.doubleValue()), tucVar.c, tucVar.d, null, null, "/10", false, 352));
            }
            Double d6 = tucVar.f;
            if (d6 != null) {
                pw7VarW.add(new ntc(xtc.w, "IMDb", p7b.P(d6.doubleValue()), tucVar.w, tucVar.g, null, null, "/10", false, 352));
            }
            Double d7 = tucVar.h;
            if (d7 != null) {
                double dDoubleValue = d7.doubleValue();
                wcbVar = wcbVar2;
                pw7VarW.add(new ntc(xtc.x, strD0, p7b.P(dDoubleValue), tucVar.z, tucVar.i, null, null, "/10", false, 352));
            } else {
                wcbVar = wcbVar2;
            }
            if (num3 != null) {
                k3bVar = new k3b(String.valueOf(num3.intValue()), null);
            } else {
                Double d8 = tucVar.s;
                k3bVar = d8 != null ? new k3b(p7b.P(d8.doubleValue()), strD1) : null;
            }
            if (k3bVar != null || !z4) {
                xtc xtcVar = xtc.y;
                if (k3bVar == null || (str = (String) k3bVar.q) == null) {
                    str = "Meta";
                }
                pw7VarW.add(new ntc(xtcVar, "Meta", str, null, tucVar.k, k3bVar != null ? (String) k3bVar.t : null, null, k3bVar != null ? num3 != null ? "/100" : "/10" : null, k3bVar == null, 72));
            }
            if (num2 == null && z4) {
                fw0Var = fw0VarO;
                z2 = z3;
                pw7Var = pw7VarW;
                r0 = 0;
                d3 = null;
            } else {
                xtc xtcVar2 = xtc.z;
                String strJ = num2 != null ? bjb.j(num2.intValue(), "%") : "RT";
                String str3 = tucVar.A;
                d3 = null;
                z2 = z3;
                fw0Var = fw0VarO;
                r0 = 0;
                String strH = str3 != null ? p7b.H(str3) : null;
                pw7Var = pw7VarW;
                pw7Var.add(new ntc(xtcVar2, "RT", strJ, null, str2, null, strH, null, num2 == null, 168));
            }
            Integer num4 = tucVar.t;
            if (num4 != null) {
                int iIntValue = num4.intValue();
                xtc xtcVar3 = xtc.A;
                String strJ2 = bjb.j(iIntValue, "%");
                String str4 = tucVar.B;
                pw7Var.add(new ntc(xtcVar3, "Popcorn", strJ2, null, str2, null, str4 != null ? p7b.H(str4) : d3, null, false, 424));
            }
            Double d9 = tucVar.n;
            if (d9 != null) {
                pw7Var.add(new ntc(xtc.B, "TMDB", p7b.P(d9.doubleValue()), tucVar.x, tucVar.o, null, null, "/10", false, 352));
            }
            Double d10 = tucVar.p;
            if (d10 != null) {
                pw7Var.add(new ntc(xtc.C, "Letterboxd", p7b.P(d10.doubleValue()), tucVar.y, tucVar.q, null, null, "/5", false, 352));
            }
            Double d11 = tucVar.u;
            if (d11 != null) {
                if (wv0Var == wv0.u) {
                    d11 = d3;
                }
                if (d11 != null) {
                    pw7Var.add(new ntc(xtc.D, "Trakt", p7b.P(d11.doubleValue()), null, null, null, null, "/10", false, 360));
                }
            }
            Double d12 = tucVar.v;
            if (d12 != null) {
                pw7Var.add(new ntc(xtc.E, "Ebert", p7b.P(d12.doubleValue()), null, null, null, null, "/4", false, 376));
            }
            ?? N = bn1.n(pw7Var);
            N.getClass();
            ArrayList arrayList = new ArrayList();
            ListIterator listIterator = N.listIterator(r0);
            while (true) {
                ow7 ow7Var = (ow7) listIterator;
                if (!ow7Var.hasNext()) {
                    break;
                }
                Object next = ow7Var.next();
                if (!wcbVar.containsKey(((ntc) next).a)) {
                    arrayList.add(next);
                }
            }
            List listN1 = ql2.n1(arrayList, new m7b(mx6Var, (byte) 1));
            boolean zContainsKey = wcbVar.containsKey(xtc.v);
            boolean zContainsKey2 = wcbVar.containsKey(xtc.D);
            if (d4 == null || wv0Var == wv0.u) {
                list = listN1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listN1) {
                    if (((ntc) obj2).a != xtc.D) {
                        arrayList2.add(obj2);
                    }
                }
                list = arrayList2;
            }
            ?? r12 = !zContainsKey ? tucVar.e : d3;
            ?? r13 = !zContainsKey ? tucVar.c : d3;
            Double d13 = !zContainsKey2 ? d4 : d3;
            ?? r15 = tucVar.D;
            if (zContainsKey2) {
                r15 = d3;
            }
            nxc nxcVar = new nxc(list, r12, r13, d13, r15, !zContainsKey2 ? tucVar.E : d3);
            suc sucVar = new suc(listN1, nxcVar, (listN1.size() <= 1 && nxcVar.g == null && nxcVar.h == null) ? r0 : 1);
            ArrayList arrayList3 = new ArrayList(rl2.t0(listN1, 10));
            Iterator it = listN1.iterator();
            while (it.hasNext()) {
                arrayList3.add(m0((ntc) it.next(), i4, z2));
            }
            boolean z5 = z2;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2 = uu5Var;
                uu5Var2.t0(objT);
            } else {
                uu5Var2 = uu5Var;
            }
            e4a e4aVar = (e4a) objT;
            a3g a3gVar = (a3g) uu5Var2.k(zc8.a);
            ?? r16 = (!a3gVar.d || a3gVar.e) ? r0 : 1;
            wa9 wa9VarC = tn1.c(xe8.u, r0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            ?? r11 = uu5Var;
            s6e.l(a3gVar.d, null, null, false, ul8.N(-804962802, new s9(z, (Object) arrayList3, (Object) sucVar, (Object) e4aVar, (byte) 21), uu5Var2), r11, 24576, 14);
            if (r16 != 0) {
                r11.i0(1023384535);
                sr9 sr9VarB = yn1.a.b(pr9Var);
                Object objT2 = r11.T();
                if (objT2 == jy1Var) {
                    objT2 = t60.v;
                    r11.t0(objT2);
                }
                tn1.a(r0, r11, rjg.b(sr9VarB, woi.a, (PointerInputEventHandler) objT2));
            } else {
                r11.i0(1660222551);
            }
            r11.r(r0);
            r11.r(true);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                r11.i0(-1651512572);
                nxc nxcVar2 = sucVar.b;
                List list2 = nxcVar2.a;
                ArrayList arrayList4 = new ArrayList(rl2.t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(m0((ntc) it2.next(), i4, z5));
                }
                tdb tdbVar = nxcVar2.b;
                ?? L0 = tdbVar != null ? ayc.l0(tdbVar) : d3;
                Integer num5 = nxcVar2.c;
                Double d14 = nxcVar2.d;
                Integer num6 = nxcVar2.e;
                tdb tdbVar2 = nxcVar2.f;
                ?? L1 = tdbVar2 != null ? ayc.l0(tdbVar2) : d3;
                boolean z6 = fw0Var.f;
                Object objT3 = r11.T();
                if (objT3 == jy1Var) {
                    objT3 = new wnc(e4aVar, (byte) 17);
                    r11.t0(objT3);
                }
                avc.d(arrayList4, (et5) objT3, L0, num5, d14, num6, L1, Integer.valueOf(i4), z6, Integer.valueOf(i3), num, d2, r11, 48, (i2 >> 9) & 126);
                ?? r14 = r11;
                r14.r(r0);
                r10 = r14;
            } else {
                r11.i0(-1650786831);
                r11.r(r0);
                r10 = r11;
            }
            if (z || !arrayList3.isEmpty()) {
                bvc.p(12.0f, -1650735464, r10, r10, pr9Var);
                r10.r(r0);
            } else {
                r10.i0(-1650680687);
                r10.r(r0);
            }
            obj = pr9Var;
            r9 = r10;
        } else {
            uu5 uu5Var3 = uu5Var;
            uu5Var3.b0();
            obj = sr9Var;
            r9 = uu5Var3;
        }
        f0d f0dVarW = r9.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((byte) 23, i, (Object) tucVar, obj, (Object) num, (Object) d2, z);
        }
    }

    public static final void p(et5 et5Var, n6d n6dVar, uu5 uu5Var, int i) {
        n6d n6dVar2;
        et5Var.getClass();
        uu5Var.k0(-1969148346);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | 16;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                n6dVar2 = (n6d) d26.R(r1d.a(n6d.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                n6dVar2 = n6dVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(n6dVar2.e, uu5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar = (cyf) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            String strD0 = ual.d0(R.string.reorder_actions_keep_one, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            m26.b(n86.q(uu5Var), do7VarA, ul8.N(1344537806, new o21((byte) 9, et5Var, zBooleanValue), uu5Var), ttf.d(pr9Var, 1.0f), ul8.N(-1978387596, new j12(do7VarA, n6dVar2, e4aVarB, hc3Var, strD0, cyfVar), uu5Var), uu5Var, 28032);
            ick.b(cyfVar, hoe.R(yn1.a.a(pr9Var, xe8.B)), uu5Var, 6, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            n6dVar2 = n6dVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(et5Var, n6dVar2, i, (byte) 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(rl7 rl7Var, h9d h9dVar, String str, sr9 sr9Var, boolean z, sr9 sr9Var2, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        cz2 cz2Var2;
        sr9 sr9VarA;
        sr9 sr9Var3;
        int i3;
        boolean z2;
        sr9 sr9VarK;
        boolean z3;
        boolean z4;
        sr9 sr9VarZ;
        boolean z5;
        sr9 sr9Var4;
        sr9 sr9Var5;
        boolean z6;
        sr9 sr9VarZ2;
        rl7Var.getClass();
        h9dVar.getClass();
        str.getClass();
        uu5Var.k0(346306449);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(rl7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(h9dVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(str) ? 256 : 128;
        }
        int i4 = i2 | 27648;
        if ((196608 & i) == 0) {
            i4 = 93184 | i2;
        }
        if ((1572864 & i) == 0) {
            cz2Var2 = cz2Var;
            i4 |= uu5Var.i(cz2Var2) ? 1048576 : 524288;
        } else {
            cz2Var2 = cz2Var;
        }
        if ((599187 & i4) == 599186 && uu5Var.G()) {
            uu5Var.b0();
            sr9Var4 = sr9Var;
            z5 = z;
            sr9Var5 = sr9Var2;
        } else {
            uu5Var.d0();
            int i5 = i & 1;
            pr9 pr9Var = pr9.q;
            if (i5 == 0 || uu5Var.D()) {
                sr9VarA = rl7Var.a(pr9Var, ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5));
                sr9Var3 = pr9Var;
                i3 = i4 & (-458753);
                z2 = true;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                sr9VarA = sr9Var2;
                i3 = i4 & (-458753);
                z2 = z;
            }
            uu5Var.s();
            uu5Var.i0(-1662944388);
            int i6 = i3 & 112;
            boolean z7 = i6 == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z7 || objT == jy1Var) {
                objT = new n8d(h9dVar, b2);
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            m14 m14VarA = gzf.a((et5) objT);
            m14 m14VarA2 = gzf.a(new i8d(str, h9dVar, (byte) 1));
            if (((Boolean) m14VarA2.getValue()).booleanValue()) {
                uu5Var.i0(-11550209);
                sr9 sr9VarO0 = bn1.o0(pr9Var, 1.0f);
                int iOrdinal = ((dsa) m14VarA.getValue()).ordinal();
                if (iOrdinal == 0) {
                    uu5Var.i0(-1662936154);
                    uu5Var.i0(-1662935720);
                    boolean z8 = i6 == 32;
                    Object objT2 = uu5Var.T();
                    if (z8 || objT2 == jy1Var) {
                        z6 = false;
                        objT2 = new e9d(h9dVar, 0 == true ? 1 : 0);
                        uu5Var.t0(objT2);
                    } else {
                        z6 = false;
                    }
                    uu5Var.r(z6);
                    sr9VarZ2 = ick.Z(pr9Var, (gt5) objT2);
                    uu5Var.r(z6);
                } else {
                    if (iOrdinal != 1) {
                        throw q8k.g(-1663429177, uu5Var, false);
                    }
                    uu5Var.i0(-1662931418);
                    uu5Var.i0(-1662930984);
                    boolean z9 = i6 == 32;
                    Object objT3 = uu5Var.T();
                    if (z9 || objT3 == jy1Var) {
                        objT3 = new e9d(h9dVar, (byte) 1);
                        uu5Var.t0(objT3);
                    }
                    uu5Var.r(false);
                    sr9VarZ2 = ick.Z(pr9Var, (gt5) objT3);
                    uu5Var.r(false);
                    z6 = false;
                }
                sr9VarK = sr9VarO0.K(sr9VarZ2);
                uu5Var.r(z6);
            } else if (str.equals(h9dVar.s.getValue())) {
                uu5Var.i0(-11093021);
                sr9 sr9VarO1 = bn1.o0(pr9Var, 1.0f);
                int iOrdinal2 = ((dsa) m14VarA.getValue()).ordinal();
                if (iOrdinal2 == 0) {
                    uu5Var.i0(-1662921420);
                    uu5Var.i0(-1662920986);
                    z3 = i6 == 32;
                    Object objT4 = uu5Var.T();
                    if (z3 || objT4 == jy1Var) {
                        objT4 = new e9d(h9dVar, (byte) 2);
                        uu5Var.t0(objT4);
                    }
                    z4 = false;
                    uu5Var.r(false);
                    sr9VarZ = ick.Z(pr9Var, (gt5) objT4);
                    uu5Var.r(false);
                } else {
                    if (iOrdinal2 != 1) {
                        throw q8k.g(-1663429177, uu5Var, false);
                    }
                    uu5Var.i0(-1662916236);
                    uu5Var.i0(-1662915802);
                    z3 = i6 == 32;
                    Object objT5 = uu5Var.T();
                    if (z3 || objT5 == jy1Var) {
                        objT5 = new e9d(h9dVar, (byte) 3);
                        uu5Var.t0(objT5);
                    }
                    z4 = false;
                    uu5Var.r(false);
                    sr9VarZ = ick.Z(pr9Var, (gt5) objT5);
                    uu5Var.r(false);
                }
                sr9VarK = sr9VarO1.K(sr9VarZ);
                uu5Var.r(z4);
            } else {
                uu5Var.i0(-10663144);
                uu5Var.r(false);
                sr9VarK = sr9VarA;
            }
            z5 = z2;
            n7b.z(h9dVar, str, sr9Var3.K(sr9VarK), z5, ((Boolean) m14VarA2.getValue()).booleanValue(), cz2Var2, uu5Var, (i3 >> 3) & 466046);
            sr9Var4 = sr9Var3;
            sr9Var5 = sr9VarA;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a9d(rl7Var, h9dVar, str, sr9Var4, z5, sr9Var5, cz2Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:111:0x0403  */
    /* JADX WARN: Code duplicated, block: B:114:0x041c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0444  */
    /* JADX WARN: Code duplicated, block: B:117:0x0448  */
    /* JADX WARN: Code duplicated, block: B:120:0x0492  */
    /* JADX WARN: Code duplicated, block: B:122:0x04af  */
    /* JADX WARN: Code duplicated, block: B:124:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:125:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:132:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:134:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:135:0x0503  */
    /* JADX WARN: Code duplicated, block: B:137:0x050d  */
    /* JADX WARN: Code duplicated, block: B:140:0x051f  */
    /* JADX WARN: Code duplicated, block: B:142:0x053f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0552  */
    /* JADX WARN: Code duplicated, block: B:145:0x0565  */
    /* JADX WARN: Code duplicated, block: B:147:0x056c  */
    /* JADX WARN: Code duplicated, block: B:148:0x057e  */
    /* JADX WARN: Code duplicated, block: B:151:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:153:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:156:0x063c  */
    /* JADX WARN: Code duplicated, block: B:158:0x064c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0663  */
    /* JADX WARN: Code duplicated, block: B:163:0x0677  */
    /* JADX WARN: Code duplicated, block: B:164:0x0684  */
    /* JADX WARN: Code duplicated, block: B:167:0x0695  */
    /* JADX WARN: Code duplicated, block: B:168:0x0697  */
    /* JADX WARN: Code duplicated, block: B:171:0x069f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:174:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:177:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:179:0x06ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:184:0x0715 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0717  */
    /* JADX WARN: Code duplicated, block: B:188:0x0735  */
    /* JADX WARN: Code duplicated, block: B:190:0x0752  */
    /* JADX WARN: Code duplicated, block: B:193:0x0765  */
    /* JADX WARN: Code duplicated, block: B:194:0x0773  */
    /* JADX WARN: Code duplicated, block: B:196:0x077f  */
    /* JADX WARN: Code duplicated, block: B:200:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:201:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x07c3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18, types: [int] */
    /* JADX WARN: Type inference failed for: r15v26 */
    public static final void r(jld jldVar, et5 et5Var, gt5 gt5Var, gt5 gt5Var2, vt5 vt5Var, gt5 gt5Var3, gt5 gt5Var4, qnc qncVar, fj3 fj3Var, uu5 uu5Var, int i) {
        qnc qncVar2;
        fj3 fj3Var2;
        uu5 uu5Var2;
        int i2;
        qnc qncVar3;
        int i3;
        fj3 fj3Var3;
        uu5 uu5Var3;
        ?? arrayList;
        String strValueOf;
        boolean z;
        Object[] objArr;
        jy1 jy1Var;
        boolean z2;
        boolean z3;
        jy1 jy1Var2;
        jy1 jy1Var3;
        cz2 cz2Var;
        boolean z4;
        pr9 pr9Var;
        e00 e00Var;
        za7 za7Var;
        Object ogbVar;
        za7 za7Var2;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        e00 e00Var5;
        uu5 uu5Var4;
        e4a e4aVar;
        boolean z5;
        rg1 rg1Var;
        jy1 jy1Var4;
        boolean z6;
        e4a e4aVar2;
        e4a e4aVar3;
        ml7 ml7Var;
        ea6 ea6Var;
        boolean z7;
        boolean zI;
        Object objT;
        uu5 uu5Var5;
        boolean z8;
        Object objT2;
        uu5 uu5Var6;
        ml7 ml7Var2;
        boolean z9;
        e4a e4aVar4;
        e4a e4aVar5;
        ea6 ea6Var2;
        jy1 jy1Var5;
        boolean z10;
        Object obj;
        uu5 uu5Var7;
        boolean z11;
        uu5 uu5Var8;
        l1i l1iVar;
        Object objT3;
        qnc qncVar4;
        fj3 fj3Var4;
        boolean z12;
        hai haiVar;
        Object objT4;
        ?? r15;
        boolean zI2;
        Object objT5;
        Object obj2;
        boolean zI3;
        Object objT6;
        Object objT7;
        Object objT8;
        e4a e4aVar6;
        boolean z13;
        boolean z14;
        Object objT9;
        uu5 uu5Var9 = uu5Var;
        jldVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        vt5Var.getClass();
        gt5Var3.getClass();
        uu5Var9.k0(246765063);
        int i4 = i | (uu5Var9.i(jldVar) ? 4 : 2) | (uu5Var9.i(et5Var) ? 32 : 16) | (uu5Var9.i(gt5Var) ? 256 : 128) | (uu5Var9.i(gt5Var2) ? 2048 : 1024) | (uu5Var9.i(vt5Var) ? 16384 : 8192) | (uu5Var9.i(gt5Var3) ? 131072 : 65536) | (uu5Var9.i(gt5Var4) ? 1048576 : 524288) | 37748736;
        if (uu5Var9.Y(i4 & 1, (38347923 & i4) != 38347922)) {
            uu5Var9.d0();
            if ((i & 1) == 0 || uu5Var9.D()) {
                wzi wziVarA = zl9.a(uu5Var9);
                zk4 zk4Var = zl9.a;
                uu5 uu5Var10 = uu5Var9;
                i2 = 0;
                qncVar3 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var9.k(zk4Var), v76.I(wziVarA), uu5Var10);
                wzi wziVarA2 = zl9.a(uu5Var10);
                i3 = i4 & (-264241153);
                fj3Var3 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var10.k(zk4Var), v76.I(wziVarA2), uu5Var10);
                uu5Var3 = uu5Var10;
            } else {
                uu5Var9.b0();
                i3 = i4 & (-264241153);
                qncVar3 = qncVar;
                uu5Var3 = uu5Var9;
                i2 = 0;
                fj3Var3 = fj3Var;
            }
            int i5 = i3;
            uu5Var3.s();
            e4a e4aVarB = zsk.B(jldVar.g, uu5Var3);
            ml7 ml7VarA = pl7.a(i2, 3, uu5Var3);
            whc whcVarO0 = leg.O0(uu5Var3);
            Object objT10 = uu5Var3.T();
            jy1 jy1Var6 = a13.a;
            if (objT10 == jy1Var6) {
                objT10 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT10);
            }
            e4a e4aVar7 = (e4a) objT10;
            Object objT11 = uu5Var3.T();
            if (objT11 == jy1Var6) {
                objT11 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT11);
            }
            e4a e4aVar8 = (e4a) objT11;
            Object objT12 = uu5Var3.T();
            if (objT12 == jy1Var6) {
                objT12 = tl8.B(null);
                uu5Var3.t0(objT12);
            }
            e4a e4aVar9 = (e4a) objT12;
            Object objT13 = uu5Var3.T();
            if (objT13 == jy1Var6) {
                objT13 = tl8.B(null);
                uu5Var3.t0(objT13);
            }
            e4a e4aVar10 = (e4a) objT13;
            of9 of9Var = (of9) uu5Var3.k(pf9.a);
            if (((ald) e4aVarB.getValue()).o.isEmpty()) {
                arrayList = ((ald) e4aVarB.getValue()).f;
            } else {
                mx6 mx6Var = ((ald) e4aVarB.getValue()).f;
                arrayList = new ArrayList();
                Iterator it = mx6Var.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    cmd cmdVar = (cmd) next;
                    deb debVar = ((ald) e4aVarB.getValue()).o;
                    Iterator it2 = it;
                    if (cmdVar instanceof amd) {
                        strValueOf = String.valueOf(((amd) cmdVar).a.c.a);
                        z = true;
                    } else {
                        if (cmdVar instanceof bmd) {
                            strValueOf = String.valueOf(((bmd) cmdVar).a.c.a);
                        } else {
                            if (!(cmdVar instanceof zld)) {
                                qp3.c();
                                return;
                            }
                            strValueOf = String.valueOf(((zld) cmdVar).a.c.a);
                        }
                        z = false;
                    }
                    if (!s6e.L(of9Var, strValueOf, z, debVar)) {
                        arrayList.add(next);
                    }
                    it = it2;
                    i2 = 0;
                }
            }
            Object[] objArr2 = new Object[i2];
            boolean zI4 = uu5Var3.i(jldVar);
            Object objT14 = uu5Var3.T();
            if (zI4 || objT14 == jy1Var6) {
                objArr = objArr2;
                jy1Var = jy1Var6;
                ogb ogbVar2 = new ogb(0, jldVar, jld.class, "loadMore", "loadMore()V", 0, (byte) 14);
                uu5Var3.t0(ogbVar2);
                objT14 = ogbVar2;
            } else {
                objArr = objArr2;
                jy1Var = jy1Var6;
            }
            v76.f(ml7VarA, 9, objArr, null, (et5) ((fu5) objT14), uu5Var3, 48, 8);
            boolean zBooleanValue = ((Boolean) uu5Var3.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var3);
            float fD = 0.0f;
            if (zBooleanValue) {
                uu5Var3.i0(918076565);
                WeakHashMap weakHashMap = mak.w;
                fD = 0.0f + nal.c(e9e.j(uu5Var3).f, uu5Var3).d() + 56.0f;
                z2 = false;
            } else {
                z2 = false;
                uu5Var3.i0(918079241);
            }
            uu5Var3.r(z2);
            float f2 = fD;
            boolean z15 = z2;
            cz2 cz2VarN = ul8.N(-839429313, new czb(et5Var, (Object) gt5Var3, (Object) e4aVarB, (Object) e4aVar8, e4aVar7, (byte) 9), uu5Var3);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
            rg1 rg1Var2 = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var2, z15);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarD);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z16 = uu5Var3.T;
            za7 za7Var3 = ci7.l0;
            if (z16) {
                uu5Var3.l(za7Var3);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var6 = akd.y;
            tl8.P(e00Var6, uu5Var3, wa9VarC);
            e00 e00Var7 = akd.x;
            tl8.P(e00Var7, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            fj3 fj3Var5 = fj3Var3;
            e00 e00Var8 = akd.z;
            tl8.P(e00Var8, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var9 = akd.w;
            tl8.P(e00Var9, uu5Var3, sr9VarF0);
            yn1 yn1Var = yn1.a;
            tn1.a(0, uu5Var3, v76.w(n86.l(yn1Var.b(pr9Var2), ea6VarQ, -2.0f, uu5Var3), ((pl8) uu5Var3.k(sl8.a)).a.n, qt.e));
            sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            jy1 jy1Var7 = jy1Var;
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarD2);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var3);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var6, uu5Var3, bo2VarA);
            tl8.P(e00Var7, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var8, uu5Var3);
            tl8.P(e00Var9, uu5Var3, sr9VarF1);
            if (zBooleanValue) {
                z3 = false;
                uu5Var3.i0(-1102133793);
            } else {
                bvc.r(uu5Var3, -2113762933, 6, cz2VarN, uu5Var3);
                z3 = false;
            }
            uu5Var3.r(z3);
            sr9 sr9VarF = ttf.f(new xj7(1.0f, true), 1.0f);
            boolean z17 = ((ald) e4aVarB.getValue()).i;
            boolean zI5 = uu5Var3.i(jldVar);
            Object objT15 = uu5Var3.T();
            if (zI5) {
                jy1Var2 = jy1Var7;
            } else {
                jy1Var2 = jy1Var7;
                if (objT15 != jy1Var2) {
                    cz2Var = cz2VarN;
                    z4 = z17;
                    jy1Var3 = jy1Var2;
                    ogbVar = objT15;
                    pr9Var = pr9Var2;
                    e00Var = e00Var9;
                    za7Var = za7Var3;
                }
                sr9 sr9VarN0 = leg.N0(sr9VarF, z4, whcVarO0, false, (et5) ((fu5) ogbVar), 12);
                wa9 wa9VarC2 = tn1.c(r23, false);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarN0);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var6, uu5Var3, wa9VarC2);
                tl8.P(e00Var7, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var8, uu5Var3);
                tl8.P(e00Var, uu5Var3, sr9VarF2);
                if (((ald) e4aVarB.getValue()).g) {
                    uu5Var3.i0(1250876778);
                    sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC3 = tn1.c(xe8.y, false);
                    int iHashCode4 = Long.hashCode(uu5Var3.U);
                    scb scbVarM4 = uu5Var3.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarD3);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var6, uu5Var3, wa9VarC3);
                    tl8.P(e00Var7, uu5Var3, scbVarM4);
                    tb2.x(iHashCode4, uu5Var3, e00Var8, uu5Var3);
                    tl8.P(e00Var, uu5Var3, sr9VarF3);
                    za7Var2 = za7Var;
                    e00Var4 = e00Var8;
                    e00Var5 = e00Var;
                    uu5 uu5Var11 = uu5Var3;
                    e00Var2 = e00Var7;
                    rg1Var = rg1Var2;
                    e4aVar = e4aVar7;
                    e00Var3 = e00Var6;
                    z5 = true;
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var11, 0, 63);
                    uu5Var11.r(true);
                    uu5Var11.r(false);
                    z7 = false;
                    uu5Var5 = uu5Var11;
                } else {
                    za7Var2 = za7Var;
                    e00Var2 = e00Var7;
                    e00Var3 = e00Var6;
                    e00Var4 = e00Var8;
                    e00Var5 = e00Var;
                    uu5Var4 = uu5Var3;
                    e4aVar = r24;
                    z5 = true;
                    rg1Var = r23;
                    if (((ald) e4aVarB.getValue()).n) {
                        uu5Var4.i0(1251118051);
                        if ((i5 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objT2 = uu5Var4.T();
                        jy1Var4 = jy1Var3;
                        if (z8 || objT2 == jy1Var4) {
                            objT2 = new dk1(et5Var, null, (byte) 4);
                            uu5Var4.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var4, woi.a);
                        z6 = false;
                        uu5Var4.r(false);
                    } else {
                        jy1Var4 = jy1Var3;
                        z6 = false;
                        if (((ald) e4aVarB.getValue()).m) {
                            uu5Var4.i0(1251243849);
                            b(0, uu5Var4, ual.d0(R.string.saved_filter_cant_open, uu5Var4));
                            uu5Var4.r(false);
                        } else if (((ald) e4aVarB.getValue()).l) {
                            uu5Var4.i0(317462067);
                            zI = uu5Var4.i(jldVar);
                            objT = uu5Var4.T();
                            if (zI || objT == jy1Var4) {
                                ogb ogbVar3 = new ogb(0, jldVar, jld.class, "refresh", "refresh()V", 0, (byte) 16);
                                uu5Var4.t0(ogbVar3);
                                objT = ogbVar3;
                            }
                            z6 = false;
                            c((et5) ((fu5) objT), uu5Var4, 0);
                            uu5Var4.r(false);
                        } else if (((k0) ((ald) e4aVarB.getValue()).f).isEmpty()) {
                            uu5Var4.i0(1251479914);
                            z6 = false;
                            b(0, uu5Var4, ual.d0(R.string.smart_list_no_results, uu5Var4));
                            uu5Var4.r(false);
                        } else {
                            z6 = false;
                            if (arrayList.isEmpty()) {
                                uu5Var4.i0(1251640122);
                                b(0, uu5Var4, ual.d0(R.string.smart_list_no_results, uu5Var4));
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(317477777);
                                boolean z18 = ((ald) e4aVarB.getValue()).h;
                                jy1Var3 = jy1Var4;
                                e4aVar2 = e4aVar9;
                                e4aVar3 = e4aVar10;
                                t(arrayList, z18, r15, r25, f2, ul8.N(-468206181, new tg0((Object) gt5Var, (Object) gt5Var2, (Object) vt5Var, (Object) e4aVar2, (Object) e4aVar3, (byte) 16), uu5Var4), uu5Var4, 196608);
                                ml7Var = r15;
                                ea6Var = r25;
                                uu5 uu5Var12 = uu5Var4;
                                z7 = false;
                                uu5Var12.r(false);
                                uu5Var6 = uu5Var12;
                            }
                            sr9 sr9VarJ0 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                            wa9 wa9VarC4 = tn1.c(rg1Var, z7);
                            int iHashCode5 = Long.hashCode(uu5Var6.U);
                            scb scbVarM5 = uu5Var6.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var6, sr9VarJ0);
                            uu5Var6.m0();
                            if (uu5Var6.T) {
                                uu5Var6.l(za7Var2);
                            } else {
                                uu5Var6.w0();
                            }
                            tl8.P(e00Var3, uu5Var6, wa9VarC4);
                            tl8.P(e00Var2, uu5Var6, scbVarM5);
                            tb2.x(iHashCode5, uu5Var6, e00Var4, uu5Var6);
                            tl8.P(e00Var5, uu5Var6, sr9VarF4);
                            ml7Var2 = ml7Var;
                            z9 = z5;
                            e4aVar4 = e4aVar2;
                            e4aVar5 = e4aVar3;
                            ea6Var2 = ea6Var;
                            jy1Var5 = jy1Var3;
                            mhc.a.a(whcVarO0, ((ald) e4aVarB.getValue()).i, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
                            lra.x(uu5Var, z9, z9, z9);
                            if (zBooleanValue) {
                                uu5Var.i0(-477934493);
                                m26.e(ea6Var2, ml7Var2, cz2Var, uu5Var, 384);
                                z10 = false;
                            } else {
                                z10 = false;
                                uu5Var.i0(-1931015499);
                            }
                            uu5Var.r(z10);
                            uu5Var.r(z9);
                            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                                uu5Var.i0(-1600839530);
                                String str = ((ald) e4aVarB.getValue()).b;
                                objT8 = uu5Var.T();
                                if (objT8 == jy1Var5) {
                                    e4aVar6 = e4aVar;
                                    objT8 = new wnc(e4aVar6, (byte) 23);
                                    uu5Var.t0(objT8);
                                } else {
                                    e4aVar6 = e4aVar;
                                }
                                et5 et5Var2 = (et5) objT8;
                                obj = jldVar;
                                boolean zI6 = uu5Var.i(obj);
                                if ((i5 & 112) == 32) {
                                    z13 = z9;
                                } else {
                                    z13 = false;
                                }
                                z14 = zI6 | z13;
                                objT9 = uu5Var.T();
                                if (z14 || objT9 == jy1Var5) {
                                    objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                                    uu5Var.t0(objT9);
                                }
                                jz1.j(str, false, et5Var2, (et5) objT9, null, uu5Var, 432);
                                uu5Var7 = uu5Var;
                                uu5Var7.r(false);
                            } else {
                                obj = jldVar;
                                uu5Var7 = uu5Var;
                                uu5Var7.i0(-1600527205);
                                uu5Var7.r(false);
                            }
                            if (((Boolean) r20.getValue()).booleanValue()) {
                                uu5Var7.i0(-1600492578);
                                deb debVar2 = ((ald) e4aVarB.getValue()).o;
                                zI2 = uu5Var7.i(obj);
                                objT5 = uu5Var7.T();
                                if (!zI2 || objT5 == jy1Var5) {
                                    obj2 = obj;
                                    wfb wfbVar = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                                    uu5Var7.t0(wfbVar);
                                    objT5 = wfbVar;
                                } else {
                                    obj2 = obj;
                                }
                                gt5 gt5Var5 = (gt5) ((fu5) objT5);
                                zI3 = uu5Var7.i(obj2);
                                objT6 = uu5Var7.T();
                                if (zI3 || objT6 == jy1Var5) {
                                    ogb ogbVar4 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                                    uu5Var7.t0(ogbVar4);
                                    objT6 = ogbVar4;
                                }
                                et5 et5Var3 = (et5) ((fu5) objT6);
                                objT7 = uu5Var7.T();
                                if (objT7 == jy1Var5) {
                                    objT7 = new wnc(e4aVar8, (byte) 26);
                                    uu5Var7.t0(objT7);
                                }
                                uu5 uu5Var13 = uu5Var7;
                                s6e.m(debVar2, gt5Var5, et5Var3, (et5) objT7, uu5Var13, 3072);
                                uu5 uu5Var14 = uu5Var13;
                                z11 = false;
                                uu5Var14.r(false);
                                uu5Var8 = uu5Var14;
                            } else {
                                uu5 uu5Var15 = uu5Var7;
                                z11 = false;
                                uu5Var15.i0(-1600249445);
                                uu5Var15.r(false);
                                uu5Var8 = uu5Var15;
                            }
                            l1iVar = (l1i) e4aVar4.getValue();
                            if (l1iVar == null) {
                                uu5Var8.i0(-1600219252);
                                uu5Var8.r(z11);
                                qncVar4 = qncVar3;
                                fj3Var4 = fj3Var5;
                                z12 = z11;
                            } else {
                                uu5Var8.i0(-1600219251);
                                objT3 = uu5Var8.T();
                                if (objT3 == jy1Var5) {
                                    objT3 = new wnc(e4aVar4, (byte) 27);
                                    uu5Var8.t0(objT3);
                                }
                                qncVar4 = qncVar3;
                                fj3Var4 = fj3Var5;
                                roc.b(l1iVar, qncVar4, (et5) objT3, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 6) & 57344), 72);
                                z12 = false;
                                uu5Var8.r(false);
                            }
                            haiVar = (hai) e4aVar5.getValue();
                            if (haiVar == null) {
                                uu5Var8.i0(-1599930704);
                                uu5Var8.r(z12);
                                r15 = z12;
                            } else {
                                uu5Var8.i0(-1599930703);
                                objT4 = uu5Var8.T();
                                if (objT4 == jy1Var5) {
                                    objT4 = new wnc(e4aVar5, (byte) 28);
                                    uu5Var8.t0(objT4);
                                }
                                roc.c(haiVar, qncVar4, (et5) objT4, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 3) & 458752));
                                r15 = 0;
                                uu5Var8.r(false);
                            }
                            tl8.b(fj3Var4, uu5Var8, r15);
                            qncVar2 = qncVar4;
                            fj3Var2 = fj3Var4;
                            uu5Var2 = uu5Var8;
                        }
                    }
                    z7 = z6;
                    uu5Var5 = uu5Var4;
                    jy1Var3 = jy1Var4;
                }
                e4aVar2 = e4aVar9;
                e4aVar3 = e4aVar10;
                ea6Var = ea6VarQ;
                ml7Var = ml7VarA;
                uu5Var6 = uu5Var5;
                sr9 sr9VarJ1 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                wa9 wa9VarC5 = tn1.c(rg1Var, z7);
                int iHashCode6 = Long.hashCode(uu5Var6.U);
                scb scbVarM6 = uu5Var6.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var6, sr9VarJ1);
                uu5Var6.m0();
                if (uu5Var6.T) {
                    uu5Var6.l(za7Var2);
                } else {
                    uu5Var6.w0();
                }
                tl8.P(e00Var3, uu5Var6, wa9VarC5);
                tl8.P(e00Var2, uu5Var6, scbVarM6);
                tb2.x(iHashCode6, uu5Var6, e00Var4, uu5Var6);
                tl8.P(e00Var5, uu5Var6, sr9VarF5);
                ml7Var2 = ml7Var;
                z9 = z5;
                e4aVar4 = e4aVar2;
                e4aVar5 = e4aVar3;
                ea6Var2 = ea6Var;
                jy1Var5 = jy1Var3;
                mhc.a.a(whcVarO0, ((ald) e4aVarB.getValue()).i, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
                lra.x(uu5Var, z9, z9, z9);
                if (zBooleanValue) {
                    uu5Var.i0(-477934493);
                    m26.e(ea6Var2, ml7Var2, cz2Var, uu5Var, 384);
                    z10 = false;
                } else {
                    z10 = false;
                    uu5Var.i0(-1931015499);
                }
                uu5Var.r(z10);
                uu5Var.r(z9);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    uu5Var.i0(-1600839530);
                    String str2 = ((ald) e4aVarB.getValue()).b;
                    objT8 = uu5Var.T();
                    if (objT8 == jy1Var5) {
                        e4aVar6 = e4aVar;
                        objT8 = new wnc(e4aVar6, (byte) 23);
                        uu5Var.t0(objT8);
                    } else {
                        e4aVar6 = e4aVar;
                    }
                    et5 et5Var4 = (et5) objT8;
                    obj = jldVar;
                    boolean zI7 = uu5Var.i(obj);
                    if ((i5 & 112) == 32) {
                        z13 = z9;
                    } else {
                        z13 = false;
                    }
                    z14 = zI7 | z13;
                    objT9 = uu5Var.T();
                    if (z14) {
                        objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                        uu5Var.t0(objT9);
                    } else {
                        objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                        uu5Var.t0(objT9);
                    }
                    jz1.j(str2, false, et5Var4, (et5) objT9, null, uu5Var, 432);
                    uu5Var7 = uu5Var;
                    uu5Var7.r(false);
                } else {
                    obj = jldVar;
                    uu5Var7 = uu5Var;
                    uu5Var7.i0(-1600527205);
                    uu5Var7.r(false);
                }
                if (((Boolean) r20.getValue()).booleanValue()) {
                    uu5Var7.i0(-1600492578);
                    deb debVar3 = ((ald) e4aVarB.getValue()).o;
                    zI2 = uu5Var7.i(obj);
                    objT5 = uu5Var7.T();
                    if (zI2) {
                        obj2 = obj;
                        wfb wfbVar2 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                        uu5Var7.t0(wfbVar2);
                        objT5 = wfbVar2;
                    } else {
                        obj2 = obj;
                        wfb wfbVar3 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                        uu5Var7.t0(wfbVar3);
                        objT5 = wfbVar3;
                    }
                    gt5 gt5Var6 = (gt5) ((fu5) objT5);
                    zI3 = uu5Var7.i(obj2);
                    objT6 = uu5Var7.T();
                    if (zI3) {
                        ogb ogbVar5 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                        uu5Var7.t0(ogbVar5);
                        objT6 = ogbVar5;
                    } else {
                        ogb ogbVar6 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                        uu5Var7.t0(ogbVar6);
                        objT6 = ogbVar6;
                    }
                    et5 et5Var5 = (et5) ((fu5) objT6);
                    objT7 = uu5Var7.T();
                    if (objT7 == jy1Var5) {
                        objT7 = new wnc(e4aVar8, (byte) 26);
                        uu5Var7.t0(objT7);
                    }
                    uu5 uu5Var16 = uu5Var7;
                    s6e.m(debVar3, gt5Var6, et5Var5, (et5) objT7, uu5Var16, 3072);
                    uu5 uu5Var17 = uu5Var16;
                    z11 = false;
                    uu5Var17.r(false);
                    uu5Var8 = uu5Var17;
                } else {
                    uu5 uu5Var18 = uu5Var7;
                    z11 = false;
                    uu5Var18.i0(-1600249445);
                    uu5Var18.r(false);
                    uu5Var8 = uu5Var18;
                }
                l1iVar = (l1i) e4aVar4.getValue();
                if (l1iVar == null) {
                    uu5Var8.i0(-1600219252);
                    uu5Var8.r(z11);
                    qncVar4 = qncVar3;
                    fj3Var4 = fj3Var5;
                    z12 = z11;
                } else {
                    uu5Var8.i0(-1600219251);
                    objT3 = uu5Var8.T();
                    if (objT3 == jy1Var5) {
                        objT3 = new wnc(e4aVar4, (byte) 27);
                        uu5Var8.t0(objT3);
                    }
                    qncVar4 = qncVar3;
                    fj3Var4 = fj3Var5;
                    roc.b(l1iVar, qncVar4, (et5) objT3, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 6) & 57344), 72);
                    z12 = false;
                    uu5Var8.r(false);
                }
                haiVar = (hai) e4aVar5.getValue();
                if (haiVar == null) {
                    uu5Var8.i0(-1599930704);
                    uu5Var8.r(z12);
                    r15 = z12;
                } else {
                    uu5Var8.i0(-1599930703);
                    objT4 = uu5Var8.T();
                    if (objT4 == jy1Var5) {
                        objT4 = new wnc(e4aVar5, (byte) 28);
                        uu5Var8.t0(objT4);
                    }
                    roc.c(haiVar, qncVar4, (et5) objT4, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 3) & 458752));
                    r15 = 0;
                    uu5Var8.r(false);
                }
                tl8.b(fj3Var4, uu5Var8, r15);
                qncVar2 = qncVar4;
                fj3Var2 = fj3Var4;
                uu5Var2 = uu5Var8;
            }
            cz2Var = cz2VarN;
            za7Var = za7Var3;
            e00Var = e00Var9;
            z4 = z17;
            jy1Var3 = jy1Var2;
            pr9Var = pr9Var2;
            ogbVar = new ogb(0, jldVar, jld.class, "refresh", "refresh()V", 0, (byte) 15);
            uu5Var3.t0(ogbVar);
            sr9 sr9VarN1 = leg.N0(sr9VarF, z4, whcVarO0, false, (et5) ((fu5) ogbVar), 12);
            wa9 wa9VarC6 = tn1.c(r23, false);
            int iHashCode7 = Long.hashCode(uu5Var3.U);
            scb scbVarM7 = uu5Var3.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var3, sr9VarN1);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var6, uu5Var3, wa9VarC6);
            tl8.P(e00Var7, uu5Var3, scbVarM7);
            tb2.x(iHashCode7, uu5Var3, e00Var8, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF6);
            if (((ald) e4aVarB.getValue()).g) {
                uu5Var3.i0(1250876778);
                sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC7 = tn1.c(xe8.y, false);
                int iHashCode8 = Long.hashCode(uu5Var3.U);
                scb scbVarM8 = uu5Var3.m();
                sr9 sr9VarF7 = v7h.f0(uu5Var3, sr9VarD4);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var6, uu5Var3, wa9VarC7);
                tl8.P(e00Var7, uu5Var3, scbVarM8);
                tb2.x(iHashCode8, uu5Var3, e00Var8, uu5Var3);
                tl8.P(e00Var, uu5Var3, sr9VarF7);
                za7Var2 = za7Var;
                e00Var4 = e00Var8;
                e00Var5 = e00Var;
                uu5 uu5Var19 = uu5Var3;
                e00Var2 = e00Var7;
                rg1Var = rg1Var2;
                e4aVar = e4aVar7;
                e00Var3 = e00Var6;
                z5 = true;
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var19, 0, 63);
                uu5Var19.r(true);
                uu5Var19.r(false);
                z7 = false;
                uu5Var5 = uu5Var19;
            } else {
                za7Var2 = za7Var;
                e00Var2 = e00Var7;
                e00Var3 = e00Var6;
                e00Var4 = e00Var8;
                e00Var5 = e00Var;
                uu5Var4 = uu5Var3;
                e4aVar = r24;
                z5 = true;
                rg1Var = r23;
                if (((ald) e4aVarB.getValue()).n) {
                    uu5Var4.i0(1251118051);
                    if ((i5 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objT2 = uu5Var4.T();
                    jy1Var4 = jy1Var3;
                    if (z8) {
                        objT2 = new dk1(et5Var, null, (byte) 4);
                        uu5Var4.t0(objT2);
                    } else {
                        objT2 = new dk1(et5Var, null, (byte) 4);
                        uu5Var4.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var4, woi.a);
                    z6 = false;
                    uu5Var4.r(false);
                } else {
                    jy1Var4 = jy1Var3;
                    z6 = false;
                    if (((ald) e4aVarB.getValue()).m) {
                        uu5Var4.i0(1251243849);
                        b(0, uu5Var4, ual.d0(R.string.saved_filter_cant_open, uu5Var4));
                        uu5Var4.r(false);
                    } else if (((ald) e4aVarB.getValue()).l) {
                        uu5Var4.i0(317462067);
                        zI = uu5Var4.i(jldVar);
                        objT = uu5Var4.T();
                        if (zI) {
                            ogb ogbVar7 = new ogb(0, jldVar, jld.class, "refresh", "refresh()V", 0, (byte) 16);
                            uu5Var4.t0(ogbVar7);
                            objT = ogbVar7;
                        } else {
                            ogb ogbVar8 = new ogb(0, jldVar, jld.class, "refresh", "refresh()V", 0, (byte) 16);
                            uu5Var4.t0(ogbVar8);
                            objT = ogbVar8;
                        }
                        z6 = false;
                        c((et5) ((fu5) objT), uu5Var4, 0);
                        uu5Var4.r(false);
                    } else if (((k0) ((ald) e4aVarB.getValue()).f).isEmpty()) {
                        uu5Var4.i0(1251479914);
                        z6 = false;
                        b(0, uu5Var4, ual.d0(R.string.smart_list_no_results, uu5Var4));
                        uu5Var4.r(false);
                    } else {
                        z6 = false;
                        if (arrayList.isEmpty()) {
                            uu5Var4.i0(1251640122);
                            b(0, uu5Var4, ual.d0(R.string.smart_list_no_results, uu5Var4));
                            uu5Var4.r(false);
                        } else {
                            uu5Var4.i0(317477777);
                            boolean z19 = ((ald) e4aVarB.getValue()).h;
                            jy1Var3 = jy1Var4;
                            e4aVar2 = e4aVar9;
                            e4aVar3 = e4aVar10;
                            t(arrayList, z19, r15, r25, f2, ul8.N(-468206181, new tg0((Object) gt5Var, (Object) gt5Var2, (Object) vt5Var, (Object) e4aVar2, (Object) e4aVar3, (byte) 16), uu5Var4), uu5Var4, 196608);
                            ml7Var = r15;
                            ea6Var = r25;
                            uu5 uu5Var110 = uu5Var4;
                            z7 = false;
                            uu5Var110.r(false);
                            uu5Var6 = uu5Var110;
                        }
                        sr9 sr9VarJ2 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
                        wa9 wa9VarC8 = tn1.c(rg1Var, z7);
                        int iHashCode9 = Long.hashCode(uu5Var6.U);
                        scb scbVarM9 = uu5Var6.m();
                        sr9 sr9VarF8 = v7h.f0(uu5Var6, sr9VarJ2);
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var2);
                        } else {
                            uu5Var6.w0();
                        }
                        tl8.P(e00Var3, uu5Var6, wa9VarC8);
                        tl8.P(e00Var2, uu5Var6, scbVarM9);
                        tb2.x(iHashCode9, uu5Var6, e00Var4, uu5Var6);
                        tl8.P(e00Var5, uu5Var6, sr9VarF8);
                        ml7Var2 = ml7Var;
                        z9 = z5;
                        e4aVar4 = e4aVar2;
                        e4aVar5 = e4aVar3;
                        ea6Var2 = ea6Var;
                        jy1Var5 = jy1Var3;
                        mhc.a.a(whcVarO0, ((ald) e4aVarB.getValue()).i, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
                        lra.x(uu5Var, z9, z9, z9);
                        if (zBooleanValue) {
                            uu5Var.i0(-477934493);
                            m26.e(ea6Var2, ml7Var2, cz2Var, uu5Var, 384);
                            z10 = false;
                        } else {
                            z10 = false;
                            uu5Var.i0(-1931015499);
                        }
                        uu5Var.r(z10);
                        uu5Var.r(z9);
                        if (((Boolean) e4aVar.getValue()).booleanValue()) {
                            uu5Var.i0(-1600839530);
                            String str3 = ((ald) e4aVarB.getValue()).b;
                            objT8 = uu5Var.T();
                            if (objT8 == jy1Var5) {
                                e4aVar6 = e4aVar;
                                objT8 = new wnc(e4aVar6, (byte) 23);
                                uu5Var.t0(objT8);
                            } else {
                                e4aVar6 = e4aVar;
                            }
                            et5 et5Var6 = (et5) objT8;
                            obj = jldVar;
                            boolean zI8 = uu5Var.i(obj);
                            if ((i5 & 112) == 32) {
                                z13 = z9;
                            } else {
                                z13 = false;
                            }
                            z14 = zI8 | z13;
                            objT9 = uu5Var.T();
                            if (z14) {
                                objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                                uu5Var.t0(objT9);
                            } else {
                                objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                                uu5Var.t0(objT9);
                            }
                            jz1.j(str3, false, et5Var6, (et5) objT9, null, uu5Var, 432);
                            uu5Var7 = uu5Var;
                            uu5Var7.r(false);
                        } else {
                            obj = jldVar;
                            uu5Var7 = uu5Var;
                            uu5Var7.i0(-1600527205);
                            uu5Var7.r(false);
                        }
                        if (((Boolean) r20.getValue()).booleanValue()) {
                            uu5Var7.i0(-1600492578);
                            deb debVar4 = ((ald) e4aVarB.getValue()).o;
                            zI2 = uu5Var7.i(obj);
                            objT5 = uu5Var7.T();
                            if (zI2) {
                                obj2 = obj;
                                wfb wfbVar4 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                                uu5Var7.t0(wfbVar4);
                                objT5 = wfbVar4;
                            } else {
                                obj2 = obj;
                                wfb wfbVar5 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                                uu5Var7.t0(wfbVar5);
                                objT5 = wfbVar5;
                            }
                            gt5 gt5Var7 = (gt5) ((fu5) objT5);
                            zI3 = uu5Var7.i(obj2);
                            objT6 = uu5Var7.T();
                            if (zI3) {
                                ogb ogbVar9 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                                uu5Var7.t0(ogbVar9);
                                objT6 = ogbVar9;
                            } else {
                                ogb ogbVar10 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                                uu5Var7.t0(ogbVar10);
                                objT6 = ogbVar10;
                            }
                            et5 et5Var7 = (et5) ((fu5) objT6);
                            objT7 = uu5Var7.T();
                            if (objT7 == jy1Var5) {
                                objT7 = new wnc(e4aVar8, (byte) 26);
                                uu5Var7.t0(objT7);
                            }
                            uu5 uu5Var111 = uu5Var7;
                            s6e.m(debVar4, gt5Var7, et5Var7, (et5) objT7, uu5Var111, 3072);
                            uu5 uu5Var112 = uu5Var111;
                            z11 = false;
                            uu5Var112.r(false);
                            uu5Var8 = uu5Var112;
                        } else {
                            uu5 uu5Var113 = uu5Var7;
                            z11 = false;
                            uu5Var113.i0(-1600249445);
                            uu5Var113.r(false);
                            uu5Var8 = uu5Var113;
                        }
                        l1iVar = (l1i) e4aVar4.getValue();
                        if (l1iVar == null) {
                            uu5Var8.i0(-1600219252);
                            uu5Var8.r(z11);
                            qncVar4 = qncVar3;
                            fj3Var4 = fj3Var5;
                            z12 = z11;
                        } else {
                            uu5Var8.i0(-1600219251);
                            objT3 = uu5Var8.T();
                            if (objT3 == jy1Var5) {
                                objT3 = new wnc(e4aVar4, (byte) 27);
                                uu5Var8.t0(objT3);
                            }
                            qncVar4 = qncVar3;
                            fj3Var4 = fj3Var5;
                            roc.b(l1iVar, qncVar4, (et5) objT3, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 6) & 57344), 72);
                            z12 = false;
                            uu5Var8.r(false);
                        }
                        haiVar = (hai) e4aVar5.getValue();
                        if (haiVar == null) {
                            uu5Var8.i0(-1599930704);
                            uu5Var8.r(z12);
                            r15 = z12;
                        } else {
                            uu5Var8.i0(-1599930703);
                            objT4 = uu5Var8.T();
                            if (objT4 == jy1Var5) {
                                objT4 = new wnc(e4aVar5, (byte) 28);
                                uu5Var8.t0(objT4);
                            }
                            roc.c(haiVar, qncVar4, (et5) objT4, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 3) & 458752));
                            r15 = 0;
                            uu5Var8.r(false);
                        }
                        tl8.b(fj3Var4, uu5Var8, r15);
                        qncVar2 = qncVar4;
                        fj3Var2 = fj3Var4;
                        uu5Var2 = uu5Var8;
                    }
                }
                z7 = z6;
                uu5Var5 = uu5Var4;
                jy1Var3 = jy1Var4;
            }
            e4aVar2 = e4aVar9;
            e4aVar3 = e4aVar10;
            ea6Var = ea6VarQ;
            ml7Var = ml7VarA;
            uu5Var6 = uu5Var5;
            sr9 sr9VarJ3 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
            wa9 wa9VarC9 = tn1.c(rg1Var, z7);
            int iHashCode10 = Long.hashCode(uu5Var6.U);
            scb scbVarM10 = uu5Var6.m();
            sr9 sr9VarF9 = v7h.f0(uu5Var6, sr9VarJ3);
            uu5Var6.m0();
            if (uu5Var6.T) {
                uu5Var6.l(za7Var2);
            } else {
                uu5Var6.w0();
            }
            tl8.P(e00Var3, uu5Var6, wa9VarC9);
            tl8.P(e00Var2, uu5Var6, scbVarM10);
            tb2.x(iHashCode10, uu5Var6, e00Var4, uu5Var6);
            tl8.P(e00Var5, uu5Var6, sr9VarF9);
            ml7Var2 = ml7Var;
            z9 = z5;
            e4aVar4 = e4aVar2;
            e4aVar5 = e4aVar3;
            ea6Var2 = ea6Var;
            jy1Var5 = jy1Var3;
            mhc.a.a(whcVarO0, ((ald) e4aVarB.getValue()).i, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
            lra.x(uu5Var, z9, z9, z9);
            if (zBooleanValue) {
                uu5Var.i0(-477934493);
                m26.e(ea6Var2, ml7Var2, cz2Var, uu5Var, 384);
                z10 = false;
            } else {
                z10 = false;
                uu5Var.i0(-1931015499);
            }
            uu5Var.r(z10);
            uu5Var.r(z9);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var.i0(-1600839530);
                String str4 = ((ald) e4aVarB.getValue()).b;
                objT8 = uu5Var.T();
                if (objT8 == jy1Var5) {
                    e4aVar6 = e4aVar;
                    objT8 = new wnc(e4aVar6, (byte) 23);
                    uu5Var.t0(objT8);
                } else {
                    e4aVar6 = e4aVar;
                }
                et5 et5Var8 = (et5) objT8;
                obj = jldVar;
                boolean zI9 = uu5Var.i(obj);
                if ((i5 & 112) == 32) {
                    z13 = z9;
                } else {
                    z13 = false;
                }
                z14 = zI9 | z13;
                objT9 = uu5Var.T();
                if (z14) {
                    objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                    uu5Var.t0(objT9);
                } else {
                    objT9 = new zi9(obj, e4aVar6, et5Var, (byte) 29);
                    uu5Var.t0(objT9);
                }
                jz1.j(str4, false, et5Var8, (et5) objT9, null, uu5Var, 432);
                uu5Var7 = uu5Var;
                uu5Var7.r(false);
            } else {
                obj = jldVar;
                uu5Var7 = uu5Var;
                uu5Var7.i0(-1600527205);
                uu5Var7.r(false);
            }
            if (((Boolean) r20.getValue()).booleanValue()) {
                uu5Var7.i0(-1600492578);
                deb debVar5 = ((ald) e4aVarB.getValue()).o;
                zI2 = uu5Var7.i(obj);
                objT5 = uu5Var7.T();
                if (zI2) {
                    obj2 = obj;
                    wfb wfbVar6 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                    uu5Var7.t0(wfbVar6);
                    objT5 = wfbVar6;
                } else {
                    obj2 = obj;
                    wfb wfbVar7 = new wfb(1, obj2, jld.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                    uu5Var7.t0(wfbVar7);
                    objT5 = wfbVar7;
                }
                gt5 gt5Var8 = (gt5) ((fu5) objT5);
                zI3 = uu5Var7.i(obj2);
                objT6 = uu5Var7.T();
                if (zI3) {
                    ogb ogbVar11 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                    uu5Var7.t0(ogbVar11);
                    objT6 = ogbVar11;
                } else {
                    ogb ogbVar12 = new ogb(0, obj2, jld.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 17);
                    uu5Var7.t0(ogbVar12);
                    objT6 = ogbVar12;
                }
                et5 et5Var9 = (et5) ((fu5) objT6);
                objT7 = uu5Var7.T();
                if (objT7 == jy1Var5) {
                    objT7 = new wnc(e4aVar8, (byte) 26);
                    uu5Var7.t0(objT7);
                }
                uu5 uu5Var114 = uu5Var7;
                s6e.m(debVar5, gt5Var8, et5Var9, (et5) objT7, uu5Var114, 3072);
                uu5 uu5Var115 = uu5Var114;
                z11 = false;
                uu5Var115.r(false);
                uu5Var8 = uu5Var115;
            } else {
                uu5 uu5Var116 = uu5Var7;
                z11 = false;
                uu5Var116.i0(-1600249445);
                uu5Var116.r(false);
                uu5Var8 = uu5Var116;
            }
            l1iVar = (l1i) e4aVar4.getValue();
            if (l1iVar == null) {
                uu5Var8.i0(-1600219252);
                uu5Var8.r(z11);
                qncVar4 = qncVar3;
                fj3Var4 = fj3Var5;
                z12 = z11;
            } else {
                uu5Var8.i0(-1600219251);
                objT3 = uu5Var8.T();
                if (objT3 == jy1Var5) {
                    objT3 = new wnc(e4aVar4, (byte) 27);
                    uu5Var8.t0(objT3);
                }
                qncVar4 = qncVar3;
                fj3Var4 = fj3Var5;
                roc.b(l1iVar, qncVar4, (et5) objT3, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 6) & 57344), 72);
                z12 = false;
                uu5Var8.r(false);
            }
            haiVar = (hai) e4aVar5.getValue();
            if (haiVar == null) {
                uu5Var8.i0(-1599930704);
                uu5Var8.r(z12);
                r15 = z12;
            } else {
                uu5Var8.i0(-1599930703);
                objT4 = uu5Var8.T();
                if (objT4 == jy1Var5) {
                    objT4 = new wnc(e4aVar5, (byte) 28);
                    uu5Var8.t0(objT4);
                }
                roc.c(haiVar, qncVar4, (et5) objT4, gt5Var4, fj3Var4, uu5Var8, 384 | ((i5 >> 3) & 458752));
                r15 = 0;
                uu5Var8.r(false);
            }
            tl8.b(fj3Var4, uu5Var8, r15);
            qncVar2 = qncVar4;
            fj3Var2 = fj3Var4;
            uu5Var2 = uu5Var8;
        } else {
            uu5Var9.b0();
            qncVar2 = qncVar;
            fj3Var2 = fj3Var;
            uu5Var2 = uu5Var9;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gd0(jldVar, et5Var, gt5Var, gt5Var2, vt5Var, gt5Var3, gt5Var4, qncVar2, fj3Var2, i, (byte) 4);
        }
    }

    public static final void s(String str, String str2, boolean z, boolean z2, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(-1302920480);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288) | 100663296;
        if (uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.h(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), 56.0f), 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            m26.g((i2 >> 15) & 14, 2, et5Var2, uu5Var, null, ual.d0(R.string.cd_back, uu5Var));
            h6e.J(str, str2, leg.H0(new xj7(1.0f, true), 8.0f, 0.0f, 2), uu5Var, i2 & 126);
            m26.f(null, ul8.N(1042465738, new j24(et5Var, z2, e4aVar, z, et5Var3, et5Var4), uu5Var), uu5Var, 48, 1);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lwb(str, str2, z, z2, et5Var, et5Var2, et5Var3, et5Var4, sr9Var2, i);
        }
    }

    public static final void t(final List list, final boolean z, final ml7 ml7Var, final ea6 ea6Var, final float f2, final cz2 cz2Var, uu5 uu5Var, final int i) {
        uu5Var.k0(-1244533142);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | (uu5Var.g(ea6Var) ? 2048 : 1024) | (uu5Var.d(f2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            int iE = v8k.e(uu5Var);
            v56 v56Var = new v56(iE);
            sr9 sr9VarL = n86.l(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, uu5Var);
            s1b s1bVar = new s1b(12.0f, 12.0f + f2 + 0.0f, 12.0f, 12.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zE = ((i2 & 14) == 4) | ((i2 & 112) == 32) | uu5Var.e(iE);
            Object objT = uu5Var.T();
            if (zE || objT == a13.a) {
                objT = new uw6(list, z, cz2Var, iE);
                uu5Var.t0(objT);
            }
            jn4.n(v56Var, sr9VarL, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, (i2 & 896) | 1769472, 1936);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, z, ml7Var, ea6Var, f2, cz2Var, i) { // from class: xkd
                public final /* synthetic */ List q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ ml7 u;
                public final /* synthetic */ ea6 v;
                public final /* synthetic */ float w;
                public final /* synthetic */ cz2 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(196609);
                    q7b.t(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(final cmd cmdVar, final gt5 gt5Var, final gt5 gt5Var2, vt5 vt5Var, final gt5 gt5Var3, final gt5 gt5Var4, uu5 uu5Var, int i) {
        int i2;
        String strB;
        final byte b2;
        uu5Var.k0(-502910294);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(cmdVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(vt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(gt5Var4) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            boolean z = cmdVar instanceof amd;
            Object obj = a13.a;
            if (z) {
                uu5Var.i0(2034524800);
                l1i l1iVar = ((amd) cmdVar).a;
                int i3 = i2;
                String str = l1iVar.a;
                bzh bzhVar = l1iVar.u;
                String strB2 = bzhVar != null ? bzhVar.b() : null;
                Integer num = l1iVar.b;
                strB = num != null ? String.valueOf(num.intValue()) : null;
                String strValueOf = String.valueOf(l1iVar.c.a);
                boolean zI = uu5Var.i(cmdVar) | uu5Var.i(a6aVar) | ((i3 & 112) == 32);
                Object objT = uu5Var.T();
                if (zI || objT == obj) {
                    final byte b3 = 0;
                    objT = new et5() { // from class: ykd
                        @Override // defpackage.et5
                        public final Object b() {
                            String strB3;
                            String strA;
                            String strB4;
                            String strA2;
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            mp4 mp4Var = mp4.q;
                            gt5 gt5Var5 = gt5Var;
                            cmd cmdVar2 = cmdVar;
                            switch (b4) {
                                case 0:
                                    l1i l1iVar2 = ((amd) cmdVar2).a;
                                    yyh yyhVar = l1iVar2.c;
                                    String strValueOf2 = String.valueOf(yyhVar.a);
                                    wh9 wh9Var = wh9.t;
                                    String str2 = l1iVar2.a;
                                    Integer num2 = l1iVar2.b;
                                    bzh bzhVar2 = l1iVar2.u;
                                    if (bzhVar2 != null) {
                                        strB3 = bzhVar2.b();
                                        strA = bzhVar2.a();
                                    } else {
                                        strB3 = null;
                                        strA = null;
                                    }
                                    String str3 = l1iVar2.e;
                                    Double d2 = l1iVar2.k;
                                    Integer num3 = l1iVar2.f;
                                    String str4 = l1iVar2.z;
                                    String str5 = l1iVar2.w;
                                    List list = l1iVar2.r;
                                    rh9.a(a6aVar, strValueOf2, wh9Var, str2, false, num2, strB3, strA, str3, d2, num3, str4, str5, list == null ? mp4Var : list, null, null, yyhVar.d, yyhVar.c, yyhVar.e, false, 286728);
                                    gt5Var5.j(String.valueOf(yyhVar.a));
                                    break;
                                default:
                                    hai haiVar = ((bmd) cmdVar2).a;
                                    yyh yyhVar2 = haiVar.c;
                                    String strValueOf3 = String.valueOf(yyhVar2.a);
                                    wh9 wh9Var2 = wh9.u;
                                    String str6 = haiVar.a;
                                    Integer num4 = haiVar.b;
                                    bzh bzhVar3 = haiVar.u;
                                    if (bzhVar3 != null) {
                                        strB4 = bzhVar3.b();
                                        strA2 = bzhVar3.a();
                                    } else {
                                        strB4 = null;
                                        strA2 = null;
                                    }
                                    String str7 = haiVar.e;
                                    Double d3 = haiVar.k;
                                    Integer num5 = haiVar.f;
                                    String str8 = haiVar.y;
                                    List list2 = haiVar.r;
                                    rh9.a(a6aVar, strValueOf3, wh9Var2, str6, false, num4, strB4, strA2, str7, d3, num5, str8, null, list2 == null ? mp4Var : list2, haiVar.A, haiVar.x, yyhVar2.d, yyhVar2.c, yyhVar2.e, false, 264200);
                                    gt5Var5.j(String.valueOf(yyhVar2.a));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean zI2 = ((57344 & i3) == 16384) | uu5Var.i(cmdVar);
                Object objT2 = uu5Var.T();
                if (zI2 || objT2 == obj) {
                    b2 = 0;
                    objT2 = new et5() { // from class: zkd
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b2;
                            woi woiVar = woi.a;
                            cmd cmdVar2 = cmdVar;
                            gt5 gt5Var5 = gt5Var3;
                            switch (b4) {
                                case 0:
                                    gt5Var5.j(((amd) cmdVar2).a);
                                    break;
                                case 1:
                                    gt5Var5.j(((bmd) cmdVar2).a);
                                    break;
                                default:
                                    gt5Var5.j(((zld) cmdVar2).a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(objT2);
                } else {
                    b2 = 0;
                }
                h6e.K(str, strB2, strB, strValueOf, true, et5Var, (et5) objT2, null, uu5Var, 24576, 128);
                uu5Var.r(b2);
            } else {
                int i4 = i2;
                if (cmdVar instanceof bmd) {
                    uu5Var.i0(2034563595);
                    hai haiVar = ((bmd) cmdVar).a;
                    String str2 = haiVar.a;
                    bzh bzhVar2 = haiVar.u;
                    String strB3 = bzhVar2 != null ? bzhVar2.b() : null;
                    Integer num2 = haiVar.b;
                    strB = num2 != null ? String.valueOf(num2.intValue()) : null;
                    String strValueOf2 = String.valueOf(haiVar.c.a);
                    boolean zI3 = uu5Var.i(cmdVar) | uu5Var.i(a6aVar) | ((i4 & 896) == 256);
                    Object objT3 = uu5Var.T();
                    if (zI3 || objT3 == obj) {
                        final byte b4 = 1;
                        objT3 = new et5() { // from class: ykd
                            @Override // defpackage.et5
                            public final Object b() {
                                String strB4;
                                String strA;
                                String strB5;
                                String strA2;
                                byte b5 = b4;
                                woi woiVar = woi.a;
                                mp4 mp4Var = mp4.q;
                                gt5 gt5Var5 = gt5Var2;
                                cmd cmdVar2 = cmdVar;
                                switch (b5) {
                                    case 0:
                                        l1i l1iVar2 = ((amd) cmdVar2).a;
                                        yyh yyhVar = l1iVar2.c;
                                        String strValueOf3 = String.valueOf(yyhVar.a);
                                        wh9 wh9Var = wh9.t;
                                        String str3 = l1iVar2.a;
                                        Integer num3 = l1iVar2.b;
                                        bzh bzhVar3 = l1iVar2.u;
                                        if (bzhVar3 != null) {
                                            strB4 = bzhVar3.b();
                                            strA = bzhVar3.a();
                                        } else {
                                            strB4 = null;
                                            strA = null;
                                        }
                                        String str4 = l1iVar2.e;
                                        Double d2 = l1iVar2.k;
                                        Integer num4 = l1iVar2.f;
                                        String str5 = l1iVar2.z;
                                        String str6 = l1iVar2.w;
                                        List list = l1iVar2.r;
                                        rh9.a(a6aVar, strValueOf3, wh9Var, str3, false, num3, strB4, strA, str4, d2, num4, str5, str6, list == null ? mp4Var : list, null, null, yyhVar.d, yyhVar.c, yyhVar.e, false, 286728);
                                        gt5Var5.j(String.valueOf(yyhVar.a));
                                        break;
                                    default:
                                        hai haiVar2 = ((bmd) cmdVar2).a;
                                        yyh yyhVar2 = haiVar2.c;
                                        String strValueOf4 = String.valueOf(yyhVar2.a);
                                        wh9 wh9Var2 = wh9.u;
                                        String str7 = haiVar2.a;
                                        Integer num5 = haiVar2.b;
                                        bzh bzhVar4 = haiVar2.u;
                                        if (bzhVar4 != null) {
                                            strB5 = bzhVar4.b();
                                            strA2 = bzhVar4.a();
                                        } else {
                                            strB5 = null;
                                            strA2 = null;
                                        }
                                        String str8 = haiVar2.e;
                                        Double d3 = haiVar2.k;
                                        Integer num6 = haiVar2.f;
                                        String str9 = haiVar2.y;
                                        List list2 = haiVar2.r;
                                        rh9.a(a6aVar, strValueOf4, wh9Var2, str7, false, num5, strB5, strA2, str8, d3, num6, str9, null, list2 == null ? mp4Var : list2, haiVar2.A, haiVar2.x, yyhVar2.d, yyhVar2.c, yyhVar2.e, false, 264200);
                                        gt5Var5.j(String.valueOf(yyhVar2.a));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    boolean zI4 = ((i4 & 458752) == 131072) | uu5Var.i(cmdVar);
                    Object objT4 = uu5Var.T();
                    if (zI4 || objT4 == obj) {
                        final byte b5 = 1;
                        objT4 = new et5() { // from class: zkd
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b6 = b5;
                                woi woiVar = woi.a;
                                cmd cmdVar2 = cmdVar;
                                gt5 gt5Var5 = gt5Var4;
                                switch (b6) {
                                    case 0:
                                        gt5Var5.j(((amd) cmdVar2).a);
                                        break;
                                    case 1:
                                        gt5Var5.j(((bmd) cmdVar2).a);
                                        break;
                                    default:
                                        gt5Var5.j(((zld) cmdVar2).a);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var.t0(objT4);
                    }
                    h6e.K(str2, strB3, strB, strValueOf2, false, et5Var2, (et5) objT4, null, uu5Var, 24576, 128);
                    uu5Var.r(false);
                } else {
                    if (!(cmdVar instanceof zld)) {
                        throw q8k.g(2034525246, uu5Var, false);
                    }
                    uu5Var.i0(2034603546);
                    zld zldVar = (zld) cmdVar;
                    hai haiVar2 = zldVar.a;
                    String str3 = haiVar2.a;
                    bzh bzhVar3 = haiVar2.u;
                    strB = bzhVar3 != null ? bzhVar3.b() : null;
                    ixh ixhVar = zldVar.b;
                    String strX = lt4.x(ixhVar.a, ixhVar.b);
                    String str4 = zldVar.c;
                    String strConcat = "";
                    if (str4 != null) {
                        gu3 gu3Var = gu3.a;
                        String strN = gu3.n(str4);
                        strConcat = " · ".concat(strN != null ? strN : "");
                    }
                    String strConcat2 = strX.concat(strConcat);
                    String strValueOf3 = String.valueOf(haiVar2.c.a);
                    boolean zI5 = ((i4 & 7168) == 2048) | uu5Var.i(cmdVar);
                    Object objT5 = uu5Var.T();
                    if (zI5 || objT5 == obj) {
                        objT5 = new d8c(vt5Var, cmdVar, (byte) 19);
                        uu5Var.t0(objT5);
                    }
                    et5 et5Var3 = (et5) objT5;
                    boolean zI6 = ((i4 & 458752) == 131072) | uu5Var.i(cmdVar);
                    Object objT6 = uu5Var.T();
                    if (zI6 || objT6 == obj) {
                        final byte b6 = 2;
                        objT6 = new et5() { // from class: zkd
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b7 = b6;
                                woi woiVar = woi.a;
                                cmd cmdVar2 = cmdVar;
                                gt5 gt5Var5 = gt5Var4;
                                switch (b7) {
                                    case 0:
                                        gt5Var5.j(((amd) cmdVar2).a);
                                        break;
                                    case 1:
                                        gt5Var5.j(((bmd) cmdVar2).a);
                                        break;
                                    default:
                                        gt5Var5.j(((zld) cmdVar2).a);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var.t0(objT6);
                    }
                    h6e.K(str3, strB, strConcat2, strValueOf3, false, et5Var3, (et5) objT6, null, uu5Var, 24576, 128);
                    uu5Var.r(false);
                }
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new az2((Object) cmdVar, (Object) gt5Var, (Object) gt5Var2, (Object) vt5Var, (Object) gt5Var3, (Object) gt5Var4, i, (byte) 1);
        }
    }

    public static final void v(jpd jpdVar, et5 et5Var, uu5 uu5Var, int i) {
        jpdVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-373950267);
        int i2 = (uu5Var.g(jpdVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1391014750, new old(jpdVar, b2), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(jpdVar, et5Var, i, (byte) 26);
        }
    }

    public static final void w(int i, long j, long j2, sr9 sr9Var, uu5 uu5Var, int i2) {
        String strL;
        long j3;
        long j4;
        uu5Var.k0(-273609283);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            z3g z3gVar = ipd.a;
            String strB = nxb.b((int) j, true);
            String strD0 = ual.d0(i, uu5Var);
            if (j2 > 0) {
                uu5Var.i0(-945507678);
                uu5Var.r(false);
                strL = "+".concat(nxb.b((int) j2, true));
            } else if (j2 < 0) {
                uu5Var.i0(-945505636);
                uu5Var.r(false);
                strL = nxb.b((int) j2, true);
            } else {
                strL = cg5.l(uu5Var, -945503956, R.string.screen_time_delta_same, uu5Var, false);
            }
            if (j2 > 0) {
                uu5Var.i0(-945500280);
                uu5Var.r(false);
                j4 = -71905839958458368L;
            } else {
                if (j2 < 0) {
                    uu5Var.i0(-945499066);
                    uu5Var.r(false);
                    j4 = -10914851928932352L;
                } else {
                    uu5Var.i0(-945497267);
                    j3 = ((pl8) uu5Var.k(sl8.a)).a.s;
                    uu5Var.r(false);
                }
                ipd.c(strB, strD0, strL, j3, ttf.h(sr9Var, 96.0f), uu5Var, 0);
            }
            j3 = j4;
            ipd.c(strB, strD0, strL, j3, ttf.h(sr9Var, 96.0f), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gi9(i, j, j2, sr9Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:248:0x0549  */
    /* JADX WARN: Code duplicated, block: B:249:0x054b  */
    /* JADX WARN: Code duplicated, block: B:291:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:297:0x05e4 A[PHI: r3
      0x05e4: PHI (r3v25 int) = (r3v24 int), (r3v48 int) binds: [B:296:0x05e2, B:282:0x05b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:334:0x066f  */
    /* JADX WARN: Code duplicated, block: B:338:0x0676  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(final i1f i1fVar, final th9 th9Var, final s4c s4cVar, final lcc lccVar, final do7 do7Var, final ml7 ml7Var, final float f2, final et5 et5Var, final ut5 ut5Var, final ut5 ut5Var2, final vt5 vt5Var, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final ut5 ut5Var3, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final gt5 gt5Var8, final et5 et5Var2, final gt5 gt5Var9, uu5 uu5Var, final int i) {
        lcc lccVar2;
        boolean z;
        boolean z2;
        int i2;
        final boolean z3;
        String str;
        final t3c t3cVar;
        final boolean z4;
        boolean zIsEmpty;
        uu5 uu5Var2 = uu5Var;
        s4cVar.getClass();
        lccVar.getClass();
        ik4 ik4Var = lccVar.M;
        t3c t3cVar2 = lccVar.N0;
        t3c t3cVar3 = lccVar.M0;
        Collection collection = lccVar.e;
        Object obj = lccVar.G;
        Object obj2 = lccVar.F;
        Object obj3 = lccVar.i;
        Object obj4 = lccVar.f;
        deb debVar = lccVar.t1;
        t3c t3cVar4 = lccVar.L0;
        Object obj5 = lccVar.d;
        v2 v2Var = lccVar.s;
        boolean z5 = lccVar.y0;
        boolean z6 = lccVar.a;
        do7Var.getClass();
        ml7Var.getClass();
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        vt5Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        gt5Var4.getClass();
        ut5Var3.getClass();
        gt5Var5.getClass();
        gt5Var6.getClass();
        gt5Var7.getClass();
        gt5Var8.getClass();
        et5Var2.getClass();
        gt5Var9.getClass();
        uu5Var2.k0(535949971);
        int i3 = i | (uu5Var2.e(i1fVar.ordinal()) ? 4 : 2) | (uu5Var2.e(s4cVar.ordinal()) ? 256 : 128) | (uu5Var2.g(lccVar) ? 2048 : 1024) | (uu5Var2.g(do7Var) ? 16384 : 8192) | (uu5Var2.g(ml7Var) ? 131072 : 65536) | (uu5Var2.d(f2) ? 1048576 : 524288) | (uu5Var2.i(et5Var) ? 8388608 : 4194304) | (uu5Var2.i(ut5Var) ? 67108864 : 33554432) | (uu5Var2.i(ut5Var2) ? 536870912 : 268435456);
        int i4 = (uu5Var2.i(vt5Var) ? (char) 4 : (char) 2) | (uu5Var2.i(gt5Var) ? ' ' : (char) 16) | (uu5Var2.i(gt5Var2) ? (char) 256 : (char) 128) | (uu5Var2.i(gt5Var3) ? (char) 2048 : (char) 1024) | (uu5Var2.i(gt5Var4) ? (char) 16384 : (char) 8192) | (uu5Var2.i(ut5Var3) ? (char) 0 : (char) 0) | (uu5Var2.i(gt5Var5) ? (char) 0 : (char) 0) | (uu5Var2.i(gt5Var6) ? (char) 0 : (char) 0) | (uu5Var2.i(gt5Var7) ? (char) 0 : (char) 0) | (uu5Var2.i(gt5Var8) ? (char) 0 : (char) 0);
        int i5 = (uu5Var2.i(et5Var2) ? (char) 4 : (char) 2) | (uu5Var2.i(gt5Var9) ? ' ' : (char) 16);
        if (uu5Var2.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            final boolean z7 = ((a3g) uu5Var2.k(zc8.a)).d;
            whc whcVarO0 = leg.O0(uu5Var2);
            if (lccVar.m0 != th9Var) {
                z = false;
            } else {
                if ((th9Var == th9.u ? lccVar.q0 : lccVar.p0) == i1fVar) {
                    z = true;
                } else {
                    z = false;
                }
            }
            final wch wchVarA0 = h6e.A0(ech.q, (do7Var.i.a() || ml7Var.g.a()) ? false : true, z, null, uu5Var2, 6, 8);
            final kpi kpiVarE = jpi.e(0, 2, uu5Var2, z && i1fVar != i1f.v);
            m9 m9VarA = kpiVarE.a();
            boolean zG = uu5Var2.g(kpiVarE) | ((i3 & 29360128) == 8388608);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            ja3 ja3Var = null;
            if (zG || objT == jy1Var) {
                objT = new lac(kpiVarE, et5Var, ja3Var, (byte) 1);
                uu5Var2.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var2, m9VarA);
            if (s4cVar == s4c.q) {
                uu5Var2.i0(2094257559);
                h6e.x(wchVarA0.a(), do7Var, uu5Var2, (i3 >> 9) & 112);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2094319063);
                h6e.w(wchVarA0.a(), ml7Var, uu5Var2, (i3 >> 12) & 112);
                uu5Var2.r(false);
            }
            final a6a a6aVar = (a6a) uu5Var2.k(rh9.a);
            boolean z8 = (i5 & 112) == 32;
            Object objT2 = uu5Var2.T();
            if (z8 || objT2 == jy1Var) {
                objT2 = new n9c(gt5Var9, (byte) 1);
                uu5Var2.t0(objT2);
            }
            final gt5 gt5Var10 = (gt5) objT2;
            int i6 = i3 & 1879048192;
            int i7 = i3 & 234881024;
            boolean zI = uu5Var2.i(a6aVar) | (i6 == 536870912) | (i7 == 67108864);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var) {
                final byte b2 = 1;
                objT3 = new gt5() { // from class: r9c
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        ut5 ut5Var4 = ut5Var;
                        ut5 ut5Var5 = ut5Var2;
                        switch (b3) {
                            case 0:
                                l1f l1fVar = (l1f) obj6;
                                l1fVar.getClass();
                                boolean z9 = l1fVar.y;
                                String str2 = l1fVar.a;
                                boolean z10 = l1fVar.z;
                                rh9.a(a6aVar, str2, z10 ? wh9.t : wh9.u, l1fVar.c, z9, l1fVar.d, l1fVar.f, l1fVar.g, l1fVar.h, l1fVar.l, l1fVar.n, l1fVar.p, l1fVar.t, l1fVar.q, l1fVar.r, Integer.valueOf(l1fVar.k), l1fVar.b, l1fVar.e, null, true, 131072);
                                String str3 = l1fVar.a;
                                if (!z10) {
                                    ut5Var4.p(str3, Boolean.valueOf(z9));
                                } else {
                                    ut5Var5.p(str3, Boolean.valueOf(z9));
                                }
                                break;
                            default:
                                m0f m0fVar = (m0f) obj6;
                                m0fVar.getClass();
                                boolean z11 = m0fVar.x;
                                String str4 = m0fVar.a;
                                boolean z12 = m0fVar.y;
                                rh9.a(a6aVar, str4, z12 ? wh9.t : wh9.u, m0fVar.c, z11, m0fVar.d, m0fVar.f, m0fVar.g, m0fVar.h, m0fVar.n, m0fVar.p, m0fVar.r, m0fVar.j, m0fVar.s, m0fVar.i, m0fVar.t, m0fVar.b, m0fVar.e, null, true, 131072);
                                String str5 = m0fVar.a;
                                if (!z12) {
                                    ut5Var4.p(str5, Boolean.valueOf(z11));
                                } else {
                                    ut5Var5.p(str5, Boolean.valueOf(z11));
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var2.t0(objT3);
            }
            final gt5 gt5Var11 = (gt5) objT3;
            boolean zI2 = uu5Var2.i(a6aVar) | (i6 == 536870912) | (i7 == 67108864);
            Object objT4 = uu5Var2.T();
            if (zI2 || objT4 == jy1Var) {
                final byte b3 = 0;
                objT4 = new gt5() { // from class: r9c
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        ut5 ut5Var4 = ut5Var;
                        ut5 ut5Var5 = ut5Var2;
                        switch (b4) {
                            case 0:
                                l1f l1fVar = (l1f) obj6;
                                l1fVar.getClass();
                                boolean z9 = l1fVar.y;
                                String str2 = l1fVar.a;
                                boolean z10 = l1fVar.z;
                                rh9.a(a6aVar, str2, z10 ? wh9.t : wh9.u, l1fVar.c, z9, l1fVar.d, l1fVar.f, l1fVar.g, l1fVar.h, l1fVar.l, l1fVar.n, l1fVar.p, l1fVar.t, l1fVar.q, l1fVar.r, Integer.valueOf(l1fVar.k), l1fVar.b, l1fVar.e, null, true, 131072);
                                String str3 = l1fVar.a;
                                if (!z10) {
                                    ut5Var4.p(str3, Boolean.valueOf(z9));
                                } else {
                                    ut5Var5.p(str3, Boolean.valueOf(z9));
                                }
                                break;
                            default:
                                m0f m0fVar = (m0f) obj6;
                                m0fVar.getClass();
                                boolean z11 = m0fVar.x;
                                String str4 = m0fVar.a;
                                boolean z12 = m0fVar.y;
                                rh9.a(a6aVar, str4, z12 ? wh9.t : wh9.u, m0fVar.c, z11, m0fVar.d, m0fVar.f, m0fVar.g, m0fVar.h, m0fVar.n, m0fVar.p, m0fVar.r, m0fVar.j, m0fVar.s, m0fVar.i, m0fVar.t, m0fVar.b, m0fVar.e, null, true, 131072);
                                String str5 = m0fVar.a;
                                if (!z12) {
                                    ut5Var4.p(str5, Boolean.valueOf(z11));
                                } else {
                                    ut5Var5.p(str5, Boolean.valueOf(z11));
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var2.t0(objT4);
            }
            final gt5 gt5Var12 = (gt5) objT4;
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                objT5 = new mzf();
                uu5Var2.t0(objT5);
            }
            final mzf mzfVar = (mzf) objT5;
            boolean zG2 = uu5Var2.g(obj5) | uu5Var2.g(t3cVar4) | uu5Var2.g(lccVar.V0) | uu5Var2.g(lccVar.b1) | uu5Var2.g(debVar) | uu5Var2.h(z6);
            Object objT6 = uu5Var2.T();
            if (zG2 || objT6 == jy1Var) {
                objT6 = gzf.a(new u9c(lccVar, (byte) 0));
                uu5Var2.t0(objT6);
            }
            d5g d5gVar = (d5g) objT6;
            h7j h7jVar = (h7j) d5gVar.getValue();
            List list = h7jVar != null ? h7jVar.b : null;
            List list2 = mp4.q;
            if (list == null) {
                list = list2;
            }
            h7j h7jVar2 = (h7j) d5gVar.getValue();
            List list3 = h7jVar2 != null ? h7jVar2.a : null;
            if (list3 != null) {
                list2 = list3;
            }
            final List list4 = list;
            boolean zG3 = uu5Var2.g(obj4) | uu5Var2.g(t3cVar3) | uu5Var2.g(lccVar.W0) | uu5Var2.g(debVar) | uu5Var2.h(z6);
            Object objT7 = uu5Var2.T();
            if (zG3 || objT7 == jy1Var) {
                objT7 = gzf.a(new u9c(lccVar, (byte) 1));
                uu5Var2.t0(objT7);
            }
            final d5g d5gVar2 = (d5g) objT7;
            boolean zG4 = uu5Var2.g(obj3) | uu5Var2.g(t3cVar2) | uu5Var2.g(lccVar.X0) | uu5Var2.g(debVar) | uu5Var2.h(z6);
            Object objT8 = uu5Var2.T();
            if (zG4 || objT8 == jy1Var) {
                objT8 = gzf.a(new u9c(lccVar, (byte) 2));
                uu5Var2.t0(objT8);
            }
            final d5g d5gVar3 = (d5g) objT8;
            boolean zG5 = uu5Var2.g(v2Var) | uu5Var2.g(lccVar.w);
            Object objT9 = uu5Var2.T();
            byte b4 = 3;
            if (zG5 || objT9 == jy1Var) {
                objT9 = gzf.a(new u9c(lccVar, b4));
                uu5Var2.t0(objT9);
            }
            final d5g d5gVar4 = (d5g) objT9;
            boolean zG6 = uu5Var2.g(obj2) | uu5Var2.g(ik4Var) | uu5Var2.h(z6);
            Object objT10 = uu5Var2.T();
            if (zG6 || objT10 == jy1Var) {
                objT10 = gzf.a(new u9c(lccVar, (byte) 4));
                uu5Var2.t0(objT10);
            }
            final d5g d5gVar5 = (d5g) objT10;
            boolean zG7 = uu5Var2.g(obj) | uu5Var2.g(ik4Var) | uu5Var2.h(z6);
            Object objT11 = uu5Var2.T();
            if (zG7 || objT11 == jy1Var) {
                objT11 = gzf.a(new u9c(lccVar, (byte) 5));
                uu5Var2.t0(objT11);
            }
            final d5g d5gVar6 = (d5g) objT11;
            String strD0 = ual.d0(R.string.section_dropped_shows, uu5Var2);
            int iOrdinal = i1fVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            if (v2Var != null && !lccVar.v.f()) {
                                if (!v2Var.isEmpty() && !v2Var.isEmpty()) {
                                    Iterator<E> it = v2Var.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (!((k0) ((xw1) it.next()).b).isEmpty()) {
                                            }
                                        } else if (z5) {
                                        }
                                    }
                                } else if (z5) {
                                }
                                z2 = false;
                            }
                            z2 = true;
                        } else if (iOrdinal != 4) {
                            qp3.c();
                            return;
                        } else if (obj2 == null || obj == null || (((k0) obj2).isEmpty() && ((k0) obj).isEmpty() && z5)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if (obj3 == null || (((k0) obj3).isEmpty() && z5)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (obj4 == null || (((k0) obj4).isEmpty() && ((collection == null || ((k0) collection).isEmpty()) && z5))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (obj5 == null || (((k0) obj5).isEmpty() && z5)) {
                z2 = true;
            } else {
                z2 = false;
            }
            int iOrdinal2 = i1fVar.ordinal();
            boolean z9 = z2;
            if (iOrdinal2 == 0) {
                if (obj5 != null) {
                    i2 = 1;
                    if (((k0) obj5).isEmpty()) {
                        t3cVar2 = t3cVar2;
                        z3 = i2;
                    }
                } else {
                    i2 = 1;
                }
                z3 = 0;
            } else if (iOrdinal2 != 1) {
                if (iOrdinal2 == 2) {
                    if (obj3 != null) {
                        i2 = 1;
                        if (((k0) obj3).isEmpty()) {
                            t3cVar2 = t3cVar2;
                            z3 = i2;
                        }
                    }
                    z3 = 0;
                } else if (iOrdinal2 != 3) {
                    if (iOrdinal2 != 4) {
                        qp3.c();
                        return;
                    } else if (obj2 != null && ((k0) obj2).isEmpty() && obj != null && ((k0) obj).isEmpty()) {
                        t3cVar2 = t3cVar2;
                        i2 = 1;
                        z3 = 1;
                    }
                } else if (v2Var != null) {
                    if (!v2Var.isEmpty() && !v2Var.isEmpty()) {
                        Iterator<E> it2 = v2Var.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!((k0) ((xw1) it2.next()).b).isEmpty()) {
                                }
                            }
                        }
                    }
                    t3cVar2 = t3cVar2;
                    i2 = 1;
                    z3 = 1;
                }
                i2 = 1;
                z3 = 0;
            } else if (obj4 != null && ((k0) obj4).isEmpty() && (collection == null || ((k0) collection).isEmpty())) {
                t3cVar2 = t3cVar2;
                i2 = 1;
                z3 = 1;
            } else {
                i2 = 1;
                z3 = 0;
            }
            int iOrdinal3 = i1fVar.ordinal();
            if (iOrdinal3 == 0) {
                str = strD0;
                t3cVar = t3cVar4;
            } else if (iOrdinal3 == i2) {
                str = strD0;
                t3cVar = t3cVar3;
            } else if (iOrdinal3 != 2) {
                str = strD0;
                t3cVar = new t3c(null, null, false, null, null, null, 255);
            } else {
                t3cVar = t3cVar2;
                str = strD0;
            }
            if (z3 != 0 || (t3cVar.c.length() <= 0 && !K(t3cVar))) {
                z4 = false;
            } else {
                int iOrdinal4 = i1fVar.ordinal();
                if (iOrdinal4 != 0) {
                    if (iOrdinal4 != 1) {
                        if (iOrdinal4 == 2) {
                            zIsEmpty = ((List) d5gVar3.getValue()).isEmpty();
                        }
                    } else if (((List) d5gVar2.getValue()).isEmpty() && (!dbb.L(lccVar) || collection == null || ((k0) collection).isEmpty())) {
                        zIsEmpty = true;
                    }
                    zIsEmpty = false;
                } else if (list4.isEmpty() && (t3cVar4.e || list2.isEmpty())) {
                    zIsEmpty = true;
                } else {
                    zIsEmpty = false;
                }
                if (zIsEmpty) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarN0 = leg.N0(ttf.d(pr9Var, 1.0f), lccVar.c0, whcVarO0, false, et5Var2, 12);
            rg1 rg1Var = xe8.u;
            final String str2 = str;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarN0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z10 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z10) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            Boolean boolValueOf = Boolean.valueOf(z9);
            tji tjiVarO0 = ayc.o0(300, 0, null, 6);
            final List list5 = list2;
            vt5 vt5Var2 = new vt5() { // from class: v9c
                /* JADX WARN: Code duplicated, block: B:53:0x017d  */
                /* JADX WARN: Code duplicated, block: B:55:0x0181  */
                @Override // defpackage.vt5
                public final Object g(Object obj6, Object obj7, Object obj8) {
                    boolean z11;
                    int i8;
                    int i9;
                    String strL;
                    cz2 cz2Var;
                    boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                    uu5 uu5Var3 = (uu5) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.h(zBooleanValue) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        pr9 pr9Var2 = pr9.q;
                        final float f3 = f2;
                        final i1f i1fVar2 = i1fVar;
                        s4c s4cVar2 = s4cVar;
                        jy1 jy1Var2 = a13.a;
                        if (zBooleanValue) {
                            uu5Var3.i0(1688507725);
                            sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                            WeakHashMap weakHashMap = mak.w;
                            s1b s1bVarM = leg.M(0.0f, f3 + 8.0f + 0.0f, 0.0f, nal.c(e9e.j(uu5Var3).e, uu5Var3).a() + 80.0f + 0.0f, 5);
                            boolean zE = uu5Var3.e(i1fVar2.ordinal()) | uu5Var3.e(s4cVar2.ordinal());
                            Object objT12 = uu5Var3.T();
                            if (zE || objT12 == jy1Var2) {
                                objT12 = new xva(i1fVar2, s4cVar2, (byte) 11);
                                uu5Var3.t0(objT12);
                            }
                            gk7.b(sr9VarD, null, s1bVarM, null, null, null, false, null, null, (gt5) objT12, uu5Var3, 12582918, 0, 890);
                            uu5Var3.r(false);
                        } else {
                            boolean z12 = z4;
                            final gt5 gt5Var13 = gt5Var9;
                            if (z12) {
                                uu5Var3.i0(2132717993);
                                boolean zE2 = uu5Var3.e(i1fVar2.ordinal());
                                th9 th9Var2 = th9Var;
                                boolean zE3 = zE2 | uu5Var3.e(th9Var2.ordinal()) | uu5Var3.g(gt5Var13);
                                t3c t3cVar5 = t3cVar;
                                boolean zG8 = zE3 | uu5Var3.g(t3cVar5);
                                Object objT13 = uu5Var3.T();
                                if (zG8 || objT13 == jy1Var2) {
                                    t01 t01Var = new t01((Object) i1fVar2, (Object) th9Var2, (Object) gt5Var13, (Object) t3cVar5, (byte) 11);
                                    uu5Var3.t0(t01Var);
                                    objT13 = t01Var;
                                }
                                q7b.d(t3cVar5, f3, (et5) objT13, uu5Var3, 0);
                                uu5Var3.r(false);
                            } else {
                                boolean z13 = z3;
                                final lcc lccVar3 = lccVar;
                                if (z13) {
                                    uu5Var3.i0(2132746678);
                                    int iOrdinal5 = i1fVar2.ordinal();
                                    if (iOrdinal5 != 0) {
                                        if (iOrdinal5 == 1) {
                                            uu5Var3.i0(2132753328);
                                            if (lccVar3.g) {
                                                uu5Var3.i0(1690876683);
                                                strL = ual.e0(R.string.empty_show_watchlist_deduped_to_watching, new Object[]{ual.d0(R.string.settings_show_watchlist_in_watching, uu5Var3)}, uu5Var3);
                                                uu5Var3.r(false);
                                            } else {
                                                strL = cg5.l(uu5Var3, 1691171431, R.string.empty_show_watchlist, uu5Var3, false);
                                            }
                                            uu5Var3.r(false);
                                        } else if (iOrdinal5 == 2) {
                                            i8 = 2132768828;
                                            i9 = R.string.empty_completed_shows;
                                        } else if (iOrdinal5 == 3) {
                                            i8 = 2132771838;
                                            i9 = R.string.empty_calendar_episodes;
                                        } else {
                                            if (iOrdinal5 != 4) {
                                                throw q8k.g(2132747799, uu5Var3, false);
                                            }
                                            i8 = 2132774871;
                                            i9 = R.string.no_dropped_items;
                                        }
                                        String str3 = strL;
                                        if (i1fVar2 != i1f.w) {
                                            cz2Var = f81.P;
                                        } else {
                                            cz2Var = null;
                                        }
                                        up4.a(str3, f3, null, cz2Var, uu5Var3, 0, 4);
                                        uu5Var3.r(false);
                                    } else {
                                        i8 = 2132748926;
                                        i9 = R.string.empty_shows_in_progress;
                                    }
                                    strL = cg5.l(uu5Var3, i8, i9, uu5Var3, false);
                                    String str4 = strL;
                                    if (i1fVar2 != i1f.w) {
                                        cz2Var = f81.P;
                                    } else {
                                        cz2Var = null;
                                    }
                                    up4.a(str4, f3, null, cz2Var, uu5Var3, 0, 4);
                                    uu5Var3.r(false);
                                } else {
                                    uu5Var3.i0(1693368494);
                                    int iOrdinal6 = s4cVar2.ordinal();
                                    final kpi kpiVar = kpiVarE;
                                    final wch wchVar = wchVarA0;
                                    final List list6 = list5;
                                    final gt5 gt5Var14 = gt5Var10;
                                    final gt5 gt5Var15 = gt5Var12;
                                    final gt5 gt5Var16 = gt5Var7;
                                    final gt5 gt5Var17 = gt5Var8;
                                    final gt5 gt5Var18 = gt5Var2;
                                    final List list7 = list4;
                                    final ut5 ut5Var4 = ut5Var;
                                    final gt5 gt5Var19 = gt5Var3;
                                    final d5g d5gVar7 = d5gVar2;
                                    final gt5 gt5Var20 = gt5Var11;
                                    final gt5 gt5Var21 = gt5Var;
                                    final d5g d5gVar8 = d5gVar3;
                                    final d5g d5gVar9 = d5gVar4;
                                    final gt5 gt5Var22 = gt5Var6;
                                    final gt5 gt5Var23 = gt5Var4;
                                    final d5g d5gVar10 = d5gVar5;
                                    final String str5 = str2;
                                    final a6a a6aVar2 = a6aVar;
                                    final ut5 ut5Var5 = ut5Var3;
                                    final d5g d5gVar11 = d5gVar6;
                                    final vt5 vt5Var3 = vt5Var;
                                    final gt5 gt5Var24 = gt5Var5;
                                    final mzf mzfVar2 = mzfVar;
                                    if (iOrdinal6 != 0) {
                                        if (iOrdinal6 != 1 && iOrdinal6 != 2) {
                                            throw q8k.g(2132834772, uu5Var3, false);
                                        }
                                        uu5Var3.i0(2132813703);
                                        ggc ggcVarA = f4c.b.a(Boolean.valueOf(s4cVar2 == s4c.u));
                                        final ml7 ml7Var2 = ml7Var;
                                        ick.c(ggcVarA, ul8.N(1990797333, new ut5() { // from class: w9c
                                            @Override // defpackage.ut5
                                            public final Object p(Object obj9, Object obj10) {
                                                uu5 uu5Var4 = (uu5) obj9;
                                                int iIntValue2 = ((Integer) obj10).intValue();
                                                if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    v56 v56Var = new v56(v8k.e(uu5Var4));
                                                    sr9 sr9VarD2 = ttf.d(pr9.q, 1.0f);
                                                    float f4 = f3 + 8.0f + 0.0f;
                                                    WeakHashMap weakHashMap2 = mak.w;
                                                    s1b s1bVar = new s1b(16.0f, f4, 16.0f, nal.c(e9e.j(uu5Var4).e, uu5Var4).a() + 80.0f + 0.0f);
                                                    ee0 ee0Var = new ee0(12.0f, true, new ds());
                                                    ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                                                    final kpi kpiVar2 = kpiVar;
                                                    boolean zG9 = uu5Var4.g(kpiVar2);
                                                    final wch wchVar2 = wchVar;
                                                    boolean zG10 = zG9 | uu5Var4.g(wchVar2);
                                                    final i1f i1fVar3 = i1fVar2;
                                                    boolean zE4 = zG10 | uu5Var4.e(i1fVar3.ordinal());
                                                    final lcc lccVar4 = lccVar3;
                                                    boolean zG11 = zE4 | uu5Var4.g(lccVar4);
                                                    final List list8 = list6;
                                                    boolean zI3 = zG11 | uu5Var4.i(list8);
                                                    final gt5 gt5Var25 = gt5Var14;
                                                    boolean zG12 = zI3 | uu5Var4.g(gt5Var25);
                                                    final gt5 gt5Var26 = gt5Var15;
                                                    boolean zG13 = zG12 | uu5Var4.g(gt5Var26);
                                                    final gt5 gt5Var27 = gt5Var18;
                                                    boolean zG14 = zG13 | uu5Var4.g(gt5Var27);
                                                    final gt5 gt5Var28 = gt5Var16;
                                                    boolean zG15 = zG14 | uu5Var4.g(gt5Var28);
                                                    final gt5 gt5Var29 = gt5Var17;
                                                    boolean zG16 = zG15 | uu5Var4.g(gt5Var29);
                                                    final gt5 gt5Var30 = gt5Var13;
                                                    boolean zG17 = zG16 | uu5Var4.g(gt5Var30);
                                                    final List list9 = list7;
                                                    boolean zI4 = zG17 | uu5Var4.i(list9);
                                                    final ut5 ut5Var6 = ut5Var4;
                                                    boolean zG18 = zI4 | uu5Var4.g(ut5Var6);
                                                    final gt5 gt5Var31 = gt5Var19;
                                                    boolean zG19 = zG18 | uu5Var4.g(gt5Var31);
                                                    final d5g d5gVar12 = d5gVar7;
                                                    boolean zG20 = zG19 | uu5Var4.g(d5gVar12);
                                                    final gt5 gt5Var32 = gt5Var20;
                                                    boolean zG21 = zG20 | uu5Var4.g(gt5Var32);
                                                    final gt5 gt5Var33 = gt5Var21;
                                                    boolean zG22 = zG21 | uu5Var4.g(gt5Var33);
                                                    final d5g d5gVar13 = d5gVar8;
                                                    boolean zG23 = zG22 | uu5Var4.g(d5gVar13);
                                                    final d5g d5gVar14 = d5gVar9;
                                                    boolean zG24 = zG23 | uu5Var4.g(d5gVar14);
                                                    final gt5 gt5Var34 = gt5Var22;
                                                    boolean zG25 = zG24 | uu5Var4.g(gt5Var34);
                                                    final gt5 gt5Var35 = gt5Var23;
                                                    boolean zG26 = zG25 | uu5Var4.g(gt5Var35);
                                                    final d5g d5gVar15 = d5gVar10;
                                                    boolean zG27 = zG26 | uu5Var4.g(d5gVar15);
                                                    final String str6 = str5;
                                                    boolean zG28 = zG27 | uu5Var4.g(str6);
                                                    final a6a a6aVar3 = a6aVar2;
                                                    boolean zI5 = zG28 | uu5Var4.i(a6aVar3);
                                                    final ut5 ut5Var7 = ut5Var5;
                                                    boolean zG29 = zI5 | uu5Var4.g(ut5Var7);
                                                    final d5g d5gVar16 = d5gVar11;
                                                    boolean zG30 = zG29 | uu5Var4.g(d5gVar16);
                                                    final vt5 vt5Var4 = vt5Var3;
                                                    boolean zG31 = zG30 | uu5Var4.g(vt5Var4);
                                                    final gt5 gt5Var36 = gt5Var24;
                                                    boolean zG32 = zG31 | uu5Var4.g(gt5Var36);
                                                    Object objT14 = uu5Var4.T();
                                                    if (zG32 || objT14 == a13.a) {
                                                        final mzf mzfVar3 = mzfVar2;
                                                        gt5 gt5Var37 = new gt5() { // from class: dac
                                                            /* JADX WARN: Code duplicated, block: B:30:0x0105  */
                                                            /* JADX WARN: Code duplicated, block: B:33:0x010c  */
                                                            /* JADX WARN: Code duplicated, block: B:35:0x012e  */
                                                            /* JADX WARN: Code duplicated, block: B:68:0x038c  */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            @Override // defpackage.gt5
                                                            public final Object j(Object obj11) {
                                                                int i10;
                                                                boolean z14;
                                                                gt5 gt5Var38;
                                                                lcc lccVar5;
                                                                byte b5;
                                                                ut5 ut5Var8;
                                                                ut5 ut5Var9;
                                                                lcc lccVar6;
                                                                gt5 gt5Var39;
                                                                mx6 mx6Var;
                                                                nk7 nk7Var = (nk7) obj11;
                                                                nk7Var.getClass();
                                                                kpi kpiVar3 = kpiVar2;
                                                                byte b6 = 0;
                                                                byte b7 = 1;
                                                                if (kpiVar3.a() != null) {
                                                                    nk7.s0(nk7Var, "unlock_slot", new jac((byte) 0), new cz2(267190787, true, new ty9(kpiVar3, (byte) 4)), 4);
                                                                }
                                                                wch wchVar3 = wchVar2;
                                                                if (wchVar3.a() != null) {
                                                                    nk7.s0(nk7Var, "tip_slot", new i8c((byte) 7), new cz2(-1286223686, true, new p9c(wchVar3, b6)), 4);
                                                                }
                                                                int iOrdinal7 = i1fVar3.ordinal();
                                                                byte b8 = 9;
                                                                byte b9 = 8;
                                                                lcc lccVar7 = lccVar4;
                                                                gt5 gt5Var40 = gt5Var25;
                                                                if (iOrdinal7 != 0) {
                                                                    byte b10 = 3;
                                                                    ut5 ut5Var10 = ut5Var6;
                                                                    gt5 gt5Var41 = gt5Var32;
                                                                    gt5 gt5Var42 = gt5Var33;
                                                                    if (iOrdinal7 == 1) {
                                                                        boolean zL = dbb.L(lccVar7);
                                                                        deb debVar2 = lccVar7.k1;
                                                                        if (zL) {
                                                                            nk7.s0(nk7Var, "watchlist_upcoming_header", new jac((byte) 1), new cz2(-737230364, true, new fac(lccVar7, gt5Var40, b7)), 4);
                                                                            if (!debVar2.contains(y0e.x)) {
                                                                                nk7.s0(nk7Var, "watchlist_upcoming_grid", new jac((byte) 2), new cz2(-1465746049, true, new gac(lccVar7, ut5Var10, gt5Var31, b7)), 4);
                                                                            }
                                                                        }
                                                                        jac jacVar = new jac((byte) 3);
                                                                        d5g d5gVar17 = d5gVar12;
                                                                        nk7.s0(nk7Var, "watchlist_all_header", jacVar, new cz2(174936201, true, new bac(lccVar7, gt5Var40, d5gVar17, b9)), 4);
                                                                        if (!debVar2.contains(y0e.y)) {
                                                                            List list10 = (List) d5gVar17.getValue();
                                                                            nk7Var.t0(list10.size(), new uib(new jac((byte) 4), list10, (byte) 27), null, new sac(list10, (byte) 2), new cz2(-1117249557, true, new cbc(list10, lccVar7, gt5Var41, gt5Var42, (byte) 0)));
                                                                        }
                                                                    } else if (iOrdinal7 == 2) {
                                                                        jac jacVar2 = new jac((byte) 5);
                                                                        d5g d5gVar18 = d5gVar13;
                                                                        nk7.s0(nk7Var, "watched_all_header", jacVar2, new cz2(1401610792, true, new bac(lccVar7, gt5Var40, d5gVar18, b8)), 4);
                                                                        if (!lccVar7.k1.contains(y0e.z)) {
                                                                            List list11 = (List) d5gVar18.getValue();
                                                                            nk7Var.t0(list11.size(), new uib(new jac((byte) 6), list11, (byte) 28), null, new sac(list11, (byte) 3), new cz2(-1117249557, true, new cbc(list11, lccVar7, gt5Var41, gt5Var42, (byte) 1)));
                                                                        }
                                                                    } else if (iOrdinal7 == 3) {
                                                                        ut5 ut5Var11 = ut5Var10;
                                                                        lcc lccVar8 = lccVar7;
                                                                        List<xw1> list12 = (List) d5gVar14.getValue();
                                                                        if (list12 != null) {
                                                                            for (xw1 xw1Var : list12) {
                                                                                String strName = xw1Var.a.name();
                                                                                Boolean bool = Boolean.TRUE;
                                                                                mzf mzfVar4 = mzfVar3;
                                                                                boolean zBooleanValue2 = ((Boolean) mzfVar4.getOrDefault(strName, bool)).booleanValue();
                                                                                nk7.s0(nk7Var, bjb.p("calendar_section_", strName), new jac((byte) 7), new cz2(1012958791, true, new cac(xw1Var, zBooleanValue2, strName, mzfVar4, (byte) 3)), 4);
                                                                                if (zBooleanValue2) {
                                                                                    mx6 mx6Var2 = xw1Var.b;
                                                                                    ut5 ut5Var12 = ut5Var11;
                                                                                    lccVar5 = lccVar8;
                                                                                    b5 = b10;
                                                                                    ut5Var8 = ut5Var12;
                                                                                    nk7Var.t0(((k0) mx6Var2).b(), new dbc(new bj9(strName, (byte) 13), mx6Var2, b10), null, new nv1(mx6Var2, (byte) 18), new cz2(-1117249557, true, new ebc(mx6Var2, lccVar5, ut5Var12, gt5Var34, gt5Var35, (byte) 0)));
                                                                                } else {
                                                                                    lccVar5 = lccVar8;
                                                                                    b5 = b10;
                                                                                    ut5Var8 = ut5Var11;
                                                                                }
                                                                                ut5Var11 = ut5Var8;
                                                                                b10 = b5;
                                                                                lccVar8 = lccVar5;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (iOrdinal7 != 4) {
                                                                            qp3.c();
                                                                            return null;
                                                                        }
                                                                        mx6 mx6Var3 = (mx6) d5gVar15.getValue();
                                                                        List list13 = mp4.q;
                                                                        List list14 = mx6Var3 == null ? list13 : mx6Var3;
                                                                        boolean zIsEmpty2 = list14.isEmpty();
                                                                        a6a a6aVar4 = a6aVar3;
                                                                        if (zIsEmpty2) {
                                                                            ut5Var9 = ut5Var10;
                                                                            lccVar6 = lccVar7;
                                                                            gt5Var39 = gt5Var40;
                                                                        } else {
                                                                            ut5Var9 = ut5Var10;
                                                                            List list15 = list14;
                                                                            lccVar6 = lccVar7;
                                                                            gt5Var39 = gt5Var40;
                                                                            nk7.s0(nk7Var, "dropped_shows_header", new jac((byte) 8), new cz2(-1352173887, true, new eac(str6, list15, lccVar7, gt5Var40, (byte) 1)), 4);
                                                                            if (!lccVar6.k1.contains(y0e.A)) {
                                                                                a6aVar4 = a6aVar4;
                                                                                nk7Var.t0(list15.size(), new uib(new jac((byte) 9), list15, (byte) 29), null, new sac(list15, (byte) 4), new cz2(-1117249557, true, new ov1(list15, (Object) a6aVar4, (Object) ut5Var9, (Object) ut5Var7, (byte) 18)));
                                                                            }
                                                                            mx6Var = (mx6) d5gVar16.getValue();
                                                                            if (mx6Var != null) {
                                                                                list13 = mx6Var;
                                                                            }
                                                                            if (!list13.isEmpty()) {
                                                                                nk7.s0(nk7Var, "dropped_seasons_header", new i8c((byte) 5), new cz2(752267576, true, new o9c(list13, lccVar6, gt5Var39, (byte) 0)), 4);
                                                                                if (!lccVar6.k1.contains(y0e.B)) {
                                                                                    nk7Var.t0(list13.size(), new dbc(new i8c((byte) 6), list13, (byte) 0), null, new sac(list13, (byte) 5), new cz2(-1117249557, true, new bh0(list13, (Object) a6aVar4, (Object) ut5Var9, (Object) vt5Var4, (Object) gt5Var36, (byte) 8)));
                                                                                }
                                                                            }
                                                                        }
                                                                        mx6Var = (mx6) d5gVar16.getValue();
                                                                        if (mx6Var != null) {
                                                                            list13 = mx6Var;
                                                                        }
                                                                        if (!list13.isEmpty()) {
                                                                            nk7.s0(nk7Var, "dropped_seasons_header", new i8c((byte) 5), new cz2(752267576, true, new o9c(list13, lccVar6, gt5Var39, (byte) 0)), 4);
                                                                            if (!lccVar6.k1.contains(y0e.B)) {
                                                                                nk7Var.t0(list13.size(), new dbc(new i8c((byte) 6), list13, (byte) 0), null, new sac(list13, (byte) 5), new cz2(-1117249557, true, new bh0(list13, (Object) a6aVar4, (Object) ut5Var9, (Object) vt5Var4, (Object) gt5Var36, (byte) 8)));
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    gt5 gt5Var43 = gt5Var40;
                                                                    t3c t3cVar6 = lccVar7.L0;
                                                                    deb debVar3 = lccVar7.k1;
                                                                    boolean z15 = t3cVar6.e;
                                                                    gt5 gt5Var44 = gt5Var26;
                                                                    gt5 gt5Var45 = gt5Var27;
                                                                    gt5 gt5Var46 = gt5Var28;
                                                                    gt5 gt5Var47 = gt5Var29;
                                                                    gt5 gt5Var48 = gt5Var30;
                                                                    if (z15) {
                                                                        i10 = -1117249557;
                                                                        z14 = false;
                                                                        gt5Var38 = gt5Var47;
                                                                    } else {
                                                                        List list16 = list8;
                                                                        if (list16.isEmpty()) {
                                                                            i10 = -1117249557;
                                                                            z14 = false;
                                                                        } else {
                                                                            nk7.s0(nk7Var, "watching_in_progress_header", new i8c((byte) 8), new cz2(-845608709, true, new o9c(list16, lccVar7, gt5Var43, b7)), 4);
                                                                            if (debVar3.contains(y0e.v)) {
                                                                                z14 = false;
                                                                                i10 = -1117249557;
                                                                            } else {
                                                                                i8c i8cVar = new i8c((byte) 9);
                                                                                int size = list16.size();
                                                                                dbc dbcVar = new dbc(i8cVar, list16, b7);
                                                                                sac sacVar = new sac(list16, (byte) 6);
                                                                                gt5Var43 = gt5Var43;
                                                                                bbc bbcVar = new bbc(list16, lccVar7, gt5Var44, gt5Var45, gt5Var46, gt5Var47, gt5Var48, (byte) 1);
                                                                                gt5Var46 = gt5Var46;
                                                                                gt5Var38 = gt5Var47;
                                                                                gt5Var48 = gt5Var48;
                                                                                i10 = -1117249557;
                                                                                z14 = false;
                                                                                nk7Var.t0(size, dbcVar, null, sacVar, new cz2(-1117249557, true, bbcVar));
                                                                            }
                                                                        }
                                                                        gt5Var38 = gt5Var47;
                                                                    }
                                                                    List list17 = list9;
                                                                    if (!list17.isEmpty()) {
                                                                        boolean z16 = lccVar7.L0.e;
                                                                        boolean z17 = (z16 || !debVar3.contains(y0e.w)) ? true : z14;
                                                                        gt5 gt5Var49 = gt5Var38;
                                                                        nk7.s0(nk7Var, "watching_on_hold_header", new i8c((byte) 10), new cz2(1806857522, true, new q9c(list17, z17, z16, gt5Var43, (byte) 0)), 4);
                                                                        if (z17) {
                                                                            nk7Var.t0(list17.size(), new dbc(new i8c((byte) 11), list17, (byte) 2), null, new sac(list17, (byte) 7), new cz2(i10, true, new bbc(list17, lccVar7, gt5Var44, gt5Var45, gt5Var46, gt5Var49, gt5Var48, (byte) 0)));
                                                                        }
                                                                    }
                                                                }
                                                                return woi.a;
                                                            }
                                                        };
                                                        uu5Var4.t0(gt5Var37);
                                                        objT14 = gt5Var37;
                                                    }
                                                    jn4.n(v56Var, sr9VarD2, ml7Var2, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT14, uu5Var4, 1769520, 1936);
                                                } else {
                                                    uu5Var4.b0();
                                                }
                                                return woi.a;
                                            }
                                        }, uu5Var3), uu5Var3, 56);
                                        z11 = false;
                                        uu5Var3.r(false);
                                    } else {
                                        uu5Var3.i0(1718697044);
                                        sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                                        WeakHashMap weakHashMap2 = mak.w;
                                        s1b s1bVarM2 = leg.M(0.0f, f3 + 8.0f + 0.0f, 0.0f, nal.c(e9e.j(uu5Var3).e, uu5Var3).a() + 80.0f + 0.0f, 5);
                                        boolean zG9 = uu5Var3.g(kpiVar) | uu5Var3.g(wchVar) | uu5Var3.e(i1fVar2.ordinal()) | uu5Var3.g(lccVar3) | uu5Var3.i(list6) | uu5Var3.g(gt5Var14) | uu5Var3.g(gt5Var15) | uu5Var3.g(gt5Var16) | uu5Var3.g(gt5Var17) | uu5Var3.g(gt5Var18) | uu5Var3.g(gt5Var13) | uu5Var3.i(list7) | uu5Var3.g(ut5Var4) | uu5Var3.g(gt5Var19) | uu5Var3.g(d5gVar7) | uu5Var3.g(gt5Var20) | uu5Var3.g(gt5Var21);
                                        final boolean z14 = z7;
                                        boolean zH = zG9 | uu5Var3.h(z14) | uu5Var3.g(d5gVar8) | uu5Var3.g(d5gVar9) | uu5Var3.g(gt5Var22) | uu5Var3.g(gt5Var23) | uu5Var3.g(d5gVar10) | uu5Var3.g(str5) | uu5Var3.i(a6aVar2) | uu5Var3.g(ut5Var5) | uu5Var3.g(d5gVar11) | uu5Var3.g(vt5Var3) | uu5Var3.g(gt5Var24);
                                        Object objT14 = uu5Var3.T();
                                        if (zH || objT14 == jy1Var2) {
                                            gt5 gt5Var25 = new gt5() { // from class: x9c
                                                /* JADX WARN: Code duplicated, block: B:65:0x0322  */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                @Override // defpackage.gt5
                                                public final Object j(Object obj9) {
                                                    gt5 gt5Var26;
                                                    gt5 gt5Var27;
                                                    int i10;
                                                    a6a a6aVar3;
                                                    int i11;
                                                    ut5 ut5Var6;
                                                    mn7 mn7Var = (mn7) obj9;
                                                    mn7Var.getClass();
                                                    kpi kpiVar2 = kpiVar;
                                                    byte b5 = 2;
                                                    if (kpiVar2.a() != null) {
                                                        mn7.t0(mn7Var, "unlock_slot", new cz2(-536900498, true, new ty9(kpiVar2, (byte) 2)), 2);
                                                    }
                                                    wch wchVar2 = wchVar;
                                                    if (wchVar2.a() != null) {
                                                        mn7.t0(mn7Var, "tip_slot", new cz2(-340945883, true, new p9c(wchVar2, b5)), 2);
                                                    }
                                                    int iOrdinal7 = i1fVar2.ordinal();
                                                    byte b6 = 0;
                                                    byte b7 = 3;
                                                    lcc lccVar4 = lccVar3;
                                                    gt5 gt5Var28 = gt5Var14;
                                                    if (iOrdinal7 != 0) {
                                                        byte b8 = 4;
                                                        ut5 ut5Var7 = ut5Var4;
                                                        gt5 gt5Var29 = gt5Var20;
                                                        gt5 gt5Var30 = gt5Var21;
                                                        if (iOrdinal7 == 1) {
                                                            boolean zL = dbb.L(lccVar4);
                                                            deb debVar2 = lccVar4.k1;
                                                            if (zL) {
                                                                mn7.t0(mn7Var, "watchlist_upcoming_header", new cz2(-1782912177, true, new fac(lccVar4, gt5Var28, b6)), 2);
                                                                if (!debVar2.contains(y0e.x)) {
                                                                    mn7.t0(mn7Var, "watchlist_upcoming_grid", new cz2(1725749738, true, new gac(lccVar4, ut5Var7, gt5Var19, b6)), 2);
                                                                }
                                                            }
                                                            d5g d5gVar12 = d5gVar7;
                                                            mn7.t0(mn7Var, "watchlist_all_header", new cz2(-268990732, true, new bac(lccVar4, gt5Var28, d5gVar12, b8)), 2);
                                                            if (!debVar2.contains(y0e.y)) {
                                                                List list8 = (List) d5gVar12.getValue();
                                                                mn7Var.u0(list8.size(), new dbc(new i8c((byte) 20), list8, b8), new sac(list8, (byte) 8), new cz2(802480018, true, new fbc(list8, lccVar4, gt5Var29, gt5Var30, z14)));
                                                            }
                                                        } else if (iOrdinal7 != 2) {
                                                            byte b9 = 11;
                                                            byte b10 = 10;
                                                            if (iOrdinal7 == 3) {
                                                                ut5 ut5Var8 = ut5Var7;
                                                                List<xw1> list9 = (List) d5gVar9.getValue();
                                                                if (list9 != null) {
                                                                    for (xw1 xw1Var : list9) {
                                                                        String strName = xw1Var.a.name();
                                                                        Boolean bool = Boolean.TRUE;
                                                                        mzf mzfVar3 = mzfVar2;
                                                                        boolean zBooleanValue2 = ((Boolean) mzfVar3.getOrDefault(strName, bool)).booleanValue();
                                                                        mn7.t0(mn7Var, bjb.p("calendar_section_", strName), new cz2(-315821880, true, new cac(xw1Var, zBooleanValue2, strName, mzfVar3, (byte) 1)), 2);
                                                                        if (zBooleanValue2) {
                                                                            mx6 mx6Var = xw1Var.b;
                                                                            ut5 ut5Var9 = ut5Var8;
                                                                            ut5Var8 = ut5Var9;
                                                                            mn7Var.u0(((k0) mx6Var).b(), new dbc(new bj9(strName, b9), mx6Var, b10), new nv1(mx6Var, (byte) 19), new cz2(802480018, true, new ebc(mx6Var, lccVar4, ut5Var9, gt5Var22, gt5Var23, (byte) 1)));
                                                                        }
                                                                        b9 = 11;
                                                                    }
                                                                }
                                                            } else {
                                                                if (iOrdinal7 != 4) {
                                                                    qp3.c();
                                                                    return null;
                                                                }
                                                                mx6 mx6Var2 = (mx6) d5gVar10.getValue();
                                                                mp4 mp4Var = mp4.q;
                                                                List list10 = mx6Var2 == null ? mp4Var : mx6Var2;
                                                                boolean zIsEmpty2 = list10.isEmpty();
                                                                a6a a6aVar4 = a6aVar2;
                                                                if (zIsEmpty2) {
                                                                    a6aVar3 = a6aVar4;
                                                                    i11 = 802480018;
                                                                    ut5Var6 = ut5Var7;
                                                                } else {
                                                                    List list11 = list10;
                                                                    i11 = 802480018;
                                                                    mn7.t0(mn7Var, "dropped_shows_header", new cz2(-1902820116, true, new eac(str5, list11, lccVar4, gt5Var28, (byte) 0)), 2);
                                                                    if (lccVar4.k1.contains(y0e.A)) {
                                                                        ut5Var6 = ut5Var7;
                                                                        lccVar4 = lccVar4;
                                                                        a6aVar3 = a6aVar4;
                                                                    } else {
                                                                        ut5Var6 = ut5Var7;
                                                                        lccVar4 = lccVar4;
                                                                        a6aVar3 = a6aVar4;
                                                                        mn7Var.u0(list11.size(), new dbc(new i8c((byte) 16), list11, (byte) 6), new sac(list11, (byte) 10), new cz2(802480018, true, new bh0(list11, (Object) lccVar4, (Object) a6aVar3, (Object) ut5Var6, (Object) ut5Var5, (byte) 9)));
                                                                    }
                                                                }
                                                                mx6 mx6Var3 = (mx6) d5gVar11.getValue();
                                                                List list12 = mx6Var3 == null ? mp4Var : mx6Var3;
                                                                if (!list12.isEmpty()) {
                                                                    mn7.t0(mn7Var, "dropped_seasons_header", new cz2(-846987165, true, new o9c(list12, lccVar4, gt5Var28, b5)), 2);
                                                                    if (!lccVar4.k1.contains(y0e.B)) {
                                                                        mn7Var.u0(list12.size(), new dbc(new i8c((byte) 17), list12, (byte) 7), new sac(list12, (byte) 11), new cz2(i11, true, new ag0(list12, (Object) lccVar4, (Object) a6aVar3, ut5Var6, vt5Var3, (qt5) gt5Var24, (byte) 7)));
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            d5g d5gVar13 = d5gVar8;
                                                            mn7.t0(mn7Var, "watched_all_header", new cz2(-308960045, true, new bac(lccVar4, gt5Var28, d5gVar13, b7)), 2);
                                                            if (!lccVar4.k1.contains(y0e.z)) {
                                                                List list13 = (List) d5gVar13.getValue();
                                                                mn7Var.u0(list13.size(), new dbc(new i8c((byte) 15), list13, (byte) 5), new sac(list13, (byte) 9), new cz2(802480018, true, new cbc(list13, lccVar4, gt5Var29, gt5Var30, (byte) 2)));
                                                            }
                                                        }
                                                    } else {
                                                        t3c t3cVar6 = lccVar4.L0;
                                                        deb debVar3 = lccVar4.k1;
                                                        boolean z15 = t3cVar6.e;
                                                        gt5 gt5Var31 = gt5Var15;
                                                        gt5 gt5Var32 = gt5Var16;
                                                        gt5 gt5Var33 = gt5Var17;
                                                        gt5 gt5Var34 = gt5Var18;
                                                        gt5 gt5Var35 = gt5Var13;
                                                        if (z15) {
                                                            gt5Var26 = gt5Var35;
                                                            gt5Var27 = gt5Var34;
                                                            i10 = 802480018;
                                                        } else {
                                                            List list14 = list6;
                                                            if (list14.isEmpty()) {
                                                                gt5Var26 = gt5Var35;
                                                                gt5Var27 = gt5Var34;
                                                                i10 = 802480018;
                                                            } else {
                                                                mn7.t0(mn7Var, "watching_in_progress_header", new cz2(123684326, true, new o9c(list14, lccVar4, gt5Var28, b7)), 2);
                                                                if (debVar3.contains(y0e.v)) {
                                                                    gt5Var26 = gt5Var35;
                                                                    gt5Var27 = gt5Var34;
                                                                    i10 = 802480018;
                                                                } else {
                                                                    i10 = 802480018;
                                                                    gt5Var27 = gt5Var34;
                                                                    gt5Var26 = gt5Var35;
                                                                    mn7Var.u0(list14.size(), new dbc(new i8c((byte) 18), list14, (byte) 8), new sac(list14, (byte) 12), new cz2(802480018, true, new bbc(list14, lccVar4, gt5Var31, gt5Var32, gt5Var33, gt5Var34, gt5Var35, (byte) 2)));
                                                                }
                                                            }
                                                        }
                                                        List list15 = list7;
                                                        if (!list15.isEmpty()) {
                                                            boolean z16 = lccVar4.L0.e;
                                                            boolean z17 = z16 || !debVar3.contains(y0e.w);
                                                            mn7.t0(mn7Var, "watching_on_hold_header", new cz2(316961565, true, new q9c(list15, z17, z16, gt5Var28, (byte) 1)), 2);
                                                            if (z17) {
                                                                mn7Var.u0(list15.size(), new dbc(new i8c((byte) 19), list15, (byte) 9), new sac(list15, (byte) 13), new cz2(i10, true, new bbc(list15, lccVar4, gt5Var31, gt5Var32, gt5Var33, gt5Var27, gt5Var26, (byte) 3)));
                                                            }
                                                        }
                                                    }
                                                    return woi.a;
                                                }
                                            };
                                            uu5Var3.t0(gt5Var25);
                                            objT14 = gt5Var25;
                                        }
                                        gk7.b(sr9VarD2, do7Var, s1bVarM2, null, null, null, false, null, null, (gt5) objT14, uu5Var3, 6, 0, 1016);
                                        z11 = false;
                                        uu5Var3.r(false);
                                    }
                                    uu5Var3.r(z11);
                                }
                            }
                        }
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            };
            lccVar2 = lccVar;
            uu5Var2 = uu5Var;
            v76.d(boolValueOf, null, tjiVarO0, "showsLoading", ul8.N(1204452526, vt5Var2, uu5Var2), uu5Var2, 27648, 2);
            sr9 sr9VarJ0 = leg.J0(yn1.a.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            mhc.a.a(whcVarO0, lccVar2.c0, null, 0L, 0L, 0.0f, uu5Var2, 1572864, 60);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            lccVar2 = lccVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final lcc lccVar3 = lccVar2;
            f0dVarW.d = new ut5(th9Var, s4cVar, lccVar3, do7Var, ml7Var, f2, et5Var, ut5Var, ut5Var2, vt5Var, gt5Var, gt5Var2, gt5Var3, gt5Var4, ut5Var3, gt5Var5, gt5Var6, gt5Var7, gt5Var8, et5Var2, gt5Var9, i) { // from class: kac
                public final /* synthetic */ ut5 A;
                public final /* synthetic */ ut5 B;
                public final /* synthetic */ vt5 C;
                public final /* synthetic */ gt5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ gt5 G;
                public final /* synthetic */ ut5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ gt5 N;
                public final /* synthetic */ th9 t;
                public final /* synthetic */ s4c u;
                public final /* synthetic */ lcc v;
                public final /* synthetic */ do7 w;
                public final /* synthetic */ ml7 x;
                public final /* synthetic */ float y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iK = nal.K(49);
                    q7b.x(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, (uu5) obj6, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void y(nzg nzgVar, final Context context, final boolean z, final CharSequence charSequence, final long j) {
        if (h5h.d(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) dok.H0.j(context);
        if (list.isEmpty()) {
            return;
        }
        nzgVar.a();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            nzgVar.a.b(new a0h(new osb(i), resolveInfo.loadLabel(packageManager).toString(), 0, new gt5() { // from class: psb
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    dok.I0.q(context, resolveInfo, Boolean.valueOf(z), charSequence, new h5h(j));
                    ((f0h) obj).close();
                    return woi.a;
                }
            }));
        }
        nzgVar.a();
    }

    public static final boolean z(IOException iOException) {
        return !(iOException instanceof ql4);
    }
}
