package defpackage;

import com.cinopsys.movieshows.R;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e00 implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ e00(byte b) {
        this.q = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [rr9] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [rr9] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r1v10, types: [h4a] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [h4a] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return d00.a();
            case 1:
                kr4 kr4Var = (kr4) obj2;
                if (((kr4) obj) == kr4Var && kr4Var == kr4.u) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                t3a t3aVar = (t3a) obj;
                t3aVar.getClass();
                obj2.getClass();
                t3aVar.f(new qpb("trakt_access_token"), (String) obj2);
                return woiVar;
            case 3:
                t3a t3aVar2 = (t3a) obj;
                t3aVar2.getClass();
                obj2.getClass();
                t3aVar2.f(new qpb("trakt_refresh_token"), (String) obj2);
                return woiVar;
            case 4:
                t3a t3aVar3 = (t3a) obj;
                t3aVar3.getClass();
                obj2.getClass();
                t3aVar3.f(new qpb("trakt_token_expires_at"), (Long) obj2);
                return woiVar;
            case 5:
                t3a t3aVar4 = (t3a) obj;
                t3aVar4.getClass();
                obj2.getClass();
                t3aVar4.f(new qpb("trakt_user_slug"), (String) obj2);
                return woiVar;
            case 6:
                t3a t3aVar5 = (t3a) obj;
                t3aVar5.getClass();
                obj2.getClass();
                t3aVar5.f(new qpb("trakt_user_name"), (String) obj2);
                return woiVar;
            case 7:
                t3a t3aVar6 = (t3a) obj;
                t3aVar6.getClass();
                obj2.getClass();
                t3aVar6.f(new qpb("trakt_user_avatar"), (String) obj2);
                return woiVar;
            case 8:
                t3a t3aVar7 = (t3a) obj;
                t3aVar7.getClass();
                obj2.getClass();
                t3aVar7.f(new qpb("trakt_instant_sync"), (Boolean) obj2);
                return woiVar;
            case 9:
                t3a t3aVar8 = (t3a) obj;
                t3aVar8.getClass();
                obj2.getClass();
                t3aVar8.f(new qpb("trakt_instant_sync"), (Boolean) obj2);
                return woiVar;
            case 10:
                int iIntValue = ((Integer) obj2).intValue();
                ((n00) obj).getClass();
                return rn3.e0(y5a.c, y5a.a(iIntValue));
            case 11:
                ((Integer) obj2).getClass();
                ((n00) obj).getClass();
                return rn3.e0(y5a.m, y5a.n);
            case 12:
                ((Integer) obj2).getClass();
                ((n00) obj).getClass();
                return rn3.e0(y5a.d, y5a.f);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iIntValue2 = ((Integer) obj2).intValue();
                ((n00) obj).getClass();
                return rn3.e0(y5a.j, y5a.a(iIntValue2));
            case 14:
                ((Integer) obj2).getClass();
                ((n00) obj).getClass();
                return rn3.e0(y5a.d, y5a.f);
            case 15:
                yj2 yj2Var = (yj2) obj2;
                ((bkd) obj).getClass();
                yj2Var.getClass();
                return Float.valueOf(yj2Var.b.h());
            case 16:
                uu5 uu5Var = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    rs6.a(dtk.n(), ual.d0(R.string.calendar, uu5Var), null, ((pl8) uu5Var.k(sl8.a)).a.s, uu5Var, 0, 4);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 17:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var2.b0();
                }
                return woiVar;
            case 18:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var3.b0();
                }
                return woiVar;
            case 19:
                ((ci7) ((u03) obj)).h0((sr9) obj2);
                return woiVar;
            case 20:
                u13 u13Var = (u13) obj2;
                ci7 ci7Var = (ci7) ((u03) obj);
                ci7Var.U = u13Var;
                aca acaVar = ci7Var.Y;
                l6g l6gVar = x13.e;
                scb scbVar = (scb) u13Var;
                scbVar.getClass();
                ci7Var.d0((w04) e9e.z(scbVar, l6gVar));
                scb scbVar2 = (scb) u13Var;
                eh7 eh7Var = (eh7) e9e.z(scbVar2, x13.j);
                if (ci7Var.S != eh7Var) {
                    ci7Var.S = eh7Var;
                    ci7Var.G();
                    ci7 ci7VarV = ci7Var.v();
                    if (ci7VarV != null) {
                        ci7VarV.D();
                    } else {
                        gt gtVar = ci7Var.G;
                        if (gtVar != null) {
                            gtVar.invalidate();
                        }
                    }
                    ci7Var.F();
                    for (rr9 rr9Var = (rr9) acaVar.g; rr9Var != null; rr9Var = rr9Var.x) {
                        rr9Var.j0();
                    }
                }
                ci7Var.i0((fzi) e9e.z(scbVar2, x13.p));
                rr9 rr9Var2 = (rr9) acaVar.g;
                if ((rr9Var2.v & 32768) != 0) {
                    while (rr9Var2 != null) {
                        if ((rr9Var2.u & 32768) != 0) {
                            ?? K = rr9Var2;
                            ?? h4aVar = 0;
                            while (K != 0) {
                                if (K instanceof s13) {
                                    rr9 rr9Var3 = ((rr9) ((s13) K)).q;
                                    if (rr9Var3.F) {
                                        hca.c(rr9Var3);
                                    } else {
                                        rr9Var3.B = true;
                                    }
                                } else if ((K.u & 32768) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var4 = ((sz3) K).H;
                                    int i = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var4 != null) {
                                        if ((rr9Var4.u & 32768) != 0) {
                                            i++;
                                            h4aVar = h4aVar;
                                            if (i == 1) {
                                                K = rr9Var4;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var4);
                                            }
                                        }
                                        rr9Var4 = rr9Var4.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                        if ((rr9Var2.v & 32768) != 0) {
                            rr9Var2 = rr9Var2.x;
                        }
                    }
                }
                return woiVar;
            case 21:
                ((ci7) ((u03) obj)).g0((wa9) obj2);
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                ((ci7) ((u03) obj)).getClass();
                return woiVar;
            case 23:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 24:
                return ((yb3) obj).O((wb3) obj2);
            case 25:
                return ((yb3) obj).O((wb3) obj2);
            case 26:
                xk9 xk9Var = (xk9) obj;
                Throwable cancellationException = (Throwable) obj2;
                xk9Var.getClass();
                sv2 sv2Var = xk9Var.b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                sv2Var.g0(new vv2(cancellationException, false));
                return woiVar;
            case 27:
                qx3 qx3Var = (qx3) obj2;
                return bn1.O(Integer.valueOf(((c4b) qx3Var.e.u).h()), Float.valueOf(zsk.t(((b4b) qx3Var.e.v).h(), -0.5f, 0.5f)), Integer.valueOf(qx3Var.m()));
            case 28:
                return Boolean.valueOf(e77.i(obj, obj2));
            default:
                ((Integer) obj2).intValue();
                return new x56(v76.e(1));
        }
    }
}
