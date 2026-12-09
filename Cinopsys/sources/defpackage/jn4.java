package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Size;
import android.util.SizeF;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.data.worker.TokenRefreshWorker;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class jn4 implements ezi {
    public static final pp6 e;
    public static final akd f;
    public static final xe8 g;
    public static jw6 p;
    public static jw6 q;
    public static final ce0 a = new ce0(1);
    public static final ce0 b = new ce0(0);
    public static final be0 c = new be0(1);
    public static final be0 d = new be0(0);
    public static final kd4 h = new kd4();
    public static final bg2 i = new bg2(16);
    public static final b1d j = new b1d(0.0f, 0.0f, 10.0f, 10.0f);
    public static final String[] k = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] l = {"ad_impression", "in_app_purchase"};
    public static final String[] m = {"ad_impression", "in_app_purchase"};
    public static final String[] n = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] o = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    static {
        byte b2 = 25;
        e = new pp6(b2);
        f = new akd(b2);
        g = new xe8(b2);
    }

    public static final boolean A(d7k d7kVar, d7k d7kVar2) {
        if (d7kVar == d7kVar2) {
            return true;
        }
        return Math.abs(d7kVar.a - d7kVar2.a) < 0.001f && Math.abs(d7kVar.b - d7kVar2.b) < 0.001f;
    }

    public static final hc3 B(uu5 uu5Var) {
        return new z2d(uu5Var.S);
    }

    public static final l53 C(en2 en2Var, en2 en2Var2) {
        if (en2Var == en2Var2) {
            return new j53(en2Var, en2Var, 1);
        }
        return (bv3.u(en2Var.b, 12884901888L) && bv3.u(en2Var2.b, 12884901888L)) ? new k53((ned) en2Var, (ned) en2Var2) : new l53(en2Var, en2Var2, 0);
    }

    public static final c83 D(tgd tgdVar, String[] strArr, ut5 ut5Var) {
        ja3 ja3Var;
        k3b k3bVar;
        tgdVar.getClass();
        x87 x87VarE = tgdVar.e();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        ul8.W(x87VarE.a);
        dji djiVar = x87VarE.b;
        ybe ybeVar = new ybe();
        byte b2 = 0;
        for (String str : strArr2) {
            LinkedHashMap linkedHashMap = djiVar.c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) linkedHashMap.get(lowerCase);
            if (set != null) {
                ybeVar.addAll(set);
            } else {
                ybeVar.add(str);
            }
        }
        String[] strArr3 = (String[]) ual.f(ybeVar).toArray(new String[0]);
        int length = strArr3.length;
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            ja3Var = null;
            if (i2 >= length) {
                k3bVar = new k3b(strArr3, iArr);
                break;
            }
            String str2 = strArr3[i2];
            LinkedHashMap linkedHashMap2 = djiVar.e;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap2.get(lowerCase2);
            if (num == null) {
                ds.i("There is no table with name ".concat(str2));
                k3bVar = null;
                break;
            }
            iArr[i2] = num.intValue();
            i2++;
        }
        String[] strArr4 = (String[]) k3bVar.q;
        int[] iArr2 = (int[]) k3bVar.t;
        strArr4.getClass();
        iArr2.getClass();
        return new c83(qgl.l(new ih5(new kh5(new vb2(x87VarE, ja3Var, (byte) 3), new ba0(new pm3(djiVar, iArr2, true, true, strArr4, (ja3) null), (byte) 11)), new f60(x87VarE, null), b2), -1), tgdVar, ut5Var, (byte) 2);
    }

    public static final Object E(eo3 eo3Var, ut5 ut5Var, ja3 ja3Var) {
        return eo3Var.c(ja3Var, new oy0(ut5Var, null, (byte) 20));
    }

    public static final boolean F(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final a3a G(f8e f8eVar, gt5 gt5Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            d8e d8eVarA = f8eVar.a();
            ci7 ci7Var = d8eVarA.c;
            if (!ci7Var.K() || !ci7Var.J()) {
                a3a a3aVar = q47.a;
                a3aVar.getClass();
                return a3aVar;
            }
            b1d b1dVarG = d8eVarA.g();
            a3a a3aVar2 = new a3a(48);
            p26 p26Var = new p26((byte) 23);
            p26Var.C(b0(b1dVarG));
            J(gt5Var, new p26((byte) 23), p26Var, a3aVar2, d8eVarA, d8eVarA, false);
            return a3aVar2;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    public static final void H(gt5 gt5Var, p26 p26Var, p26 p26Var2, a3a a3aVar, d8e d8eVar, d8e d8eVar2, boolean z) {
        boolean z2;
        p26 p26Var3 = p26Var;
        Region region = (Region) p26Var3.t;
        p26 p26Var4 = p26Var2;
        Region region2 = (Region) p26Var4.t;
        ci7 ci7Var = d8eVar2.c;
        w7e w7eVar = d8eVar2.d;
        ci7 ci7Var2 = d8eVar2.c;
        if (!ci7Var.K() || !ci7Var2.J() || region2.isEmpty()) {
            if (d8eVar2.n()) {
                I(a3aVar, d8eVar, d8eVar2, z);
                return;
            }
            return;
        }
        b1d b1dVarM = d8eVar2.m();
        if (b1dVarM.j()) {
            pz3 pz3VarF = d8eVar2.f();
            if (pz3VarF == null) {
                b27 b27Var = (b27) ci7Var2.Y.d;
                b1dVarM = i53.t(b27Var).W(b27Var, false);
            } else {
                rr9 rr9Var = ((rr9) pz3VarF).q;
                Object objG = w7eVar.q.g(u7e.b);
                if (objG == null) {
                    objG = null;
                }
                b1dVarM = leg.e0(rr9Var, objG != null, false);
            }
        }
        w47 w47VarB0 = b0(b1dVarM);
        p26Var3.C(w47VarB0);
        if (z) {
            z2 = true;
        } else {
            if (w7eVar.u) {
                if (w7eVar.q.c(i8e.q)) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i2 = d8eVar2.f;
            d8e d8eVar3 = d8eVar;
            if (i2 == d8eVar3.f) {
                i2 = -1;
            }
            Rect bounds = region.getBounds();
            ti tiVar = new ti(d8eVar2, new w47(bounds.left, bounds.top, bounds.right, bounds.bottom), z2);
            a3a a3aVar2 = a3aVar;
            a3aVar2.j(i2, tiVar);
            List listI = d8eVar2.i((4 & 1) != 0 ? !d8eVar2.b : false, (4 & 2) == 0);
            int size = listI.size() - 1;
            while (-1 < size) {
                if (!((Boolean) gt5Var.j(listI.get(size))).booleanValue()) {
                    H(gt5Var, p26Var3, p26Var4, a3aVar2, d8eVar3, (d8e) listI.get(size), z2);
                }
                size--;
                p26Var3 = p26Var;
                p26Var4 = p26Var2;
                a3aVar2 = a3aVar;
                d8eVar3 = d8eVar;
            }
            if (O(d8eVar2)) {
                region2.op(w47VarB0.a, w47VarB0.b, w47VarB0.c, w47VarB0.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void I(a3a a3aVar, d8e d8eVar, d8e d8eVar2, boolean z) {
        ci7 ci7Var;
        d8e d8eVarL = d8eVar2.l();
        b1d b1dVarG = (d8eVarL == null || (ci7Var = d8eVarL.c) == null || !ci7Var.K()) ? j : d8eVarL.g();
        int i2 = d8eVar2.f;
        if (i2 == d8eVar.f) {
            i2 = -1;
        }
        a3aVar.j(i2, new ti(d8eVar2, b0(b1dVarG), z));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:68:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0142  */
    /* JADX WARN: Code duplicated, block: B:75:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:82:0x0182  */
    /* JADX WARN: Code duplicated, block: B:86:0x019f  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00b0 A[ADDED_TO_REGION, EDGE_INSN: B:97:0x00b0->B:39:0x00b0 BREAK  A[LOOP:0: B:32:0x0094->B:37:0x00aa], REMOVE, SYNTHETIC] */
    public static final void J(gt5 gt5Var, p26 p26Var, p26 p26Var2, a3a a3aVar, d8e d8eVar, d8e d8eVar2, boolean z) {
        boolean z2;
        boolean z3;
        List listI;
        int size;
        d8e d8eVarL;
        boolean z4;
        p26 p26Var3;
        pz3 pz3VarF;
        Object objG;
        boolean z5;
        b1d b1dVarE0;
        int size2;
        gca gcaVarD;
        gca gcaVarD2;
        y3a y3aVar;
        gt5 gt5Var2 = gt5Var;
        d8e d8eVar3 = d8eVar;
        int i2 = d8eVar3.f;
        Region region = (Region) p26Var.t;
        Region region2 = (Region) p26Var2.t;
        ci7 ci7Var = d8eVar2.c;
        ci7 ci7Var2 = d8eVar2.c;
        w7e w7eVar = d8eVar2.d;
        int i3 = d8eVar2.f;
        boolean z6 = (ci7Var.K() && ci7Var2.J()) ? false : true;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z6 || d8eVar2.n()) {
                w47 w47VarB0 = b0(d8eVar2.m());
                p26Var.C(w47VarB0);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!z) {
                    if (w7eVar.u) {
                        z2 = true;
                        if (w7eVar.q.c(i8e.q)) {
                        }
                        if (!region.op(region2, Region.Op.INTERSECT)) {
                            if (d8eVar2.n()) {
                                I(a3aVar, d8eVar, d8eVar2, z);
                                return;
                            } else {
                                if (i3 == -1) {
                                    Rect bounds = region.getBounds();
                                    a3aVar.j(i3, new ti(d8eVar2, new w47(bounds.left, bounds.top, bounds.right, bounds.bottom), z3));
                                    return;
                                }
                                return;
                            }
                        }
                        Rect bounds2 = region.getBounds();
                        a3aVar.j(i3, new ti(d8eVar2, new w47(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom), z3));
                        listI = d8eVar2.i((4 & 1) != 0 ? !d8eVar2.b : false, (4 & 2) == 0);
                        if (w7eVar.u) {
                            d8eVarL = d8eVar2.l();
                            while (true) {
                                if (d8eVarL == null) {
                                    d8eVarL = null;
                                    break;
                                }
                                y3aVar = d8eVarL.d.q;
                                if (!y3aVar.c(i8e.x) || y3aVar.c(i8e.w)) {
                                    break;
                                } else {
                                    d8eVarL = d8eVarL.l();
                                }
                            }
                            if (d8eVarL == null) {
                                z4 = false;
                            } else {
                                gcaVarD = d8eVar2.d();
                                if (gcaVarD == null) {
                                    gcaVarD = null;
                                } else {
                                    if (!gcaVarD.q1().F) {
                                        gcaVarD = null;
                                    }
                                    if (gcaVarD == null) {
                                        gcaVarD = null;
                                    }
                                }
                                gcaVarD2 = d8eVarL.d();
                                if (gcaVarD2 == null) {
                                    gcaVarD2 = null;
                                } else {
                                    if (!gcaVarD2.q1().F) {
                                        gcaVarD2 = null;
                                    }
                                    if (gcaVarD2 == null) {
                                        gcaVarD2 = null;
                                    }
                                }
                                if (gcaVarD != null || gcaVarD2 == null) {
                                    z4 = false;
                                } else {
                                    b1d b1dVarW = gcaVarD2.W(gcaVarD, false);
                                    z4 = !b1dVarW.equals(b1dVarW.i(qgl.g(0L, d26.P(gcaVarD2.u))));
                                }
                            }
                            if (z4) {
                                p26Var3 = new p26((byte) 23);
                                pz3VarF = d8eVar2.f();
                                if (pz3VarF == null) {
                                    b27 b27Var = (b27) ci7Var2.Y.d;
                                    b1dVarE0 = i53.t(b27Var).W(b27Var, false);
                                } else {
                                    rr9 rr9Var = ((rr9) pz3VarF).q;
                                    objG = w7eVar.q.g(u7e.b);
                                    if (objG == null) {
                                        objG = null;
                                    }
                                    if (objG != null) {
                                        z5 = z2;
                                    } else {
                                        z5 = false;
                                    }
                                    b1dVarE0 = leg.e0(rr9Var, z5, false);
                                }
                                p26Var3.C(b0(b1dVarE0));
                                size2 = listI.size() - 1;
                                while (-1 < size2) {
                                    if (!((Boolean) gt5Var2.j(listI.get(size2))).booleanValue()) {
                                        H(gt5Var2, new p26((byte) 23), p26Var3, a3aVar, d8eVar3, (d8e) listI.get(size2), z3);
                                    }
                                    size2--;
                                    d8eVar3 = d8eVar;
                                }
                            } else {
                                size = listI.size() - 1;
                                while (-1 < size) {
                                    if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                                        J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                                    }
                                    size--;
                                    gt5Var2 = gt5Var;
                                }
                            }
                        } else {
                            size = listI.size() - 1;
                            while (-1 < size) {
                                if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                                    J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                                }
                                size--;
                                gt5Var2 = gt5Var;
                            }
                        }
                        if (O(d8eVar2)) {
                            region2.op(w47VarB0.a, w47VarB0.b, w47VarB0.c, w47VarB0.d, Region.Op.DIFFERENCE);
                        }
                    }
                    z2 = true;
                    z3 = false;
                    if (!region.op(region2, Region.Op.INTERSECT)) {
                        if (d8eVar2.n()) {
                            I(a3aVar, d8eVar, d8eVar2, z);
                            return;
                        } else {
                            if (i3 == -1) {
                                Rect bounds3 = region.getBounds();
                                a3aVar.j(i3, new ti(d8eVar2, new w47(bounds3.left, bounds3.top, bounds3.right, bounds3.bottom), z3));
                                return;
                            }
                            return;
                        }
                    }
                    Rect bounds4 = region.getBounds();
                    a3aVar.j(i3, new ti(d8eVar2, new w47(bounds4.left, bounds4.top, bounds4.right, bounds4.bottom), z3));
                    listI = d8eVar2.i((4 & 1) != 0 ? !d8eVar2.b : false, (4 & 2) == 0);
                    if (w7eVar.u) {
                        d8eVarL = d8eVar2.l();
                        while (true) {
                            if (d8eVarL == null) {
                                d8eVarL = null;
                                break;
                            }
                            y3aVar = d8eVarL.d.q;
                            if (y3aVar.c(i8e.x)) {
                                break;
                            }
                            break;
                            break;
                            d8eVarL = d8eVarL.l();
                        }
                        if (d8eVarL == null) {
                            z4 = false;
                        } else {
                            gcaVarD = d8eVar2.d();
                            if (gcaVarD == null) {
                                gcaVarD = null;
                            } else {
                                if (!gcaVarD.q1().F) {
                                    gcaVarD = null;
                                }
                                if (gcaVarD == null) {
                                    gcaVarD = null;
                                }
                            }
                            gcaVarD2 = d8eVarL.d();
                            if (gcaVarD2 == null) {
                                gcaVarD2 = null;
                            } else {
                                if (!gcaVarD2.q1().F) {
                                    gcaVarD2 = null;
                                }
                                if (gcaVarD2 == null) {
                                    gcaVarD2 = null;
                                }
                            }
                            if (gcaVarD != null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            p26Var3 = new p26((byte) 23);
                            pz3VarF = d8eVar2.f();
                            if (pz3VarF == null) {
                                b27 b27Var2 = (b27) ci7Var2.Y.d;
                                b1dVarE0 = i53.t(b27Var2).W(b27Var2, false);
                            } else {
                                rr9 rr9Var2 = ((rr9) pz3VarF).q;
                                objG = w7eVar.q.g(u7e.b);
                                if (objG == null) {
                                    objG = null;
                                }
                                if (objG != null) {
                                    z5 = z2;
                                } else {
                                    z5 = false;
                                }
                                b1dVarE0 = leg.e0(rr9Var2, z5, false);
                            }
                            p26Var3.C(b0(b1dVarE0));
                            size2 = listI.size() - 1;
                            while (-1 < size2) {
                                if (!((Boolean) gt5Var2.j(listI.get(size2))).booleanValue()) {
                                    H(gt5Var2, new p26((byte) 23), p26Var3, a3aVar, d8eVar3, (d8e) listI.get(size2), z3);
                                }
                                size2--;
                                d8eVar3 = d8eVar;
                            }
                        } else {
                            size = listI.size() - 1;
                            while (-1 < size) {
                                if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                                    J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                                }
                                size--;
                                gt5Var2 = gt5Var;
                            }
                        }
                    } else {
                        size = listI.size() - 1;
                        while (-1 < size) {
                            if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                                J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                            }
                            size--;
                            gt5Var2 = gt5Var;
                        }
                    }
                    if (O(d8eVar2)) {
                        region2.op(w47VarB0.a, w47VarB0.b, w47VarB0.c, w47VarB0.d, Region.Op.DIFFERENCE);
                    }
                }
                z2 = true;
                z3 = z2;
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (d8eVar2.n()) {
                        I(a3aVar, d8eVar, d8eVar2, z);
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds5 = region.getBounds();
                            a3aVar.j(i3, new ti(d8eVar2, new w47(bounds5.left, bounds5.top, bounds5.right, bounds5.bottom), z3));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds6 = region.getBounds();
                a3aVar.j(i3, new ti(d8eVar2, new w47(bounds6.left, bounds6.top, bounds6.right, bounds6.bottom), z3));
                listI = d8eVar2.i((4 & 1) != 0 ? !d8eVar2.b : false, (4 & 2) == 0);
                if (w7eVar.u) {
                    d8eVarL = d8eVar2.l();
                    while (true) {
                        if (d8eVarL == null) {
                            d8eVarL = null;
                            break;
                        }
                        y3aVar = d8eVarL.d.q;
                        if (y3aVar.c(i8e.x)) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        d8eVarL = d8eVarL.l();
                    }
                    if (d8eVarL == null) {
                        z4 = false;
                    } else {
                        gcaVarD = d8eVar2.d();
                        if (gcaVarD == null) {
                            gcaVarD = null;
                        } else {
                            if (!gcaVarD.q1().F) {
                                gcaVarD = null;
                            }
                            if (gcaVarD == null) {
                                gcaVarD = null;
                            }
                        }
                        gcaVarD2 = d8eVarL.d();
                        if (gcaVarD2 == null) {
                            gcaVarD2 = null;
                        } else {
                            if (!gcaVarD2.q1().F) {
                                gcaVarD2 = null;
                            }
                            if (gcaVarD2 == null) {
                                gcaVarD2 = null;
                            }
                        }
                        if (gcaVarD != null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        p26Var3 = new p26((byte) 23);
                        pz3VarF = d8eVar2.f();
                        if (pz3VarF == null) {
                            b27 b27Var3 = (b27) ci7Var2.Y.d;
                            b1dVarE0 = i53.t(b27Var3).W(b27Var3, false);
                        } else {
                            rr9 rr9Var3 = ((rr9) pz3VarF).q;
                            objG = w7eVar.q.g(u7e.b);
                            if (objG == null) {
                                objG = null;
                            }
                            if (objG != null) {
                                z5 = z2;
                            } else {
                                z5 = false;
                            }
                            b1dVarE0 = leg.e0(rr9Var3, z5, false);
                        }
                        p26Var3.C(b0(b1dVarE0));
                        size2 = listI.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) gt5Var2.j(listI.get(size2))).booleanValue()) {
                                H(gt5Var2, new p26((byte) 23), p26Var3, a3aVar, d8eVar3, (d8e) listI.get(size2), z3);
                            }
                            size2--;
                            d8eVar3 = d8eVar;
                        }
                    } else {
                        size = listI.size() - 1;
                        while (-1 < size) {
                            if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                                J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                            }
                            size--;
                            gt5Var2 = gt5Var;
                        }
                    }
                } else {
                    size = listI.size() - 1;
                    while (-1 < size) {
                        if (!((Boolean) gt5Var2.j(listI.get(size))).booleanValue()) {
                            J(gt5Var2, p26Var, p26Var2, a3aVar, d8eVar, (d8e) listI.get(size), z3);
                        }
                        size--;
                        gt5Var2 = gt5Var;
                    }
                }
                if (O(d8eVar2)) {
                    region2.op(w47VarB0.a, w47VarB0.b, w47VarB0.c, w47VarB0.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final jw6 K() {
        jw6 jw6Var = p;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(14.0f, 2.0f, 6.0f, 2.0f);
        q6bVarE.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVarE.h(4.0f, 20.0f);
        q6bVarE.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        q6bVarE.h(18.0f, 22.0f);
        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarE.h(20.0f, 8.0f);
        q6bVarE.i(-6.0f, -6.0f);
        q6bVarE.c();
        q6bVarE.j(16.0f, 18.0f);
        q6bVarE.h(8.0f, 18.0f);
        q6bVarE.o(-2.0f);
        q6bVarE.g(8.0f);
        q6bVarE.o(2.0f);
        q6bVarE.c();
        q6bVarE.j(16.0f, 14.0f);
        q6bVarE.h(8.0f, 14.0f);
        q6bVarE.o(-2.0f);
        q6bVarE.g(8.0f);
        q6bVarE.o(2.0f);
        q6bVarE.c();
        q6bVarE.j(13.0f, 9.0f);
        q6bVarE.h(13.0f, 3.5f);
        cg5.x(q6bVarE, 18.5f, 9.0f, 13.0f, 9.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        p = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 L() {
        jw6 jw6Var = q;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(11.99f, 2.0f);
        q6bVarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        q6bVarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        q6bVarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 20.0f);
        q6bVarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        q6bVarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        q6bVarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        q6bVarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        lra.y(q6bVarI, 12.5f, 7.0f, 11.0f, 7.0f);
        q6bVarI.o(6.0f);
        q6bVarI.i(5.25f, 3.15f);
        tb2.B(q6bVarI, 0.75f, -1.23f, -4.5f, -2.67f);
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        q = jw6VarB;
        return jw6VarB;
    }

    public static final float[] M(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static final boolean N(d8e d8eVar) {
        gca gcaVarD = d8eVar.d();
        y3a y3aVar = d8eVar.d.q;
        return (gcaVarD != null ? gcaVarD.z1() : false) || y3aVar.c(i8e.q) || y3aVar.c(i8e.p);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[LOOP:0: B:9:0x0020->B:21:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ba A[LOOP:2: B:24:0x006a->B:53:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x005c A[EDGE_INSN: B:64:0x005c->B:22:0x005c BREAK  A[LOOP:0: B:9:0x0020->B:21:0x0059], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[EDGE_INSN: B:70:0x00bd->B:54:0x00bd BREAK  A[LOOP:2: B:24:0x006a->B:53:0x00ba], SYNTHETIC] */
    public static final boolean O(d8e d8eVar) {
        if (!N(d8eVar)) {
            w7e w7eVar = d8eVar.d;
            if (!w7eVar.u) {
                y3a y3aVar = w7eVar.q;
                Object[] objArr = y3aVar.b;
                Object[] objArr2 = y3aVar.c;
                long[] jArr = y3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr[i5];
                                    Object obj2 = objArr2[i5];
                                    if (((k8e) obj).c) {
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                            if (i2 != length) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
                rr9 rr9Var = (rr9) d8eVar.c.Y.g;
                pz3 pz3Var = null;
                if ((rr9Var.v & 8) != 0) {
                    loop2: while (rr9Var != null) {
                        if ((rr9Var.u & 8) == 0) {
                            if ((rr9Var.v & 8) != 0) {
                                break;
                                break;
                            }
                            rr9Var = rr9Var.x;
                        } else {
                            rr9 rr9VarK = rr9Var;
                            h4a h4aVar = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof b8e) {
                                    pz3Var = rr9VarK;
                                    break loop2;
                                }
                                if ((rr9VarK.u & 8) != 0 && (rr9VarK instanceof sz3)) {
                                    int i6 = 0;
                                    for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                        if ((rr9Var2.u & 8) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                rr9VarK = rr9Var2;
                                            } else {
                                                if (h4aVar == null) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar.b(rr9Var2);
                                            }
                                        }
                                    }
                                    if (i6 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar);
                            }
                            if ((rr9Var.v & 8) != 0) {
                                break;
                            }
                            rr9Var = rr9Var.x;
                        }
                    }
                }
                pz3 pz3Var2 = (b8e) pz3Var;
                if (pz3Var2 != null) {
                    for (rr9 rr9Var3 = ((rr9) pz3Var2).q; rr9Var3 != null && (rr9Var3.v & 8) != 0; rr9Var3 = rr9Var3.x) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean P(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static boolean Q(p6b p6bVar) {
        return !edg.w0(p6bVar.b(), ".class", true);
    }

    public static final int R(m58 m58Var) {
        int iOrdinal = m58Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.list_privacy_private;
        }
        if (iOrdinal == 1) {
            return R.string.list_privacy_link;
        }
        if (iOrdinal == 2) {
            return R.string.list_privacy_friends;
        }
        if (iOrdinal == 3) {
            return R.string.list_privacy_public;
        }
        qp3.c();
        return 0;
    }

    public static final boolean S(da6 da6Var, w96 w96Var) {
        w96Var.getClass();
        if (da6Var.equals(ba6.a)) {
            return true;
        }
        ca6 ca6Var = ca6.a;
        if (da6Var.equals(ca6Var)) {
            return true;
        }
        if (da6Var instanceof dd5) {
            return S(ca6Var, w96Var) && ((Boolean) ((dd5) da6Var).a.j(w96Var)).booleanValue();
        }
        qp3.c();
        return false;
    }

    public static final float[] T(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] U(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static void V(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static void W(int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        if (!z) {
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i2 < length) {
                int i5 = iArr[i2];
                iArr2[i3] = i4;
                i4 += i5;
                i2++;
                i3++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i6 = iArr[length2];
            iArr2[length2] = i2;
            i2 += i6;
        }
    }

    public static void X(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        int i6 = i2 - i4;
        if (!z) {
            int length = iArr.length;
            int i7 = 0;
            while (i3 < length) {
                int i8 = iArr[i3];
                iArr2[i7] = i6;
                i6 += i8;
                i3++;
                i7++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i9 = iArr[length2];
            iArr2[length2] = i6;
            i6 += i9;
        }
    }

    public static void Y(int i2, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length != 0) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 : iArr) {
                i4 += i5;
            }
            float fMax = (i2 - i4) / Math.max(iArr.length - 1, 1);
            float f2 = (z && iArr.length == 1) ? fMax : 0.0f;
            if (z) {
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i6 = iArr[length];
                    iArr2[length] = Math.round(f2);
                    f2 += i6 + fMax;
                }
                return;
            }
            int length2 = iArr.length;
            int i7 = 0;
            while (i3 < length2) {
                int i8 = iArr[i3];
                iArr2[i7] = Math.round(f2);
                f2 += i8 + fMax;
                i3++;
                i7++;
            }
        }
    }

    public static void Z(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public static final void a(s58 s58Var, t58 t58Var, boolean z, boolean z2, boolean z3, boolean z4, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, uu5 uu5Var, int i2) {
        uu5Var.k0(1728266509);
        int i3 = i2 | (uu5Var.e(s58Var.ordinal()) ? 4 : 2) | (uu5Var.e(t58Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(gt5Var3) ? 67108864 : 33554432) | (uu5Var.i(gt5Var4) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            in4.c(384, ul8.N(-6984787, new ob((Object) s58Var, (Object) gt5Var, z4, (Object) t58Var, (Object) gt5Var2, (byte) 7), uu5Var), uu5Var, null, ual.d0(R.string.list_sort_by, uu5Var));
            if (z3) {
                uu5Var.i0(-1279349130);
                in4.h(ual.d0(R.string.list_display_numbers, uu5Var), z, gt5Var3, null, ual.d0(R.string.list_display_numbers_desc, uu5Var), z4, uu5Var, ((i3 >> 3) & 112) | ((i3 >> 18) & 896) | (i3 & 458752));
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1279067371);
                uu5Var.r(false);
            }
            in4.h(ual.d0(R.string.list_allow_comments, uu5Var), z2, gt5Var4, null, ual.d0(R.string.list_allow_comments_desc, uu5Var), z4, uu5Var, ((i3 >> 6) & 112) | ((i3 >> 21) & 896) | (i3 & 458752));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r1h(s58Var, t58Var, z, z2, z3, z4, gt5Var, gt5Var2, gt5Var3, gt5Var4, i2, (byte) 2);
        }
    }

    public static p6b a0(p6b p6bVar, p6b p6bVar2) {
        p6bVar.getClass();
        String strS = p6bVar2.q.s();
        p6b p6bVar3 = dbd.x;
        String strReplace = xcg.f1(p6bVar.q.s(), strS).replace('\\', '/');
        strReplace.getClass();
        return p6bVar3.e(strReplace);
    }

    public static final void b(final boolean z, final boolean z2, za8 za8Var, final boolean z3, final boolean z4, final boolean z5, final boolean z6, x68 x68Var, m58 m58Var, xqe xqeVar, final et5 et5Var, final gt5 gt5Var, gt5 gt5Var2, sr9 sr9Var, uu5 uu5Var, final int i2, final int i3, final int i4) {
        za8 za8Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        final x68 x68Var2;
        final m58 m58Var2;
        final xqe xqeVar2;
        final gt5 gt5Var3;
        final sr9 sr9Var2;
        final za8 za8Var3;
        ut5 ut5Var;
        f0d f0dVar;
        final x68 x68Var3;
        gt5 gt5Var4;
        final sr9 sr9Var3;
        final gt5 gt5Var5;
        int i9;
        final za8 za8Var4;
        uu5 uu5Var2;
        final m58 m58Var3;
        final xqe xqeVar3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1848498601);
        int i10 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16);
        int i11 = i4 & 4;
        if (i11 != 0) {
            i5 = i10 | 384;
            za8Var2 = za8Var;
        } else {
            za8Var2 = za8Var;
            i5 = i10 | (uu5Var.i(za8Var2) ? 256 : 128);
        }
        int i12 = i5 | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.h(z4) ? 16384 : 8192) | (uu5Var.h(z5) ? 131072 : 65536) | (uu5Var.h(z6) ? 1048576 : 524288);
        int i13 = i4 & 128;
        if (i13 != 0) {
            i6 = i12 | 12582912;
        } else {
            i6 = i12 | (uu5Var.e(x68Var == null ? -1 : x68Var.ordinal()) ? 8388608 : 4194304);
        }
        int i14 = i4 & 256;
        if (i14 != 0) {
            i7 = i6 | 100663296;
        } else {
            i7 = i6 | (uu5Var.e(m58Var != null ? m58Var.ordinal() : -1) ? 67108864 : 33554432);
        }
        int i15 = i7 | 268435456;
        int i16 = i3 | (uu5Var.i(et5Var) ? 4 : 2);
        if ((i3 & 48) == 0) {
            i16 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i17 = i4 & 4096;
        if (i17 != 0) {
            i8 = i16 | 384;
        } else {
            i8 = i16 | (uu5Var.i(gt5Var2) ? 256 : 128);
        }
        int i18 = i8 | 3072;
        if (uu5Var.Y(i15 & 1, ((i15 & 306783379) == 306783378 && (i18 & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            int i19 = i2 & 1;
            m58 m58Var4 = m58.t;
            jy1 jy1Var = a13.a;
            if (i19 == 0 || uu5Var.D()) {
                if (i11 != 0) {
                    za8Var2 = null;
                }
                x68Var3 = i13 != 0 ? null : x68Var;
                m58 m58Var5 = i14 != 0 ? m58Var4 : m58Var;
                xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
                int i20 = i15 & (-1879048193);
                if (i17 != 0) {
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new v52((byte) 24);
                        uu5Var.t0(objT);
                    }
                    gt5Var4 = (gt5) objT;
                } else {
                    xqeVarJ = xqeVarJ;
                    gt5Var4 = gt5Var2;
                }
                sr9Var3 = pr9.q;
                gt5Var5 = gt5Var4;
                i9 = i20;
                za8Var4 = za8Var2;
                uu5Var2 = uu5Var;
                m58Var3 = m58Var5;
                xqeVar3 = xqeVarJ;
            } else {
                uu5Var.b0();
                x68Var3 = x68Var;
                m58Var3 = m58Var;
                xqeVar3 = xqeVar;
                sr9Var3 = sr9Var;
                i9 = i15 & (-1879048193);
                za8Var4 = za8Var2;
                uu5Var2 = uu5Var;
                gt5Var5 = gt5Var2;
            }
            uu5Var2.s();
            if (z) {
                x68 x68Var4 = x68Var3;
                m58 m58Var6 = m58Var3;
                xqe xqeVar4 = xqeVar3;
                final gt5 gt5Var6 = gt5Var5;
                sr9 sr9Var4 = sr9Var3;
                za8 za8Var5 = za8Var4;
                int i21 = i9;
                final boolean z7 = za8Var5 != null;
                boolean zG = uu5Var2.g(za8Var5);
                Object objT2 = uu5Var2.T();
                String str6 = "";
                if (zG || objT2 == jy1Var) {
                    if (za8Var5 == null || (str = za8Var5.e) == null) {
                        str = "";
                    }
                    objT2 = tl8.B(str);
                    uu5Var2.t0(objT2);
                }
                final e4a e4aVar = (e4a) objT2;
                boolean zG2 = uu5Var2.g(za8Var5);
                Object objT3 = uu5Var2.T();
                if (zG2 || objT3 == jy1Var) {
                    if (za8Var5 != null && (str2 = za8Var5.f) != null) {
                        str6 = str2;
                    }
                    objT3 = tl8.B(str6);
                    uu5Var2.t0(objT3);
                }
                final e4a e4aVar2 = (e4a) objT3;
                boolean zG3 = uu5Var2.g(za8Var5);
                Object objT4 = uu5Var2.T();
                if (zG3 || objT4 == jy1Var) {
                    objT4 = tl8.B(jz1.r((za8Var5 == null || (str3 = za8Var5.g) == null) ? m58Var6 : jz1.W(str3), z3, z4));
                    uu5Var2.t0(objT4);
                }
                final e4a e4aVar3 = (e4a) objT4;
                boolean zG4 = uu5Var2.g(za8Var5) | ((i21 & 29360128) == 8388608);
                Object objT5 = uu5Var2.T();
                if (zG4 || objT5 == jy1Var) {
                    objT5 = tl8.B(x68Var4);
                    uu5Var2.t0(objT5);
                }
                final e4a e4aVar4 = (e4a) objT5;
                boolean zG5 = uu5Var2.g(za8Var5);
                Object objT6 = uu5Var2.T();
                if (zG5 || objT6 == jy1Var) {
                    objT6 = tl8.B(Boolean.valueOf(za8Var5 != null ? za8Var5.h : false));
                    uu5Var2.t0(objT6);
                }
                final e4a e4aVar5 = (e4a) objT6;
                boolean zG6 = uu5Var2.g(za8Var5);
                Object objT7 = uu5Var2.T();
                if (zG6 || objT7 == jy1Var) {
                    objT7 = tl8.B(Boolean.valueOf(za8Var5 != null ? za8Var5.i : true));
                    uu5Var2.t0(objT7);
                }
                final e4a e4aVar6 = (e4a) objT7;
                boolean zG7 = uu5Var2.g(za8Var5);
                Object objT8 = uu5Var2.T();
                s58 s58Var = s58.t;
                if (zG7 || objT8 == jy1Var) {
                    objT8 = tl8.B((za8Var5 == null || (str4 = za8Var5.j) == null) ? s58Var : jz1.X(str4));
                    uu5Var2.t0(objT8);
                }
                final e4a e4aVar7 = (e4a) objT8;
                boolean zG8 = uu5Var2.g(za8Var5);
                Object objT9 = uu5Var2.T();
                t58 t58Var = t58.t;
                if (zG8 || objT9 == jy1Var) {
                    objT9 = tl8.B((za8Var5 == null || (str5 = za8Var5.k) == null) ? t58Var : jz1.Y(str5));
                    uu5Var2.t0(objT9);
                }
                final e4a e4aVar8 = (e4a) objT9;
                boolean zG9 = uu5Var2.g(za8Var5);
                Object objT10 = uu5Var2.T();
                ym4 ym4Var = ym4.t;
                if (zG9 || objT10 == jy1Var) {
                    m58 m58Var7 = (m58) e4aVar3.getValue();
                    objT10 = tl8.B(((m58Var7 == m58Var4 || m58Var7 == m58.w) && (((s58) e4aVar7.getValue()) == s58Var && ((t58) e4aVar8.getValue()) == t58Var) && !((Boolean) e4aVar5.getValue()).booleanValue() && ((Boolean) e4aVar6.getValue()).booleanValue()) ? ym4.q : ym4Var);
                    uu5Var2.t0(objT10);
                }
                e4a e4aVar9 = (e4a) objT10;
                boolean z8 = ((ym4) e4aVar9.getValue()) == ym4Var && z3;
                boolean z9 = ((i21 & 112) == 32) | ((i18 & 14) == 4);
                Object objT11 = uu5Var2.T();
                if (z9 || objT11 == jy1Var) {
                    objT11 = new k20((byte) 5, et5Var, z2);
                    uu5Var2.t0(objT11);
                }
                et5 et5Var2 = (et5) objT11;
                cz2 cz2VarN = ul8.N(-1322539587, new wt2(z7, e4aVar9, z3), uu5Var2);
                cz2 cz2VarN2 = ul8.N(23214620, new ut5() { // from class: qg3
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        int i22;
                        uu5 uu5Var3 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            boolean z10 = z2;
                            final boolean z11 = z7;
                            if (z10) {
                                i22 = z11 ? R.string.saving : R.string.creating;
                            } else {
                                i22 = z11 ? R.string.save_changes : R.string.create_list;
                            }
                            String strD0 = ual.d0(i22, uu5Var3);
                            final e4a e4aVar10 = e4aVar;
                            boolean z12 = !xcg.X0((String) e4aVar10.getValue());
                            boolean zG10 = uu5Var3.g(e4aVar10);
                            final e4a e4aVar11 = e4aVar2;
                            boolean zG11 = zG10 | uu5Var3.g(e4aVar11);
                            final e4a e4aVar12 = e4aVar3;
                            boolean zG12 = zG11 | uu5Var3.g(e4aVar12);
                            final e4a e4aVar13 = e4aVar5;
                            boolean zG13 = zG12 | uu5Var3.g(e4aVar13);
                            final e4a e4aVar14 = e4aVar6;
                            boolean zG14 = zG13 | uu5Var3.g(e4aVar14);
                            final e4a e4aVar15 = e4aVar7;
                            boolean zG15 = zG14 | uu5Var3.g(e4aVar15);
                            final e4a e4aVar16 = e4aVar8;
                            boolean zG16 = zG15 | uu5Var3.g(e4aVar16);
                            final e4a e4aVar17 = e4aVar4;
                            boolean zG17 = zG16 | uu5Var3.g(e4aVar17) | uu5Var3.h(z11);
                            final gt5 gt5Var7 = gt5Var6;
                            boolean zG18 = zG17 | uu5Var3.g(gt5Var7);
                            final gt5 gt5Var8 = gt5Var;
                            boolean zG19 = zG18 | uu5Var3.g(gt5Var8);
                            Object objT12 = uu5Var3.T();
                            if (zG19 || objT12 == a13.a) {
                                et5 et5Var3 = new et5() { // from class: ng3
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        String string = xcg.y1((String) e4aVar10.getValue()).toString();
                                        String string2 = xcg.y1((String) e4aVar11.getValue()).toString();
                                        if (string2.length() <= 0) {
                                            string2 = null;
                                        }
                                        m58 m58Var8 = (m58) e4aVar12.getValue();
                                        boolean zBooleanValue = ((Boolean) e4aVar13.getValue()).booleanValue();
                                        boolean zBooleanValue2 = ((Boolean) e4aVar14.getValue()).booleanValue();
                                        s58 s58Var2 = (s58) e4aVar15.getValue();
                                        t58 t58Var2 = (t58) e4aVar16.getValue();
                                        x68 x68Var5 = (x68) e4aVar17.getValue();
                                        boolean z13 = z11;
                                        (z13 ? gt5Var7 : gt5Var8).j(new jg3(string, string2, m58Var8, zBooleanValue, zBooleanValue2, s58Var2, t58Var2, !z13 ? x68Var5 : null));
                                        return woi.a;
                                    }
                                };
                                uu5Var3.t0(et5Var3);
                                objT12 = et5Var3;
                            }
                            in4.d(0, 16, (et5) objT12, uu5Var3, null, strD0, z12, z10);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var2);
                final boolean z10 = z7;
                final boolean z11 = z8;
                in4.f(et5Var2, cz2VarN, cz2VarN2, sr9Var4, xqeVar4, ul8.N(-60510807, new vt5() { // from class: rg3
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        uu5 uu5Var3 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((do2) obj).getClass();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            e4a e4aVar10 = e4aVar;
                            String str7 = (String) e4aVar10.getValue();
                            boolean zG10 = uu5Var3.g(e4aVar10);
                            Object objT12 = uu5Var3.T();
                            jy1 jy1Var2 = a13.a;
                            if (zG10 || objT12 == jy1Var2) {
                                objT12 = new d6(e4aVar10, (byte) 25);
                                uu5Var3.t0(objT12);
                            }
                            gt5 gt5Var7 = (gt5) objT12;
                            String strD0 = ual.d0(R.string.list_name_placeholder, uu5Var3);
                            boolean z12 = z2;
                            boolean z13 = !z12;
                            in4.i(str7, gt5Var7, strD0, null, false, 0, 0, z13, null, null, uu5Var3, 0, 888);
                            if (z6) {
                                uu5Var3.i0(1209067960);
                                e4a e4aVar11 = e4aVar2;
                                String str8 = (String) e4aVar11.getValue();
                                boolean zG11 = uu5Var3.g(e4aVar11);
                                Object objT13 = uu5Var3.T();
                                if (zG11 || objT13 == jy1Var2) {
                                    objT13 = new d6(e4aVar11, (byte) 26);
                                    uu5Var3.t0(objT13);
                                }
                                in4.i(str8, (gt5) objT13, ual.d0(R.string.list_description, uu5Var3), null, false, 3, 0, z13, null, null, uu5Var3, 221184, 840);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1209376441);
                                uu5Var3.r(false);
                            }
                            e4a e4aVar12 = e4aVar4;
                            x68 x68Var5 = (x68) e4aVar12.getValue();
                            if (z10 || x68Var5 == null) {
                                uu5Var3.i0(1210444825);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1209488630);
                                in4.c(384, ul8.N(-39452553, new kd0((Object) x68Var5, (Object) e4aVar12, z12, (byte) 4), uu5Var3), uu5Var3, null, ual.d0(R.string.info_type, uu5Var3));
                                uu5Var3.r(false);
                            }
                            e4a e4aVar13 = e4aVar3;
                            m58 m58Var8 = (m58) e4aVar13.getValue();
                            boolean z14 = z4;
                            boolean z15 = z3;
                            boolean z16 = z14 && !z15;
                            boolean zG12 = uu5Var3.g(e4aVar13);
                            Object objT14 = uu5Var3.T();
                            if (zG12 || objT14 == jy1Var2) {
                                objT14 = new d6(e4aVar13, (byte) 17);
                                uu5Var3.t0(objT14);
                            }
                            boolean z17 = z11;
                            jn4.o(m58Var8, z17, z16, z14, z13, (gt5) objT14, uu5Var3, 0);
                            boolean z18 = z13;
                            boolean z19 = z5;
                            e4a e4aVar14 = e4aVar5;
                            if (!z19 || z15) {
                                uu5Var3.i0(1211310841);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1210992440);
                                String strD1 = ual.d0(R.string.list_display_numbers, uu5Var3);
                                String strD2 = ual.d0(R.string.list_display_numbers_desc, uu5Var3);
                                boolean zBooleanValue = ((Boolean) e4aVar14.getValue()).booleanValue();
                                boolean zG13 = uu5Var3.g(e4aVar14);
                                Object objT15 = uu5Var3.T();
                                if (zG13 || objT15 == jy1Var2) {
                                    objT15 = new d6(e4aVar14, (byte) 18);
                                    uu5Var3.t0(objT15);
                                }
                                in4.h(strD1, zBooleanValue, (gt5) objT15, null, strD2, z18, uu5Var3, 0);
                                z18 = z18;
                                uu5Var3.r(false);
                            }
                            if (z17) {
                                uu5Var3.i0(1211350986);
                                e4a e4aVar15 = e4aVar7;
                                s58 s58Var2 = (s58) e4aVar15.getValue();
                                e4a e4aVar16 = e4aVar8;
                                t58 t58Var2 = (t58) e4aVar16.getValue();
                                boolean zBooleanValue2 = ((Boolean) e4aVar14.getValue()).booleanValue();
                                e4a e4aVar17 = e4aVar6;
                                boolean zBooleanValue3 = ((Boolean) e4aVar17.getValue()).booleanValue();
                                boolean zG14 = uu5Var3.g(e4aVar15);
                                Object objT16 = uu5Var3.T();
                                if (zG14 || objT16 == jy1Var2) {
                                    objT16 = new d6(e4aVar15, (byte) 19);
                                    uu5Var3.t0(objT16);
                                }
                                gt5 gt5Var8 = (gt5) objT16;
                                boolean zG15 = uu5Var3.g(e4aVar16);
                                Object objT17 = uu5Var3.T();
                                if (zG15 || objT17 == jy1Var2) {
                                    objT17 = new d6(e4aVar16, (byte) 20);
                                    uu5Var3.t0(objT17);
                                }
                                gt5 gt5Var9 = (gt5) objT17;
                                boolean zG16 = uu5Var3.g(e4aVar14);
                                Object objT18 = uu5Var3.T();
                                if (zG16 || objT18 == jy1Var2) {
                                    objT18 = new d6(e4aVar14, (byte) 21);
                                    uu5Var3.t0(objT18);
                                }
                                gt5 gt5Var10 = (gt5) objT18;
                                boolean zG17 = uu5Var3.g(e4aVar17);
                                Object objT19 = uu5Var3.T();
                                if (zG17 || objT19 == jy1Var2) {
                                    objT19 = new d6(e4aVar17, (byte) 22);
                                    uu5Var3.t0(objT19);
                                }
                                jn4.a(s58Var2, t58Var2, zBooleanValue2, zBooleanValue3, z19, z18, gt5Var8, gt5Var9, gt5Var10, (gt5) objT19, uu5Var3, 0);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1211857433);
                                uu5Var3.r(false);
                            }
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 200112, 0);
                sr9Var2 = sr9Var4;
                xqeVar2 = xqeVar4;
                m58Var2 = m58Var6;
                za8Var3 = za8Var5;
                x68Var2 = x68Var4;
                gt5Var3 = gt5Var6;
            } else {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(z, z2, za8Var4, z3, z4, z5, z6, x68Var3, m58Var3, xqeVar3, et5Var, gt5Var, gt5Var5, sr9Var3, i2, i3, i4, b2) { // from class: pg3
                    public final /* synthetic */ x68 A;
                    public final /* synthetic */ m58 B;
                    public final /* synthetic */ xqe C;
                    public final /* synthetic */ et5 D;
                    public final /* synthetic */ gt5 E;
                    public final /* synthetic */ gt5 F;
                    public final /* synthetic */ sr9 G;
                    public final /* synthetic */ byte H;
                    public final /* synthetic */ short I;
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ boolean t;
                    public final /* synthetic */ boolean u;
                    public final /* synthetic */ za8 v;
                    public final /* synthetic */ boolean w;
                    public final /* synthetic */ boolean x;
                    public final /* synthetic */ boolean y;
                    public final /* synthetic */ boolean z;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b2;
                        this.H = i3;
                        this.I = i4;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        byte b4 = this.H;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                int iK2 = nal.K(b4);
                                jn4.b(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, (uu5) obj, iK, iK2, this.I);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(1);
                                int iK4 = nal.K(b4);
                                jn4.b(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, (uu5) obj, iK3, iK4, this.I);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVar = f0dVarW;
            }
            f0dVar.d = ut5Var;
        }
        uu5Var.b0();
        x68Var2 = x68Var;
        m58Var2 = m58Var;
        xqeVar2 = xqeVar;
        gt5Var3 = gt5Var2;
        sr9Var2 = sr9Var;
        za8Var3 = za8Var2;
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            ut5Var = new ut5(z, z2, za8Var3, z3, z4, z5, z6, x68Var2, m58Var2, xqeVar2, et5Var, gt5Var, gt5Var3, sr9Var2, i2, i3, i4, b3) { // from class: pg3
                public final /* synthetic */ x68 A;
                public final /* synthetic */ m58 B;
                public final /* synthetic */ xqe C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ sr9 G;
                public final /* synthetic */ byte H;
                public final /* synthetic */ short I;
                public final /* synthetic */ byte q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ za8 v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = b3;
                    this.H = i3;
                    this.I = i4;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    byte b5 = this.H;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            int iK2 = nal.K(b5);
                            jn4.b(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, (uu5) obj, iK, iK2, this.I);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(1);
                            int iK4 = nal.K(b5);
                            jn4.b(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, (uu5) obj, iK3, iK4, this.I);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVar = f0dVarW2;
            f0dVar.d = ut5Var;
        }
    }

    public static final w47 b0(b1d b1dVar) {
        return new w47(Math.round(b1dVar.a), Math.round(b1dVar.b), Math.round(b1dVar.c), Math.round(b1dVar.d));
    }

    public static final void c(Object obj, gt5 gt5Var, uu5 uu5Var) {
        boolean zG = uu5Var.g(obj);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new id4(gt5Var);
            uu5Var.t0(objT);
        }
    }

    public static void c0(Context context) {
        mcb mcbVar = new mcb(TokenRefreshWorker.class, 12L, TimeUnit.HOURS);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        mcbVar.c.j = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(linkedHashSet));
        ncb ncbVar = (ncb) mcbVar.b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("token_refresh", x05.q, ncbVar);
    }

    public static final void d(Object obj, Object obj2, gt5 gt5Var, uu5 uu5Var) {
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new id4(gt5Var);
            uu5Var.t0(objT);
        }
    }

    public static final void d0(Matrix matrix, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[12];
        float f12 = fArr[13];
        float f13 = fArr[15];
        fArr[0] = f2;
        fArr[1] = f6;
        fArr[2] = f11;
        fArr[3] = f3;
        fArr[4] = f7;
        fArr[5] = f12;
        fArr[6] = f5;
        fArr[7] = f9;
        fArr[8] = f13;
        matrix.setValues(fArr);
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
        fArr[8] = f10;
    }

    public static final void e(Object obj, Object obj2, Object obj3, gt5 gt5Var, uu5 uu5Var) {
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2) | uu5Var.g(obj3);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new id4(gt5Var);
            uu5Var.t0(objT);
        }
    }

    public static final void e0(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static final void f(Object obj, Object obj2, Object obj3, Object obj4, gt5 gt5Var, uu5 uu5Var) {
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2) | uu5Var.g(obj3) | uu5Var.g(obj4);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new id4(gt5Var);
            uu5Var.t0(objT);
        }
    }

    public static final Object f0(bpd bpdVar, boolean z, Object obj, ut5 ut5Var) {
        Object vv2Var;
        Object objH0;
        try {
            if (ut5Var == null) {
                vv2Var = ayc.q0(ut5Var, obj, bpdVar);
            } else {
                bki.h(2, ut5Var);
                vv2Var = ut5Var.p(obj, bpdVar);
            }
        } catch (mc4 e2) {
            Throwable th = e2.q;
            bpdVar.g0(new vv2(th, false));
            throw th;
        } catch (Throwable th2) {
            vv2Var = new vv2(th2, false);
        }
        jc3 jc3Var = jc3.q;
        if (vv2Var == jc3Var || (objH0 = bpdVar.h0(vv2Var)) == ea7.b) {
            return jc3Var;
        }
        bpdVar.v0();
        if (!(objH0 instanceof vv2)) {
            return ea7.a(objH0);
        }
        if (!z) {
            Throwable th3 = ((vv2) objH0).a;
            if ((th3 instanceof lbh) && ((lbh) th3).q == bpdVar) {
                if (vv2Var instanceof vv2) {
                    throw ((vv2) vv2Var).a;
                }
                return vv2Var;
            }
        }
        throw ((vv2) objH0).a;
    }

    public static final w47 g(long j2, long j3) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return new w47(i2, i3, ((int) (j3 >> 32)) + i2, ((int) (j3 & 4294967295L)) + i3);
    }

    public static String g0(char c2, Locale locale) {
        locale.getClass();
        String strValueOf = String.valueOf(c2);
        strValueOf.getClass();
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            String strValueOf2 = String.valueOf(c2);
            strValueOf2.getClass();
            String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            if (upperCase.equals(upperCase2)) {
                return String.valueOf(Character.toTitleCase(c2));
            }
        } else if (c2 != 329) {
            char cCharAt = upperCase.charAt(0);
            String lowerCase = upperCase.substring(1).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return cCharAt + lowerCase;
        }
        return upperCase;
    }

    public static final void h(ut5 ut5Var, uu5 uu5Var, Object obj) {
        yb3 yb3Var = uu5Var.S;
        boolean zG = uu5Var.g(obj);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ng7(yb3Var, ut5Var);
            uu5Var.t0(objT);
        }
    }

    public static final tjc h0(ujc ujcVar) {
        vjc vjcVar;
        wjc wjcVar = ujcVar.q;
        wjcVar.getClass();
        switch (jy4.a[wjcVar.ordinal()]) {
            case 1:
                vjcVar = vjc.UnknownError;
                break;
            case 2:
                vjcVar = vjc.PurchaseCancelledError;
                break;
            case 3:
                vjcVar = vjc.StoreProblemError;
                break;
            case 4:
                vjcVar = vjc.PurchaseNotAllowedError;
                break;
            case 5:
                vjcVar = vjc.PurchaseInvalidError;
                break;
            case 6:
                vjcVar = vjc.ProductNotAvailableForPurchaseError;
                break;
            case 7:
                vjcVar = vjc.ProductAlreadyPurchasedError;
                break;
            case 8:
                vjcVar = vjc.ReceiptAlreadyInUseError;
                break;
            case 9:
                vjcVar = vjc.InvalidReceiptError;
                break;
            case 10:
                vjcVar = vjc.MissingReceiptFileError;
                break;
            case 11:
                vjcVar = vjc.NetworkError;
                break;
            case 12:
                vjcVar = vjc.InvalidCredentialsError;
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                vjcVar = vjc.UnexpectedBackendResponseError;
                break;
            case 14:
                vjcVar = vjc.InvalidAppUserIdError;
                break;
            case 15:
                vjcVar = vjc.OperationAlreadyInProgressError;
                break;
            case 16:
                vjcVar = vjc.UnknownBackendError;
                break;
            case 17:
                vjcVar = vjc.InvalidAppleSubscriptionKeyError;
                break;
            case 18:
                vjcVar = vjc.IneligibleError;
                break;
            case 19:
                vjcVar = vjc.InsufficientPermissionsError;
                break;
            case 20:
                vjcVar = vjc.PaymentPendingError;
                break;
            case 21:
                vjcVar = vjc.InvalidSubscriberAttributesError;
                break;
            case 22:
                vjcVar = vjc.LogOutWithAnonymousUserError;
                break;
            case 23:
                vjcVar = vjc.ConfigurationError;
                break;
            case 24:
                vjcVar = vjc.UnsupportedError;
                break;
            case 25:
                vjcVar = vjc.EmptySubscriberAttributesError;
                break;
            case 26:
                vjcVar = vjc.CustomerInfoError;
                break;
            case 27:
                vjcVar = vjc.SignatureVerificationError;
                break;
            case 28:
                vjcVar = vjc.TestStoreSimulatedPurchaseError;
                break;
            default:
                qp3.c();
                return null;
        }
        return new tjc(vjcVar, ujcVar.t);
    }

    public static final void i(Object obj, Object obj2, ut5 ut5Var, uu5 uu5Var) {
        yb3 yb3Var = uu5Var.S;
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ng7(yb3Var, ut5Var);
            uu5Var.t0(objT);
        }
    }

    public static final id5 i0(int i2, uu5 uu5Var) {
        it9 it9Var = ((pl8) uu5Var.k(sl8.a)).d;
        if (i2 == 0) {
            return it9Var.f();
        }
        if (i2 == 1) {
            return it9Var.c();
        }
        if (i2 == 2) {
            return it9Var.e();
        }
        if (i2 == 3) {
            return it9Var.d();
        }
        if (i2 == 4) {
            return it9Var.b();
        }
        return i2 == 5 ? it9Var.a() : it9Var.f();
    }

    public static final void j(Object obj, Object obj2, Object obj3, ut5 ut5Var, uu5 uu5Var) {
        yb3 yb3Var = uu5Var.S;
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2) | uu5Var.g(obj3);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ng7(yb3Var, ut5Var);
            uu5Var.t0(objT);
        }
    }

    public static void j0(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str.concat(" must not be null"));
    }

    public static final void k(Object obj, Object obj2, Object obj3, Object obj4, ut5 ut5Var, uu5 uu5Var) {
        yb3 yb3Var = uu5Var.S;
        boolean zG = uu5Var.g(obj) | uu5Var.g(obj2) | uu5Var.g(obj3) | uu5Var.g(obj4);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ng7(yb3Var, ut5Var);
            uu5Var.t0(objT);
        }
    }

    public static final void l(Object[] objArr, ut5 ut5Var, uu5 uu5Var) {
        yb3 yb3Var = uu5Var.S;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zE = uu5Var.e(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zE |= uu5Var.g(obj);
        }
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            uu5Var.t0(new ng7(yb3Var, ut5Var));
        }
    }

    public static final void m(final v56 v56Var, final sr9 sr9Var, final ml7 ml7Var, s1b s1bVar, final ge0 ge0Var, final de0 de0Var, vw3 vw3Var, boolean z, vu vuVar, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        final s1b s1bVar2;
        final vw3 vw3Var2;
        final boolean z2;
        final vu vuVar2;
        int i3;
        s1b s1bVar3;
        vu vuVarB;
        vw3 vw3Var3;
        uu5Var.k0(-2072102870);
        int i4 = i2 | (uu5Var.g(v56Var) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16) | (uu5Var.g(ml7Var) ? 256 : 128) | 27648 | (uu5Var.g(ge0Var) ? 131072 : 65536) | 373293056;
        boolean z3 = true;
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && ((uu5Var.i(gt5Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                s1b s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                ev3 ev3VarA = r2g.a(uu5Var);
                boolean zG = uu5Var.g(ev3VarA);
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                }
                vw3 vw3Var4 = (vw3) objT;
                i3 = i4 & (-1908408321);
                s1bVar3 = s1bVar4;
                vuVarB = dwa.b(uu5Var);
                vw3Var3 = vw3Var4;
            } else {
                uu5Var.b0();
                i3 = i4 & (-1908408321);
                s1bVar3 = s1bVar;
                vw3Var3 = vw3Var;
                z3 = z;
                vuVarB = vuVar;
            }
            uu5Var.s();
            n(v56Var, sr9Var, ml7Var, s1bVar3, ge0Var, de0Var, vw3Var3, z3, vuVarB, xg7.b0(ml7Var, uu5Var, ((i3 >> 6) & 14) | 48), gt5Var, uu5Var, i3 & 2147483646, 0);
            s1bVar2 = s1bVar3;
            vuVar2 = vuVarB;
            z2 = z3;
            vw3Var2 = vw3Var3;
        } else {
            uu5Var.b0();
            s1bVar2 = s1bVar;
            vw3Var2 = vw3Var;
            z2 = z;
            vuVar2 = vuVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(sr9Var, ml7Var, s1bVar2, ge0Var, de0Var, vw3Var2, z2, vuVar2, gt5Var, i2) { // from class: kk7
                public final /* synthetic */ vu A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ ml7 u;
                public final /* synthetic */ s1b v;
                public final /* synthetic */ ge0 w;
                public final /* synthetic */ de0 x;
                public final /* synthetic */ vw3 y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1572865);
                    jn4.m(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x011b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:107:0x0127  */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:159:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:163:0x020e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0214  */
    /* JADX WARN: Code duplicated, block: B:171:0x0226  */
    /* JADX WARN: Code duplicated, block: B:173:0x022c  */
    /* JADX WARN: Code duplicated, block: B:179:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x023f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0290  */
    /* JADX WARN: Code duplicated, block: B:185:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:99:0x010c  */
    public static final void n(final w56 w56Var, sr9 sr9Var, ml7 ml7Var, s1b s1bVar, final ge0 ge0Var, final de0 de0Var, vw3 vw3Var, boolean z, vu vuVar, ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        ml7 ml7Var2;
        int i5;
        s1b s1bVar2;
        int i6;
        int i7;
        vw3 vw3Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        final boolean z3;
        final vu vuVar2;
        final sr9 sr9Var3;
        final ml7 ml7Var3;
        final s1b s1bVar3;
        final vw3 vw3Var3;
        final ix3 ix3Var2;
        f0d f0dVarW;
        int i13;
        char c2;
        ml7 ml7VarA;
        s1b s1bVar4;
        boolean z4;
        vu vuVarB;
        boolean z5;
        int i14;
        vu vuVar3;
        s1b s1bVar5;
        ix3 ix3Var3;
        ev3 ev3VarA;
        boolean zG;
        Object objT;
        boolean z6;
        Object objT2;
        int i15;
        int i16;
        int i17;
        uu5Var.k0(-1784484862);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(w56Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i18 = i3 & 2;
        if (i18 == 0) {
            if ((i2 & 48) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i3 & 4) == 0) {
                    ml7Var2 = ml7Var;
                    int i19 = uu5Var.g(ml7Var2) ? 256 : 128;
                    i4 |= i19;
                } else {
                    ml7Var2 = ml7Var;
                }
                i4 |= i19;
            } else {
                ml7Var2 = ml7Var;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    if (uu5Var.h(false)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i2 & 196608) == 0) {
                    if (uu5Var.g(ge0Var)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i4 |= i17;
                }
                if ((i2 & 1572864) == 0) {
                    if (uu5Var.g(de0Var)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i4 |= i16;
                }
                if ((i2 & 12582912) == 0) {
                    if ((i3 & 128) == 0) {
                        vw3Var2 = vw3Var;
                        int i20 = uu5Var.g(vw3Var2) ? 8388608 : 4194304;
                        i4 |= i20;
                    } else {
                        vw3Var2 = vw3Var;
                    }
                    i4 |= i20;
                } else {
                    vw3Var2 = vw3Var;
                }
                i8 = i3 & 256;
                if (i8 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (uu5Var.h(z)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i2 & 805306368) == 0) {
                    if ((i3 & 512) == 0 || !uu5Var.g(vuVar)) {
                        i15 = 268435456;
                    } else {
                        i15 = 536870912;
                    }
                    i4 |= i15;
                }
                if ((i3 & 1024) == 0 || !uu5Var.g(ix3Var)) {
                    i10 = 2;
                } else {
                    i10 = 4;
                }
                if (uu5Var.i(gt5Var)) {
                    i11 = 32;
                } else {
                    i11 = 16;
                }
                i12 = i10 | i11;
                if ((i4 & 306783379) == 306783378 || (i12 & 19) != 18) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i4 & 1, z2)) {
                    uu5Var.d0();
                    i13 = i2 & 1;
                    Object obj = a13.a;
                    c2 = 3;
                    if (i13 != 0 || uu5Var.D()) {
                        if (i18 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if ((i3 & 4) != 0) {
                            ml7VarA = pl7.a(0, 3, uu5Var);
                            i4 &= -897;
                        } else {
                            ml7VarA = ml7Var2;
                        }
                        if (i5 != 0) {
                            s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if ((i3 & 128) != 0) {
                            ev3VarA = r2g.a(uu5Var);
                            zG = uu5Var.g(ev3VarA);
                            objT = uu5Var.T();
                            if (zG || objT == obj) {
                                objT = new vw3(ev3VarA);
                                uu5Var.t0(objT);
                            }
                            i4 &= -29360129;
                            vw3Var2 = (vw3) objT;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if ((i3 & 512) != 0) {
                            vuVarB = dwa.b(uu5Var);
                            i4 &= -1879048193;
                        } else {
                            vuVarB = vuVar;
                        }
                        if ((i3 & 1024) != 0) {
                            ix3 ix3VarB0 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                            i12 &= -15;
                            ml7 ml7Var4 = ml7VarA;
                            z5 = z4;
                            i14 = i4;
                            ml7Var3 = ml7Var4;
                            vuVar3 = vuVarB;
                            c2 = 3;
                            s1bVar5 = s1bVar4;
                            ix3Var3 = ix3VarB0;
                        } else {
                            ml7 ml7Var5 = ml7VarA;
                            z5 = z4;
                            i14 = i4;
                            ml7Var3 = ml7Var5;
                            vuVar3 = vuVarB;
                            s1bVar5 = s1bVar4;
                        }
                        uu5Var.s();
                        int i21 = (i14 & 14) | ((i14 >> 15) & 112);
                        z6 = ((((i21 & 14) ^ 6) <= 4 && uu5Var.g(w56Var)) || (i21 & 6) == 4) | ((((i21 & 112) ^ 48) <= 32 && uu5Var.g(de0Var)) || (i21 & 48) == 32);
                        objT2 = uu5Var.T();
                        if (z6 || objT2 == obj) {
                            objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                            uu5Var.t0(objT2);
                        }
                        int i22 = i14 >> 3;
                        int i23 = (i22 & 14) | 196608 | (i22 & 112) | (i14 & 7168) | (57344 & i14) | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024) | ((i14 << 12) & 1879048192);
                        int i24 = i12 << 3;
                        int i25 = ((i14 >> 18) & 14) | (i24 & 112) | (i24 & 896);
                        sr9Var3 = sr9Var2;
                        vw3 vw3Var4 = vw3Var2;
                        d26.b(sr9Var3, ml7Var3, (y56) objT2, s1bVar5, vw3Var4, z5, vuVar3, ge0Var, de0Var, ix3Var3, gt5Var, uu5Var, i23, i25);
                        s1bVar3 = s1bVar5;
                        vuVar2 = vuVar3;
                        ix3Var2 = ix3Var3;
                        z3 = z5;
                        vw3Var3 = vw3Var4;
                    } else {
                        uu5Var.b0();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 128) != 0) {
                            i4 &= -29360129;
                        }
                        if ((i3 & 512) != 0) {
                            i4 &= -1879048193;
                        }
                        if ((i3 & 1024) != 0) {
                            i12 &= -15;
                        }
                        z5 = z;
                        vuVar3 = vuVar;
                        i14 = i4;
                        ml7Var3 = ml7Var2;
                        s1bVar5 = s1bVar2;
                    }
                    ix3Var3 = ix3Var;
                    uu5Var.s();
                    int i26 = (i14 & 14) | ((i14 >> 15) & 112);
                    z6 = ((((i26 & 14) ^ 6) <= 4 && uu5Var.g(w56Var)) || (i26 & 6) == 4) | ((((i26 & 112) ^ 48) <= 32 && uu5Var.g(de0Var)) || (i26 & 48) == 32);
                    objT2 = uu5Var.T();
                    if (z6) {
                        objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                        uu5Var.t0(objT2);
                    }
                    int i27 = i14 >> 3;
                    int i28 = (i27 & 14) | 196608 | (i27 & 112) | (i14 & 7168) | (57344 & i14) | (3670016 & i27) | (29360128 & i27) | (i27 & 234881024) | ((i14 << 12) & 1879048192);
                    int i29 = i12 << 3;
                    int i210 = ((i14 >> 18) & 14) | (i29 & 112) | (i29 & 896);
                    sr9Var3 = sr9Var2;
                    vw3 vw3Var5 = vw3Var2;
                    d26.b(sr9Var3, ml7Var3, (y56) objT2, s1bVar5, vw3Var5, z5, vuVar3, ge0Var, de0Var, ix3Var3, gt5Var, uu5Var, i28, i210);
                    s1bVar3 = s1bVar5;
                    vuVar2 = vuVar3;
                    ix3Var2 = ix3Var3;
                    z3 = z5;
                    vw3Var3 = vw3Var5;
                } else {
                    uu5Var.b0();
                    z3 = z;
                    vuVar2 = vuVar;
                    sr9Var3 = sr9Var2;
                    ml7Var3 = ml7Var2;
                    s1bVar3 = s1bVar2;
                    vw3Var3 = vw3Var2;
                    ix3Var2 = ix3Var;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jk7
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iK = nal.K(i2 | 1);
                            jn4.n(w56Var, sr9Var3, ml7Var3, s1bVar3, ge0Var, de0Var, vw3Var3, z3, vuVar2, ix3Var2, gt5Var, (uu5) obj2, iK, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            s1bVar2 = s1bVar;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (uu5Var.h(false)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i2 & 196608) == 0) {
                if (uu5Var.g(ge0Var)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i4 |= i17;
            }
            if ((i2 & 1572864) == 0) {
                if (uu5Var.g(de0Var)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) == 0) {
                if ((i3 & 128) == 0) {
                    vw3Var2 = vw3Var;
                    if (uu5Var.g(vw3Var2)) {
                    }
                    i4 |= i20;
                } else {
                    vw3Var2 = vw3Var;
                }
                i4 |= i20;
            } else {
                vw3Var2 = vw3Var;
            }
            i8 = i3 & 256;
            if (i8 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (uu5Var.h(z)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i4 |= i9;
            }
            if ((i2 & 805306368) == 0) {
                if ((i3 & 512) == 0) {
                    i15 = 268435456;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i3 & 1024) == 0) {
                i10 = 2;
            } else {
                i10 = 2;
            }
            if (uu5Var.i(gt5Var)) {
                i11 = 32;
            } else {
                i11 = 16;
            }
            i12 = i10 | i11;
            if ((i4 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i4 & 1, z2)) {
                uu5Var.d0();
                i13 = i2 & 1;
                Object obj2 = a13.a;
                c2 = 3;
                if (i13 != 0) {
                    if (i18 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 4) != 0) {
                        ml7VarA = pl7.a(0, 3, uu5Var);
                        i4 &= -897;
                    } else {
                        ml7VarA = ml7Var2;
                    }
                    if (i5 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 128) != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT = uu5Var.T();
                        if (zG) {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        } else {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        }
                        i4 &= -29360129;
                        vw3Var2 = (vw3) objT;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 512) != 0) {
                        vuVarB = dwa.b(uu5Var);
                        i4 &= -1879048193;
                    } else {
                        vuVarB = vuVar;
                    }
                    if ((i3 & 1024) != 0) {
                        ix3 ix3VarB1 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                        i12 &= -15;
                        ml7 ml7Var6 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var6;
                        vuVar3 = vuVarB;
                        c2 = 3;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3VarB1;
                    } else {
                        ml7 ml7Var7 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var7;
                        vuVar3 = vuVarB;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3Var;
                    }
                } else {
                    if (i18 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 4) != 0) {
                        ml7VarA = pl7.a(0, 3, uu5Var);
                        i4 &= -897;
                    } else {
                        ml7VarA = ml7Var2;
                    }
                    if (i5 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 128) != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT = uu5Var.T();
                        if (zG) {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        } else {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        }
                        i4 &= -29360129;
                        vw3Var2 = (vw3) objT;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 512) != 0) {
                        vuVarB = dwa.b(uu5Var);
                        i4 &= -1879048193;
                    } else {
                        vuVarB = vuVar;
                    }
                    if ((i3 & 1024) != 0) {
                        ix3 ix3VarB2 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                        i12 &= -15;
                        ml7 ml7Var8 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var8;
                        vuVar3 = vuVarB;
                        c2 = 3;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3VarB2;
                    } else {
                        ml7 ml7Var9 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var9;
                        vuVar3 = vuVarB;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3Var;
                    }
                }
                uu5Var.s();
                int i211 = (i14 & 14) | ((i14 >> 15) & 112);
                z6 = ((((i211 & 14) ^ 6) <= 4 && uu5Var.g(w56Var)) || (i211 & 6) == 4) | ((((i211 & 112) ^ 48) <= 32 && uu5Var.g(de0Var)) || (i211 & 48) == 32);
                objT2 = uu5Var.T();
                if (z6) {
                    objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                    uu5Var.t0(objT2);
                }
                int i212 = i14 >> 3;
                int i213 = (i212 & 14) | 196608 | (i212 & 112) | (i14 & 7168) | (57344 & i14) | (3670016 & i212) | (29360128 & i212) | (i212 & 234881024) | ((i14 << 12) & 1879048192);
                int i214 = i12 << 3;
                int i215 = ((i14 >> 18) & 14) | (i214 & 112) | (i214 & 896);
                sr9Var3 = sr9Var2;
                vw3 vw3Var6 = vw3Var2;
                d26.b(sr9Var3, ml7Var3, (y56) objT2, s1bVar5, vw3Var6, z5, vuVar3, ge0Var, de0Var, ix3Var3, gt5Var, uu5Var, i213, i215);
                s1bVar3 = s1bVar5;
                vuVar2 = vuVar3;
                ix3Var2 = ix3Var3;
                z3 = z5;
                vw3Var3 = vw3Var6;
            } else {
                uu5Var.b0();
                z3 = z;
                vuVar2 = vuVar;
                sr9Var3 = sr9Var2;
                ml7Var3 = ml7Var2;
                s1bVar3 = s1bVar2;
                vw3Var3 = vw3Var2;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jk7
                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iK = nal.K(i2 | 1);
                        jn4.n(w56Var, sr9Var3, ml7Var3, s1bVar3, ge0Var, de0Var, vw3Var3, z3, vuVar2, ix3Var2, gt5Var, (uu5) obj3, iK, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 48;
        sr9Var2 = sr9Var;
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                ml7Var2 = ml7Var;
                if (uu5Var.g(ml7Var2)) {
                }
                i4 |= i19;
            } else {
                ml7Var2 = ml7Var;
            }
            i4 |= i19;
        } else {
            ml7Var2 = ml7Var;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                s1bVar2 = s1bVar;
                if (uu5Var.g(s1bVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (uu5Var.h(false)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i2 & 196608) == 0) {
                if (uu5Var.g(ge0Var)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i4 |= i17;
            }
            if ((i2 & 1572864) == 0) {
                if (uu5Var.g(de0Var)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i4 |= i16;
            }
            if ((i2 & 12582912) == 0) {
                if ((i3 & 128) == 0) {
                    vw3Var2 = vw3Var;
                    if (uu5Var.g(vw3Var2)) {
                    }
                    i4 |= i20;
                } else {
                    vw3Var2 = vw3Var;
                }
                i4 |= i20;
            } else {
                vw3Var2 = vw3Var;
            }
            i8 = i3 & 256;
            if (i8 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (uu5Var.h(z)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i4 |= i9;
            }
            if ((i2 & 805306368) == 0) {
                if ((i3 & 512) == 0) {
                    i15 = 268435456;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i3 & 1024) == 0) {
                i10 = 2;
            } else {
                i10 = 2;
            }
            if (uu5Var.i(gt5Var)) {
                i11 = 32;
            } else {
                i11 = 16;
            }
            i12 = i10 | i11;
            if ((i4 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i4 & 1, z2)) {
                uu5Var.d0();
                i13 = i2 & 1;
                Object obj3 = a13.a;
                c2 = 3;
                if (i13 != 0) {
                    if (i18 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 4) != 0) {
                        ml7VarA = pl7.a(0, 3, uu5Var);
                        i4 &= -897;
                    } else {
                        ml7VarA = ml7Var2;
                    }
                    if (i5 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 128) != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT = uu5Var.T();
                        if (zG) {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        } else {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        }
                        i4 &= -29360129;
                        vw3Var2 = (vw3) objT;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 512) != 0) {
                        vuVarB = dwa.b(uu5Var);
                        i4 &= -1879048193;
                    } else {
                        vuVarB = vuVar;
                    }
                    if ((i3 & 1024) != 0) {
                        ix3 ix3VarB3 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                        i12 &= -15;
                        ml7 ml7Var10 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var10;
                        vuVar3 = vuVarB;
                        c2 = 3;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3VarB3;
                    } else {
                        ml7 ml7Var11 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var11;
                        vuVar3 = vuVarB;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3Var;
                    }
                } else {
                    if (i18 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 4) != 0) {
                        ml7VarA = pl7.a(0, 3, uu5Var);
                        i4 &= -897;
                    } else {
                        ml7VarA = ml7Var2;
                    }
                    if (i5 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 128) != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT = uu5Var.T();
                        if (zG) {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        } else {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        }
                        i4 &= -29360129;
                        vw3Var2 = (vw3) objT;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if ((i3 & 512) != 0) {
                        vuVarB = dwa.b(uu5Var);
                        i4 &= -1879048193;
                    } else {
                        vuVarB = vuVar;
                    }
                    if ((i3 & 1024) != 0) {
                        ix3 ix3VarB4 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                        i12 &= -15;
                        ml7 ml7Var12 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var12;
                        vuVar3 = vuVarB;
                        c2 = 3;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3VarB4;
                    } else {
                        ml7 ml7Var13 = ml7VarA;
                        z5 = z4;
                        i14 = i4;
                        ml7Var3 = ml7Var13;
                        vuVar3 = vuVarB;
                        s1bVar5 = s1bVar4;
                        ix3Var3 = ix3Var;
                    }
                }
                uu5Var.s();
                int i216 = (i14 & 14) | ((i14 >> 15) & 112);
                z6 = ((((i216 & 14) ^ 6) <= 4 && uu5Var.g(w56Var)) || (i216 & 6) == 4) | ((((i216 & 112) ^ 48) <= 32 && uu5Var.g(de0Var)) || (i216 & 48) == 32);
                objT2 = uu5Var.T();
                if (z6) {
                    objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                    uu5Var.t0(objT2);
                }
                int i217 = i14 >> 3;
                int i218 = (i217 & 14) | 196608 | (i217 & 112) | (i14 & 7168) | (57344 & i14) | (3670016 & i217) | (29360128 & i217) | (i217 & 234881024) | ((i14 << 12) & 1879048192);
                int i219 = i12 << 3;
                int i2110 = ((i14 >> 18) & 14) | (i219 & 112) | (i219 & 896);
                sr9Var3 = sr9Var2;
                vw3 vw3Var7 = vw3Var2;
                d26.b(sr9Var3, ml7Var3, (y56) objT2, s1bVar5, vw3Var7, z5, vuVar3, ge0Var, de0Var, ix3Var3, gt5Var, uu5Var, i218, i2110);
                s1bVar3 = s1bVar5;
                vuVar2 = vuVar3;
                ix3Var2 = ix3Var3;
                z3 = z5;
                vw3Var3 = vw3Var7;
            } else {
                uu5Var.b0();
                z3 = z;
                vuVar2 = vuVar;
                sr9Var3 = sr9Var2;
                ml7Var3 = ml7Var2;
                s1bVar3 = s1bVar2;
                vw3Var3 = vw3Var2;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jk7
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iK = nal.K(i2 | 1);
                        jn4.n(w56Var, sr9Var3, ml7Var3, s1bVar3, ge0Var, de0Var, vw3Var3, z3, vuVar2, ix3Var2, gt5Var, (uu5) obj4, iK, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        s1bVar2 = s1bVar;
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (uu5Var.h(false)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i4 |= i7;
        }
        if ((i2 & 196608) == 0) {
            if (uu5Var.g(ge0Var)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i4 |= i17;
        }
        if ((i2 & 1572864) == 0) {
            if (uu5Var.g(de0Var)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i4 |= i16;
        }
        if ((i2 & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                vw3Var2 = vw3Var;
                if (uu5Var.g(vw3Var2)) {
                }
                i4 |= i20;
            } else {
                vw3Var2 = vw3Var;
            }
            i4 |= i20;
        } else {
            vw3Var2 = vw3Var;
        }
        i8 = i3 & 256;
        if (i8 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (uu5Var.h(z)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i4 |= i9;
        }
        if ((i2 & 805306368) == 0) {
            if ((i3 & 512) == 0) {
                i15 = 268435456;
            } else {
                i15 = 268435456;
            }
            i4 |= i15;
        }
        if ((i3 & 1024) == 0) {
            i10 = 2;
        } else {
            i10 = 2;
        }
        if (uu5Var.i(gt5Var)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        i12 = i10 | i11;
        if ((i4 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (uu5Var.Y(i4 & 1, z2)) {
            uu5Var.d0();
            i13 = i2 & 1;
            Object obj4 = a13.a;
            c2 = 3;
            if (i13 != 0) {
                if (i18 != 0) {
                    sr9Var2 = pr9.q;
                }
                if ((i3 & 4) != 0) {
                    ml7VarA = pl7.a(0, 3, uu5Var);
                    i4 &= -897;
                } else {
                    ml7VarA = ml7Var2;
                }
                if (i5 != 0) {
                    s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if ((i3 & 128) != 0) {
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    i4 &= -29360129;
                    vw3Var2 = (vw3) objT;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if ((i3 & 512) != 0) {
                    vuVarB = dwa.b(uu5Var);
                    i4 &= -1879048193;
                } else {
                    vuVarB = vuVar;
                }
                if ((i3 & 1024) != 0) {
                    ix3 ix3VarB5 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                    i12 &= -15;
                    ml7 ml7Var14 = ml7VarA;
                    z5 = z4;
                    i14 = i4;
                    ml7Var3 = ml7Var14;
                    vuVar3 = vuVarB;
                    c2 = 3;
                    s1bVar5 = s1bVar4;
                    ix3Var3 = ix3VarB5;
                } else {
                    ml7 ml7Var15 = ml7VarA;
                    z5 = z4;
                    i14 = i4;
                    ml7Var3 = ml7Var15;
                    vuVar3 = vuVarB;
                    s1bVar5 = s1bVar4;
                    ix3Var3 = ix3Var;
                }
            } else {
                if (i18 != 0) {
                    sr9Var2 = pr9.q;
                }
                if ((i3 & 4) != 0) {
                    ml7VarA = pl7.a(0, 3, uu5Var);
                    i4 &= -897;
                } else {
                    ml7VarA = ml7Var2;
                }
                if (i5 != 0) {
                    s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if ((i3 & 128) != 0) {
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    i4 &= -29360129;
                    vw3Var2 = (vw3) objT;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if ((i3 & 512) != 0) {
                    vuVarB = dwa.b(uu5Var);
                    i4 &= -1879048193;
                } else {
                    vuVarB = vuVar;
                }
                if ((i3 & 1024) != 0) {
                    ix3 ix3VarB6 = xg7.b0(ml7VarA, uu5Var, ((i4 >> 6) & 14) | 48);
                    i12 &= -15;
                    ml7 ml7Var16 = ml7VarA;
                    z5 = z4;
                    i14 = i4;
                    ml7Var3 = ml7Var16;
                    vuVar3 = vuVarB;
                    c2 = 3;
                    s1bVar5 = s1bVar4;
                    ix3Var3 = ix3VarB6;
                } else {
                    ml7 ml7Var17 = ml7VarA;
                    z5 = z4;
                    i14 = i4;
                    ml7Var3 = ml7Var17;
                    vuVar3 = vuVarB;
                    s1bVar5 = s1bVar4;
                    ix3Var3 = ix3Var;
                }
            }
            uu5Var.s();
            int i2111 = (i14 & 14) | ((i14 >> 15) & 112);
            z6 = ((((i2111 & 14) ^ 6) <= 4 && uu5Var.g(w56Var)) || (i2111 & 6) == 4) | ((((i2111 & 112) ^ 48) <= 32 && uu5Var.g(de0Var)) || (i2111 & 48) == 32);
            objT2 = uu5Var.T();
            if (z6) {
                objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                uu5Var.t0(objT2);
            } else {
                objT2 = new y56(new oa0(w56Var, de0Var, (byte) 10));
                uu5Var.t0(objT2);
            }
            int i2112 = i14 >> 3;
            int i2113 = (i2112 & 14) | 196608 | (i2112 & 112) | (i14 & 7168) | (57344 & i14) | (3670016 & i2112) | (29360128 & i2112) | (i2112 & 234881024) | ((i14 << 12) & 1879048192);
            int i2114 = i12 << 3;
            int i2115 = ((i14 >> 18) & 14) | (i2114 & 112) | (i2114 & 896);
            sr9Var3 = sr9Var2;
            vw3 vw3Var8 = vw3Var2;
            d26.b(sr9Var3, ml7Var3, (y56) objT2, s1bVar5, vw3Var8, z5, vuVar3, ge0Var, de0Var, ix3Var3, gt5Var, uu5Var, i2113, i2115);
            s1bVar3 = s1bVar5;
            vuVar2 = vuVar3;
            ix3Var2 = ix3Var3;
            z3 = z5;
            vw3Var3 = vw3Var8;
        } else {
            uu5Var.b0();
            z3 = z;
            vuVar2 = vuVar;
            sr9Var3 = sr9Var2;
            ml7Var3 = ml7Var2;
            s1bVar3 = s1bVar2;
            vw3Var3 = vw3Var2;
            ix3Var2 = ix3Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jk7
                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iK = nal.K(i2 | 1);
                    jn4.n(w56Var, sr9Var3, ml7Var3, s1bVar3, ge0Var, de0Var, vw3Var3, z3, vuVar2, ix3Var2, gt5Var, (uu5) obj5, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void o(m58 m58Var, boolean z, boolean z2, boolean z3, boolean z4, gt5 gt5Var, uu5 uu5Var, int i2) {
        gt5 gt5Var2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        m58 m58Var2;
        uu5Var.k0(1782445454);
        int i3 = (uu5Var.e(m58Var.ordinal()) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.h(z4) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            String strD0 = ual.d0(R.string.list_privacy, uu5Var);
            gt5Var2 = gt5Var;
            og3 og3Var = new og3(z, m58Var, gt5Var2, z4, z3, z2);
            z8 = z;
            m58Var2 = m58Var;
            z5 = z4;
            z6 = z3;
            z7 = z2;
            in4.c(384, ul8.N(395947758, og3Var, uu5Var), uu5Var, null, strD0);
        } else {
            gt5Var2 = gt5Var;
            z5 = z4;
            z6 = z3;
            z7 = z2;
            z8 = z;
            m58Var2 = m58Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new og3(m58Var2, z8, z7, z6, z5, gt5Var2, i2);
        }
    }

    public static final void p(et5 et5Var, uu5 uu5Var) {
        mra mraVar = uu5Var.N.b.g;
        mraVar.n0(zqa.c);
        bv3.M(mraVar, 0, et5Var);
    }

    public static ufg q() {
        return new ufg(null);
    }

    public static en2 r(en2 en2Var) {
        d7k d7kVar = dtk.x;
        if (bv3.u(en2Var.b, 12884901888L)) {
            ned nedVar = (ned) en2Var;
            d7k d7kVar2 = nedVar.d;
            if (!A(d7kVar2, d7kVar)) {
                return new ned(nedVar.a, nedVar.h, d7kVar, T(z(gh.c.b, d7kVar2.a(), d7kVar.a()), nedVar.i), nedVar.k, nedVar.n, nedVar.e, nedVar.f, nedVar.g, -1);
            }
        }
        return en2Var;
    }

    public static final Object s(h78 h78Var, ja3 ja3Var) throws Throwable {
        try {
            if (h78Var.isDone()) {
                return j3.h(h78Var);
            }
            fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
            h78Var.a(new coh(h78Var, fy1Var, (byte) 1), z74.q);
            fy1Var.y(new i78(h78Var));
            return fy1Var.t();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause != null) {
                throw cause;
            }
            jf7 jf7Var = new jf7();
            e77.U(jf7Var, e77.class.getName());
            throw jf7Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object t(ArrayList arrayList, ja3 ja3Var) {
        if (arrayList.isEmpty()) {
            return mp4.q;
        }
        zy3[] zy3VarArr = (zy3[]) arrayList.toArray(new zy3[0]);
        iu0 iu0Var = new iu0(zy3VarArr);
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        int length = zy3VarArr.length;
        gu0[] gu0VarArr = new gu0[length];
        for (int i2 = 0; i2 < length; i2++) {
            pc4 pc4Var = zy3VarArr[i2];
            pc4Var.start();
            gu0 gu0Var = new gu0(iu0Var, fy1Var);
            gu0Var.z = ick.e0(pc4Var, gu0Var);
            gu0VarArr[i2] = gu0Var;
        }
        hu0 hu0Var = new hu0(gu0VarArr);
        for (int i3 = 0; i3 < length; i3++) {
            gu0 gu0Var2 = gu0VarArr[i3];
            gu0Var2.getClass();
            gf0.a.putObjectVolatile(gu0Var2, gu0.B, hu0Var);
        }
        if (fy1Var.v() instanceof yca) {
            fy1Var.z(hu0Var);
        } else {
            hu0Var.b();
        }
        return fy1Var.t();
    }

    public static final da6 u(da6 da6Var) {
        if (da6Var.equals(ba6.a)) {
            return da6Var;
        }
        ca6 ca6Var = ca6.a;
        if (da6Var.equals(ca6Var)) {
            return da6Var;
        }
        if (da6Var instanceof dd5) {
            return u(ca6Var);
        }
        qp3.c();
        return null;
    }

    public static final Bundle v(k3b... k3bVarArr) {
        Bundle bundle = new Bundle(k3bVarArr.length);
        for (k3b k3bVar : k3bVarArr) {
            String str = (String) k3bVar.q;
            Object obj = k3bVar.t;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        ds.i(bjb.q("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    ds.i(bjb.q("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final ArrayList w(int i2, int i3, int i4) {
        int i5 = i2 - ((i3 - 1) * i4);
        int i6 = i5 / i3;
        int i7 = i5 % i3;
        ArrayList arrayList = new ArrayList(i3);
        int i8 = 0;
        while (i8 < i3) {
            arrayList.add(Integer.valueOf((i8 < i7 ? 1 : 0) + i6));
            i8++;
        }
        return arrayList;
    }

    public static void y(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbT = lra.t(i2, "radix ", " was not in valid range ");
            sbT.append(new u47(2, 36, 1));
            throw new IllegalArgumentException(sbT.toString());
        }
    }

    public static final float[] z(float[] fArr, float[] fArr2, float[] fArr3) {
        U(fArr, fArr2);
        U(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrM = M(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return T(fArrM, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public void x() {
    }
}
