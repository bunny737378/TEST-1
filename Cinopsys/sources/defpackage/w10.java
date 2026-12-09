package defpackage;

import android.content.SharedPreferences;
import android.database.SQLException;
import android.util.Log;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w10 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w10(int i, go goVar, et5 et5Var) {
        this.q = (byte) 9;
        this.t = i;
        this.u = goVar;
        this.v = et5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() throws Throwable {
        v70 v70Var;
        boolean zB;
        String strL;
        String str;
        String strL2;
        String str2;
        boolean z = true;
        byte b = 0;
        Object[] objArr = 0;
        switch (this.q) {
            case 0:
                boolean z2 = this.t;
                zm1 zm1Var = (zm1) this.u;
                et5 et5Var = (et5) this.v;
                if (!z2) {
                    zm1Var.a();
                    et5Var.b();
                }
                return woi.a;
            case 1:
                w43 w43Var = (w43) this.u;
                boolean z3 = this.t;
                yb3 yb3Var = (yb3) this.v;
                String str3 = z3 ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str3 + " connection.");
                sb.append("\n\n");
                sb.append("Request coroutine: " + yb3Var);
                sb.append("\n\nWriter pool:\n");
                w43Var.t.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                w43Var.q.d(sb);
                try {
                    q7b.j0(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return woi.a;
                }
            case 2:
                boolean z4 = this.t;
                gy0 gy0Var = (gy0) this.u;
                List list = (List) this.v;
                if (z4) {
                    gy0Var.n(list.size());
                }
                return woi.a;
            case 3:
                boolean z5 = this.t;
                vz4 vz4Var = (vz4) this.u;
                List list2 = (List) this.v;
                if (z5) {
                    vz4Var.b.n(list2.size());
                }
                vz4Var.f.set(false);
                vz4Var.c();
                return woi.a;
            case 4:
                ha4 ha4Var = (ha4) this.u;
                boolean z6 = this.t;
                e4a e4aVar = (e4a) this.v;
                e4aVar.setValue(dr4.W((List) e4aVar.getValue(), ha4Var.a, z6));
                return woi.a;
            case 5:
                ((zm5) this.u).e((um5) this.v, !this.t);
                return woi.a;
            case 6:
                ((mzf) this.u).put((Integer) this.v, Boolean.valueOf(!this.t));
                return woi.a;
            case 7:
                ((ad5) this.u).a((fc5) ((e4a) this.v).getValue(), this.t, Float.MAX_VALUE, new wva((byte) 14));
                return woi.a;
            case 8:
                vkc vkcVar = (vkc) this.u;
                j1d j1dVar = (j1d) this.v;
                boolean z7 = this.t;
                boolean z8 = j1dVar.q;
                vkcVar.V.i(vkcVar.w.f(), z8 ? q3d.AppStart : q3d.Foreground);
                if (z8) {
                    trd trdVar = vkcVar.b0;
                    i53.A(trdVar.b, null, null, new qrd(trdVar, null), 3);
                }
                if (!z7 && !vkcVar.y.f.t && (z8 || vkcVar.v.s(vkcVar.i(), false))) {
                    qe8 qe8Var = qe8.DEBUG;
                    ji1 ji1Var = new ji1(qe8Var, (byte) 5);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str2 = (String) ji1Var.b();
                                Log.d(strL2, str2);
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str2 = (String) ji1Var.b();
                                Log.d(strL2, str2);
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str2 = (String) ji1Var.b();
                                Log.d(strL2, str2);
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str2 = (String) ji1Var.b();
                                Log.d(strL2, str2);
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                            }
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                            vkcVar.z.d(vkcVar.w.f(), ou1.FETCH_CURRENT, false, vkcVar.f(), false, new vgl((Object) vkcVar, (byte) 22));
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                }
                eji ejiVar = vkcVar.J;
                String strF = vkcVar.w.f();
                ejiVar.getClass();
                if (!ejiVar.a) {
                    pla plaVar = (pla) ejiVar.b;
                    synchronized (plaVar) {
                        Date date = (Date) plaVar.e.a;
                        bg2 bg2Var = plaVar.d;
                        int i = iq3.c;
                        if (!iq3.a(date, false, bg2Var, hq3.z) && e77.i(plaVar.g, plaVar.f.q())) {
                            z = false;
                        }
                    }
                    if (z) {
                        qe8 qe8Var2 = qe8.DEBUG;
                        ji1 ji1Var2 = new ji1(qe8Var2, (byte) 2);
                        switch (ye8.a[qe8Var2.ordinal()]) {
                            case 1:
                                se8 se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                    str = (String) ji1Var2.b();
                                    Log.d(strL, str);
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ji1Var2.b());
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 3:
                                se8 se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 4:
                                se8 se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 5:
                                se8 se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                    str = (String) ji1Var2.b();
                                    Log.d(strL, str);
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ji1Var2.b());
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 7:
                                se8 se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 8:
                                se8 se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                    str = (String) ji1Var2.b();
                                    Log.d(strL, str);
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 9:
                                se8 se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                    str = (String) ji1Var2.b();
                                    Log.d(strL, str);
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 10:
                                se8 se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 11:
                                se8 se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ji1Var2.b());
                                ejiVar.d(strF, false, null, null);
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ji1Var2.b());
                                }
                                ejiVar.d(strF, false, null, null);
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ji1Var2.b());
                                ejiVar.d(strF, false, null, null);
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                }
                vkcVar.H.n(vkcVar.f(), null);
                lz3 lz3Var = lz3.DEFAULT;
                if (!vkcVar.y.f.u) {
                    fsc fscVar = vkcVar.x;
                    String strI = vkcVar.i();
                    fscVar.getClass();
                    lz3Var.getClass();
                    keg kegVar = (keg) fscVar.v;
                    ma0 ma0Var = new ma0(fscVar, (y82) (objArr == true ? 1 : 0), lz3Var, strI);
                    synchronized (kegVar) {
                        ma0Var.b();
                    }
                }
                lb5 lb5Var = vkcVar.E;
                if (lb5Var.e()) {
                    u54 u54Var = (u54) lb5Var.v;
                    synchronized (u54Var) {
                        SharedPreferences sharedPreferences = u54Var.a;
                        zB = iq3.b(sharedPreferences.contains((String) u54Var.n.getValue()) ? new Date(sharedPreferences.getLong((String) u54Var.n.getValue(), -1L)) : null, v54.a, u54Var.c);
                    }
                    if (zB) {
                        se8 se8Var21 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var21) <= 0) {
                            q8k.i(se8Var21, new StringBuilder("[Purchases] - "), "Product entitlement mappings are stale. Updating.");
                        }
                        vv0 vv0Var = (vv0) lb5Var.t;
                        pn6 pn6Var = new pn6(lb5Var, (byte) 19);
                        x5a x5aVar = new x5a((byte) 6);
                        rv0 rv0Var = new rv0(vv0Var, "/v1/product_entitlement_mapping");
                        synchronized (vv0Var) {
                            vv0Var.b(vv0Var.m, rv0Var, vv0Var.b, "/v1/product_entitlement_mapping", new k3b(pn6Var, x5aVar), lz3.LONG);
                        }
                    }
                }
                vkcVar.e(lz3Var);
                if (z8 && (v70Var = vkcVar.B) != null) {
                    ((sc4) v70Var.w).a(new qs(new j64(v70Var, b), (byte) 2), lz3.NONE);
                }
                return woi.a;
            default:
                boolean z9 = this.t;
                go goVar = (go) this.u;
                et5 et5Var2 = (et5) this.v;
                if (z9 != goVar.q.f()) {
                    goVar.p(z9 ? 1 : 0);
                }
                et5Var2.b();
                return woi.a;
        }
    }

    public /* synthetic */ w10(Object obj, Serializable serializable, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = serializable;
        this.t = z;
    }

    public /* synthetic */ w10(Object obj, boolean z, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
    }

    public /* synthetic */ w10(boolean z, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
        this.v = obj2;
    }
}
