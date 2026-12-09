package defpackage;

import android.util.Log;
import android.view.ActionMode;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ey implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ey(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x030b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0319  */
    /* JADX WARN: Code duplicated, block: B:109:0x031d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0326  */
    /* JADX WARN: Code duplicated, block: B:113:0x032c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0348  */
    /* JADX WARN: Code duplicated, block: B:121:0x034e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0352  */
    /* JADX WARN: Code duplicated, block: B:126:0x035d  */
    /* JADX WARN: Code duplicated, block: B:132:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:324:0x0306 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0332 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        String strL;
        String str;
        ujc ujcVarI;
        String strL2;
        String str2;
        ehd ehdVar;
        xg1 xg1Var;
        int i;
        ih1 ih1Var;
        ih1 ih1Var2;
        ih1 ih1Var3;
        m64 m64Var = null;
        y5l y5lVar = null;
        d6l d6lVar = null;
        ih1 ih1Var4 = null;
        m64Var = null;
        int i2 = 0;
        byte b = 1;
        switch (this.q) {
            case 0:
                fy fyVar = (fy) this.t;
                ay ayVar = (ay) this.u;
                cy cyVar = (cy) this.v;
                ActionMode actionModeStartActionMode = fyVar.a.startActionMode(new qg5(ayVar), 1);
                fyVar.h = actionModeStartActionMode;
                if (actionModeStartActionMode == null) {
                    cyVar.close();
                    return;
                }
                return;
            case 1:
                xg1 xg1Var2 = (xg1) this.t;
                ki1 ki1Var = (ki1) this.u;
                ih1 ih1Var5 = (ih1) this.v;
                if (xg1Var2 == null || ki1Var.F == xg1Var2) {
                    int i3 = ih1Var5.a;
                    byte b2 = 8;
                    byte b3 = 2;
                    if (i3 != 6) {
                        if (i3 != 7 && i3 != 8) {
                            if (i3 != 12) {
                                switch (i3) {
                                    case -2:
                                    case 3:
                                        String strE0 = ick.E0(ih1Var5);
                                        if (e77.i(ih1Var5.c, "Google Play In-app Billing API version is less than 3")) {
                                            ujcVarI = new ujc(wjc.StoreProblemError, String.format("Billing is not available in this device. Make sure there's an account configured in Play Store. Reopen the Play Store or clean its caches if this keeps happening. Original error message: %s", Arrays.copyOf(new Object[]{strE0}, 1)));
                                            ayc.w(ujcVarI);
                                        } else {
                                            ujcVarI = bv3.i(ih1Var5.a, String.format("Billing is not available in this device. %s", Arrays.copyOf(new Object[]{strE0}, 1)));
                                            ayc.w(ujcVarI);
                                        }
                                        m64 m64Var2 = ki1Var.y;
                                        if (m64Var2 != null && m64Var2.f.get() != l64.DISABLED) {
                                            m64Var = m64Var2;
                                        }
                                        if (m64Var != null && ki1Var.x.q() == null) {
                                            ki1Var.C(false);
                                        }
                                        ki1Var.B(ujcVarI);
                                        return;
                                    case -1:
                                    case 1:
                                    case 2:
                                        break;
                                    case 0:
                                        qe8 qe8Var = qe8.DEBUG;
                                        fi1 fi1Var = new fi1(qe8Var, ki1Var, b);
                                        switch (ye8.a[qe8Var.ordinal()]) {
                                            case 1:
                                                se8 se8Var = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var) <= 0) {
                                                    strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                                    str2 = (String) fi1Var.b();
                                                    Log.d(strL2, str2);
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                }
                                                if (ehdVar != null) {
                                                    ehdVar.y();
                                                }
                                                ki1Var.u();
                                                ki1Var.I = 1000L;
                                                if (ki1Var.y != null) {
                                                    xg1Var = ki1Var.F;
                                                    if (xg1Var != null) {
                                                        if (xg1Var.I(xuh.e)) {
                                                            ih1 ih1Var6 = dxk.a;
                                                            if (xg1Var.s) {
                                                                ih1Var = dxk.i;
                                                            } else {
                                                                ih1Var = dxk.p;
                                                            }
                                                            ih1Var2 = ih1Var;
                                                            if (ih1Var2.a != 0) {
                                                                int i4 = wwk.a;
                                                                try {
                                                                    v5l v5lVarT = y5l.t();
                                                                    e6l e6lVarR = l6l.r();
                                                                    e6lVarR.e(ih1Var2.a);
                                                                    String str3 = ih1Var2.c;
                                                                    e6lVarR.b();
                                                                    l6l.t((l6l) e6lVarR.t, str3);
                                                                    e6lVarR.d(20);
                                                                    v5lVarT.d(e6lVarR);
                                                                    v5lVarT.f(5);
                                                                    q7l q7lVarQ = u7l.q();
                                                                    q7lVarQ.d(10);
                                                                    u7l u7lVar = (u7l) q7lVarQ.a();
                                                                    v5lVarT.b();
                                                                    y5l.y((y5l) v5lVarT.t, u7lVar);
                                                                    y5lVar = (y5l) v5lVarT.a();
                                                                } catch (Exception e) {
                                                                    nuk.i("BillingLogger", "Unable to create logging payload", e);
                                                                }
                                                                xg1Var.C(y5lVar);
                                                            } else {
                                                                int i5 = wwk.a;
                                                                try {
                                                                    b6l b6lVarR = d6l.r();
                                                                    b6lVarR.g(5);
                                                                    q7l q7lVarQ2 = u7l.q();
                                                                    q7lVarQ2.d(10);
                                                                    u7l u7lVar2 = (u7l) q7lVarQ2.a();
                                                                    b6lVarR.b();
                                                                    d6l.v((d6l) b6lVarR.t, u7lVar2);
                                                                    d6lVar = (d6l) b6lVarR.a();
                                                                } catch (Exception e2) {
                                                                    nuk.i("BillingLogger", "Unable to create logging payload", e2);
                                                                }
                                                                xg1Var.D(d6lVar);
                                                            }
                                                            ih1Var4 = ih1Var2;
                                                        } else {
                                                            ih1Var3 = dxk.j;
                                                            if (ih1Var3.a == 0) {
                                                                xg1Var.u(2, 5, ih1Var3);
                                                            } else {
                                                                try {
                                                                    int i6 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } catch (Throwable th) {
                                                                    nuk.i("BillingClient", "Unable to log.", th);
                                                                }
                                                            }
                                                            ih1Var4 = ih1Var3;
                                                        }
                                                        break;
                                                    }
                                                    if (ih1Var4 == null && (i = ih1Var4.a) == -2) {
                                                        m64 m64Var3 = ki1Var.y;
                                                        String str4 = ih1Var4.c;
                                                        str4.getClass();
                                                        m64Var3.getClass();
                                                        e64 e64Var = e64.PRODUCT_DETAILS_NOT_SUPPORTED;
                                                        k90 k90Var = m64Var3.a;
                                                        String str5 = k90Var.o;
                                                        if (str5 == null) {
                                                            str5 = "";
                                                        }
                                                        k3b k3bVar = new k3b("play_store_version", str5);
                                                        String str6 = k90Var.p;
                                                        m64Var3.c(e64Var, jk8.S(k3bVar, new k3b("play_services_version", str6 != null ? str6 : ""), new k3b("billing_response_code", Integer.valueOf(i)), new k3b("billing_debug_message", str4)));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            case 2:
                                                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i7 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var7 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i8 = wwk.a;
                                                                    v5l v5lVarT2 = y5l.t();
                                                                    e6l e6lVarR2 = l6l.r();
                                                                    e6lVarR2.e(ih1Var2.a);
                                                                    String str7 = ih1Var2.c;
                                                                    e6lVarR2.b();
                                                                    l6l.t((l6l) e6lVarR2.t, str7);
                                                                    e6lVarR2.d(20);
                                                                    v5lVarT2.d(e6lVarR2);
                                                                    v5lVarT2.f(5);
                                                                    q7l q7lVarQ3 = u7l.q();
                                                                    q7lVarQ3.d(10);
                                                                    u7l u7lVar3 = (u7l) q7lVarQ3.a();
                                                                    v5lVarT2.b();
                                                                    y5l.y((y5l) v5lVarT2.t, u7lVar3);
                                                                    y5lVar = (y5l) v5lVarT2.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i9 = wwk.a;
                                                                    b6l b6lVarR2 = d6l.r();
                                                                    b6lVarR2.g(5);
                                                                    q7l q7lVarQ4 = u7l.q();
                                                                    q7lVarQ4.d(10);
                                                                    u7l u7lVar4 = (u7l) q7lVarQ4.a();
                                                                    b6lVarR2.b();
                                                                    d6l.v((d6l) b6lVarR2.t, u7lVar4);
                                                                    d6lVar = (d6l) b6lVarR2.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 3:
                                                se8 se8Var2 = se8.WARN;
                                                if (m23.a.compareTo(se8Var2) <= 0) {
                                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i10 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var8 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i11 = wwk.a;
                                                                    v5l v5lVarT3 = y5l.t();
                                                                    e6l e6lVarR3 = l6l.r();
                                                                    e6lVarR3.e(ih1Var2.a);
                                                                    String str8 = ih1Var2.c;
                                                                    e6lVarR3.b();
                                                                    l6l.t((l6l) e6lVarR3.t, str8);
                                                                    e6lVarR3.d(20);
                                                                    v5lVarT3.d(e6lVarR3);
                                                                    v5lVarT3.f(5);
                                                                    q7l q7lVarQ5 = u7l.q();
                                                                    q7lVarQ5.d(10);
                                                                    u7l u7lVar5 = (u7l) q7lVarQ5.a();
                                                                    v5lVarT3.b();
                                                                    y5l.y((y5l) v5lVarT3.t, u7lVar5);
                                                                    y5lVar = (y5l) v5lVarT3.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i12 = wwk.a;
                                                                    b6l b6lVarR3 = d6l.r();
                                                                    b6lVarR3.g(5);
                                                                    q7l q7lVarQ6 = u7l.q();
                                                                    q7lVarQ6.d(10);
                                                                    u7l u7lVar6 = (u7l) q7lVarQ6.a();
                                                                    b6lVarR3.b();
                                                                    d6l.v((d6l) b6lVarR3.t, u7lVar6);
                                                                    d6lVar = (d6l) b6lVarR3.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 4:
                                                se8 se8Var3 = se8.INFO;
                                                if (m23.a.compareTo(se8Var3) <= 0) {
                                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i13 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var9 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i14 = wwk.a;
                                                                    v5l v5lVarT4 = y5l.t();
                                                                    e6l e6lVarR4 = l6l.r();
                                                                    e6lVarR4.e(ih1Var2.a);
                                                                    String str9 = ih1Var2.c;
                                                                    e6lVarR4.b();
                                                                    l6l.t((l6l) e6lVarR4.t, str9);
                                                                    e6lVarR4.d(20);
                                                                    v5lVarT4.d(e6lVarR4);
                                                                    v5lVarT4.f(5);
                                                                    q7l q7lVarQ7 = u7l.q();
                                                                    q7lVarQ7.d(10);
                                                                    u7l u7lVar7 = (u7l) q7lVarQ7.a();
                                                                    v5lVarT4.b();
                                                                    y5l.y((y5l) v5lVarT4.t, u7lVar7);
                                                                    y5lVar = (y5l) v5lVarT4.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i15 = wwk.a;
                                                                    b6l b6lVarR4 = d6l.r();
                                                                    b6lVarR4.g(5);
                                                                    q7l q7lVarQ8 = u7l.q();
                                                                    q7lVarQ8.d(10);
                                                                    u7l u7lVar8 = (u7l) q7lVarQ8.a();
                                                                    b6lVarR4.b();
                                                                    d6l.v((d6l) b6lVarR4.t, u7lVar8);
                                                                    d6lVar = (d6l) b6lVarR4.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 5:
                                                se8 se8Var4 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var4) <= 0) {
                                                    strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                                    str2 = (String) fi1Var.b();
                                                    Log.d(strL2, str2);
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i16 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var10 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i17 = wwk.a;
                                                                    v5l v5lVarT5 = y5l.t();
                                                                    e6l e6lVarR5 = l6l.r();
                                                                    e6lVarR5.e(ih1Var2.a);
                                                                    String str10 = ih1Var2.c;
                                                                    e6lVarR5.b();
                                                                    l6l.t((l6l) e6lVarR5.t, str10);
                                                                    e6lVarR5.d(20);
                                                                    v5lVarT5.d(e6lVarR5);
                                                                    v5lVarT5.f(5);
                                                                    q7l q7lVarQ9 = u7l.q();
                                                                    q7lVarQ9.d(10);
                                                                    u7l u7lVar9 = (u7l) q7lVarQ9.a();
                                                                    v5lVarT5.b();
                                                                    y5l.y((y5l) v5lVarT5.t, u7lVar9);
                                                                    y5lVar = (y5l) v5lVarT5.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i18 = wwk.a;
                                                                    b6l b6lVarR5 = d6l.r();
                                                                    b6lVarR5.g(5);
                                                                    q7l q7lVarQ10 = u7l.q();
                                                                    q7lVarQ10.d(10);
                                                                    u7l u7lVar10 = (u7l) q7lVarQ10.a();
                                                                    b6lVarR5.b();
                                                                    d6l.v((d6l) b6lVarR5.t, u7lVar10);
                                                                    d6lVar = (d6l) b6lVarR5.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 6:
                                                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i19 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var11 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i110 = wwk.a;
                                                                    v5l v5lVarT6 = y5l.t();
                                                                    e6l e6lVarR6 = l6l.r();
                                                                    e6lVarR6.e(ih1Var2.a);
                                                                    String str11 = ih1Var2.c;
                                                                    e6lVarR6.b();
                                                                    l6l.t((l6l) e6lVarR6.t, str11);
                                                                    e6lVarR6.d(20);
                                                                    v5lVarT6.d(e6lVarR6);
                                                                    v5lVarT6.f(5);
                                                                    q7l q7lVarQ11 = u7l.q();
                                                                    q7lVarQ11.d(10);
                                                                    u7l u7lVar11 = (u7l) q7lVarQ11.a();
                                                                    v5lVarT6.b();
                                                                    y5l.y((y5l) v5lVarT6.t, u7lVar11);
                                                                    y5lVar = (y5l) v5lVarT6.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i111 = wwk.a;
                                                                    b6l b6lVarR6 = d6l.r();
                                                                    b6lVarR6.g(5);
                                                                    q7l q7lVarQ12 = u7l.q();
                                                                    q7lVarQ12.d(10);
                                                                    u7l u7lVar12 = (u7l) q7lVarQ12.a();
                                                                    b6lVarR6.b();
                                                                    d6l.v((d6l) b6lVarR6.t, u7lVar12);
                                                                    d6lVar = (d6l) b6lVarR6.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 7:
                                                se8 se8Var5 = se8.INFO;
                                                if (m23.a.compareTo(se8Var5) <= 0) {
                                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i112 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var12 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i113 = wwk.a;
                                                                    v5l v5lVarT7 = y5l.t();
                                                                    e6l e6lVarR7 = l6l.r();
                                                                    e6lVarR7.e(ih1Var2.a);
                                                                    String str12 = ih1Var2.c;
                                                                    e6lVarR7.b();
                                                                    l6l.t((l6l) e6lVarR7.t, str12);
                                                                    e6lVarR7.d(20);
                                                                    v5lVarT7.d(e6lVarR7);
                                                                    v5lVarT7.f(5);
                                                                    q7l q7lVarQ13 = u7l.q();
                                                                    q7lVarQ13.d(10);
                                                                    u7l u7lVar13 = (u7l) q7lVarQ13.a();
                                                                    v5lVarT7.b();
                                                                    y5l.y((y5l) v5lVarT7.t, u7lVar13);
                                                                    y5lVar = (y5l) v5lVarT7.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i114 = wwk.a;
                                                                    b6l b6lVarR7 = d6l.r();
                                                                    b6lVarR7.g(5);
                                                                    q7l q7lVarQ14 = u7l.q();
                                                                    q7lVarQ14.d(10);
                                                                    u7l u7lVar14 = (u7l) q7lVarQ14.a();
                                                                    b6lVarR7.b();
                                                                    d6l.v((d6l) b6lVarR7.t, u7lVar14);
                                                                    d6lVar = (d6l) b6lVarR7.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 8:
                                                se8 se8Var6 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var6) <= 0) {
                                                    strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                                    str2 = (String) fi1Var.b();
                                                    Log.d(strL2, str2);
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i115 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var13 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i116 = wwk.a;
                                                                    v5l v5lVarT8 = y5l.t();
                                                                    e6l e6lVarR8 = l6l.r();
                                                                    e6lVarR8.e(ih1Var2.a);
                                                                    String str13 = ih1Var2.c;
                                                                    e6lVarR8.b();
                                                                    l6l.t((l6l) e6lVarR8.t, str13);
                                                                    e6lVarR8.d(20);
                                                                    v5lVarT8.d(e6lVarR8);
                                                                    v5lVarT8.f(5);
                                                                    q7l q7lVarQ15 = u7l.q();
                                                                    q7lVarQ15.d(10);
                                                                    u7l u7lVar15 = (u7l) q7lVarQ15.a();
                                                                    v5lVarT8.b();
                                                                    y5l.y((y5l) v5lVarT8.t, u7lVar15);
                                                                    y5lVar = (y5l) v5lVarT8.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i117 = wwk.a;
                                                                    b6l b6lVarR8 = d6l.r();
                                                                    b6lVarR8.g(5);
                                                                    q7l q7lVarQ16 = u7l.q();
                                                                    q7lVarQ16.d(10);
                                                                    u7l u7lVar16 = (u7l) q7lVarQ16.a();
                                                                    b6lVarR8.b();
                                                                    d6l.v((d6l) b6lVarR8.t, u7lVar16);
                                                                    d6lVar = (d6l) b6lVarR8.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 9:
                                                se8 se8Var7 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var7) <= 0) {
                                                    strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                                    str2 = (String) fi1Var.b();
                                                    Log.d(strL2, str2);
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i118 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var14 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i119 = wwk.a;
                                                                    v5l v5lVarT9 = y5l.t();
                                                                    e6l e6lVarR9 = l6l.r();
                                                                    e6lVarR9.e(ih1Var2.a);
                                                                    String str14 = ih1Var2.c;
                                                                    e6lVarR9.b();
                                                                    l6l.t((l6l) e6lVarR9.t, str14);
                                                                    e6lVarR9.d(20);
                                                                    v5lVarT9.d(e6lVarR9);
                                                                    v5lVarT9.f(5);
                                                                    q7l q7lVarQ17 = u7l.q();
                                                                    q7lVarQ17.d(10);
                                                                    u7l u7lVar17 = (u7l) q7lVarQ17.a();
                                                                    v5lVarT9.b();
                                                                    y5l.y((y5l) v5lVarT9.t, u7lVar17);
                                                                    y5lVar = (y5l) v5lVarT9.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i1110 = wwk.a;
                                                                    b6l b6lVarR9 = d6l.r();
                                                                    b6lVarR9.g(5);
                                                                    q7l q7lVarQ18 = u7l.q();
                                                                    q7lVarQ18.d(10);
                                                                    u7l u7lVar18 = (u7l) q7lVarQ18.a();
                                                                    b6lVarR9.b();
                                                                    d6l.v((d6l) b6lVarR9.t, u7lVar18);
                                                                    d6lVar = (d6l) b6lVarR9.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 10:
                                                se8 se8Var8 = se8.WARN;
                                                if (m23.a.compareTo(se8Var8) <= 0) {
                                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i1111 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var15 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i1112 = wwk.a;
                                                                    v5l v5lVarT10 = y5l.t();
                                                                    e6l e6lVarR10 = l6l.r();
                                                                    e6lVarR10.e(ih1Var2.a);
                                                                    String str15 = ih1Var2.c;
                                                                    e6lVarR10.b();
                                                                    l6l.t((l6l) e6lVarR10.t, str15);
                                                                    e6lVarR10.d(20);
                                                                    v5lVarT10.d(e6lVarR10);
                                                                    v5lVarT10.f(5);
                                                                    q7l q7lVarQ19 = u7l.q();
                                                                    q7lVarQ19.d(10);
                                                                    u7l u7lVar19 = (u7l) q7lVarQ19.a();
                                                                    v5lVarT10.b();
                                                                    y5l.y((y5l) v5lVarT10.t, u7lVar19);
                                                                    y5lVar = (y5l) v5lVarT10.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i1113 = wwk.a;
                                                                    b6l b6lVarR10 = d6l.r();
                                                                    b6lVarR10.g(5);
                                                                    q7l q7lVarQ110 = u7l.q();
                                                                    q7lVarQ110.d(10);
                                                                    u7l u7lVar110 = (u7l) q7lVarQ110.a();
                                                                    b6lVarR10.b();
                                                                    d6l.v((d6l) b6lVarR10.t, u7lVar110);
                                                                    d6lVar = (d6l) b6lVarR10.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 11:
                                                se8 se8Var9 = se8.WARN;
                                                if (m23.a.compareTo(se8Var9) <= 0) {
                                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i1114 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var16 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i1115 = wwk.a;
                                                                    v5l v5lVarT11 = y5l.t();
                                                                    e6l e6lVarR11 = l6l.r();
                                                                    e6lVarR11.e(ih1Var2.a);
                                                                    String str16 = ih1Var2.c;
                                                                    e6lVarR11.b();
                                                                    l6l.t((l6l) e6lVarR11.t, str16);
                                                                    e6lVarR11.d(20);
                                                                    v5lVarT11.d(e6lVarR11);
                                                                    v5lVarT11.f(5);
                                                                    q7l q7lVarQ111 = u7l.q();
                                                                    q7lVarQ111.d(10);
                                                                    u7l u7lVar111 = (u7l) q7lVarQ111.a();
                                                                    v5lVarT11.b();
                                                                    y5l.y((y5l) v5lVarT11.t, u7lVar111);
                                                                    y5lVar = (y5l) v5lVarT11.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i1116 = wwk.a;
                                                                    b6l b6lVarR11 = d6l.r();
                                                                    b6lVarR11.g(5);
                                                                    q7l q7lVarQ112 = u7l.q();
                                                                    q7lVarQ112.d(10);
                                                                    u7l u7lVar112 = (u7l) q7lVarQ112.a();
                                                                    b6lVarR11.b();
                                                                    d6l.v((d6l) b6lVarR11.t, u7lVar112);
                                                                    d6lVar = (d6l) b6lVarR11.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 12:
                                                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i1117 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var17 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i1118 = wwk.a;
                                                                    v5l v5lVarT12 = y5l.t();
                                                                    e6l e6lVarR12 = l6l.r();
                                                                    e6lVarR12.e(ih1Var2.a);
                                                                    String str17 = ih1Var2.c;
                                                                    e6lVarR12.b();
                                                                    l6l.t((l6l) e6lVarR12.t, str17);
                                                                    e6lVarR12.d(20);
                                                                    v5lVarT12.d(e6lVarR12);
                                                                    v5lVarT12.f(5);
                                                                    q7l q7lVarQ113 = u7l.q();
                                                                    q7lVarQ113.d(10);
                                                                    u7l u7lVar113 = (u7l) q7lVarQ113.a();
                                                                    v5lVarT12.b();
                                                                    y5l.y((y5l) v5lVarT12.t, u7lVar113);
                                                                    y5lVar = (y5l) v5lVarT12.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i1119 = wwk.a;
                                                                    b6l b6lVarR12 = d6l.r();
                                                                    b6lVarR12.g(5);
                                                                    q7l q7lVarQ114 = u7l.q();
                                                                    q7lVarQ114.d(10);
                                                                    u7l u7lVar114 = (u7l) q7lVarQ114.a();
                                                                    b6lVarR12.b();
                                                                    d6l.v((d6l) b6lVarR12.t, u7lVar114);
                                                                    d6lVar = (d6l) b6lVarR12.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                se8 se8Var10 = se8.WARN;
                                                if (m23.a.compareTo(se8Var10) <= 0) {
                                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                                                }
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i11110 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var18 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i11111 = wwk.a;
                                                                    v5l v5lVarT13 = y5l.t();
                                                                    e6l e6lVarR13 = l6l.r();
                                                                    e6lVarR13.e(ih1Var2.a);
                                                                    String str18 = ih1Var2.c;
                                                                    e6lVarR13.b();
                                                                    l6l.t((l6l) e6lVarR13.t, str18);
                                                                    e6lVarR13.d(20);
                                                                    v5lVarT13.d(e6lVarR13);
                                                                    v5lVarT13.f(5);
                                                                    q7l q7lVarQ115 = u7l.q();
                                                                    q7lVarQ115.d(10);
                                                                    u7l u7lVar115 = (u7l) q7lVarQ115.a();
                                                                    v5lVarT13.b();
                                                                    y5l.y((y5l) v5lVarT13.t, u7lVar115);
                                                                    y5lVar = (y5l) v5lVarT13.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i11112 = wwk.a;
                                                                    b6l b6lVarR13 = d6l.r();
                                                                    b6lVarR13.g(5);
                                                                    q7l q7lVarQ116 = u7l.q();
                                                                    q7lVarQ116.d(10);
                                                                    u7l u7lVar116 = (u7l) q7lVarQ116.a();
                                                                    b6lVarR13.b();
                                                                    d6l.v((d6l) b6lVarR13.t, u7lVar116);
                                                                    d6lVar = (d6l) b6lVarR13.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            case 14:
                                                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                                                synchronized (ki1Var) {
                                                    ehdVar = ki1Var.t;
                                                    if (ehdVar != null) {
                                                        ehdVar.y();
                                                    }
                                                    ki1Var.u();
                                                    ki1Var.I = 1000L;
                                                    if (ki1Var.y != null) {
                                                        xg1Var = ki1Var.F;
                                                        if (xg1Var != null) {
                                                            if (xg1Var.I(xuh.e)) {
                                                                ih1Var3 = dxk.j;
                                                                if (ih1Var3.a == 0) {
                                                                    int i11113 = wwk.a;
                                                                    xg1Var.D(wwk.c(5, w6l.t));
                                                                } else {
                                                                    xg1Var.u(2, 5, ih1Var3);
                                                                }
                                                                ih1Var4 = ih1Var3;
                                                            } else {
                                                                ih1 ih1Var19 = dxk.a;
                                                                if (xg1Var.s) {
                                                                    ih1Var = dxk.i;
                                                                } else {
                                                                    ih1Var = dxk.p;
                                                                }
                                                                ih1Var2 = ih1Var;
                                                                if (ih1Var2.a != 0) {
                                                                    int i11114 = wwk.a;
                                                                    v5l v5lVarT14 = y5l.t();
                                                                    e6l e6lVarR14 = l6l.r();
                                                                    e6lVarR14.e(ih1Var2.a);
                                                                    String str19 = ih1Var2.c;
                                                                    e6lVarR14.b();
                                                                    l6l.t((l6l) e6lVarR14.t, str19);
                                                                    e6lVarR14.d(20);
                                                                    v5lVarT14.d(e6lVarR14);
                                                                    v5lVarT14.f(5);
                                                                    q7l q7lVarQ117 = u7l.q();
                                                                    q7lVarQ117.d(10);
                                                                    u7l u7lVar117 = (u7l) q7lVarQ117.a();
                                                                    v5lVarT14.b();
                                                                    y5l.y((y5l) v5lVarT14.t, u7lVar117);
                                                                    y5lVar = (y5l) v5lVarT14.a();
                                                                    xg1Var.C(y5lVar);
                                                                } else {
                                                                    int i11115 = wwk.a;
                                                                    b6l b6lVarR14 = d6l.r();
                                                                    b6lVarR14.g(5);
                                                                    q7l q7lVarQ118 = u7l.q();
                                                                    q7lVarQ118.d(10);
                                                                    u7l u7lVar118 = (u7l) q7lVarQ118.a();
                                                                    b6lVarR14.b();
                                                                    d6l.v((d6l) b6lVarR14.t, u7lVar118);
                                                                    d6lVar = (d6l) b6lVarR14.a();
                                                                    xg1Var.D(d6lVar);
                                                                }
                                                                ih1Var4 = ih1Var2;
                                                            }
                                                        }
                                                        if (ih1Var4 == null) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                            default:
                                                qp3.c();
                                                return;
                                        }
                                    case 4:
                                        break;
                                    default:
                                        return;
                                }
                            }
                        }
                        qe8 qe8Var2 = qe8.GOOGLE_WARNING;
                        ei1 ei1Var = new ei1(qe8Var2, ih1Var5, b3);
                        switch (ye8.a[qe8Var2.ordinal()]) {
                            case 1:
                                se8 se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                                return;
                            case 3:
                                se8 se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 4:
                                se8 se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 5:
                                se8 se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                                return;
                            case 7:
                                se8 se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 8:
                                se8 se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 9:
                                se8 se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 10:
                                se8 se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 11:
                                se8 se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                                return;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                                    return;
                                }
                                return;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                                return;
                            default:
                                qp3.c();
                                return;
                        }
                    }
                    qe8 qe8Var3 = qe8.GOOGLE_WARNING;
                    ei1 ei1Var2 = new ei1(qe8Var3, ih1Var5, b);
                    int[] iArr = ye8.a;
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8 se8Var21 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var21) <= 0) {
                                Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ei1Var2.b());
                            break;
                        case 3:
                            se8 se8Var22 = se8.WARN;
                            if (m23.a.compareTo(se8Var22) <= 0) {
                                Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 4:
                            se8 se8Var23 = se8.INFO;
                            if (m23.a.compareTo(se8Var23) <= 0) {
                                Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 5:
                            se8 se8Var24 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var24) <= 0) {
                                Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ei1Var2.b());
                            break;
                        case 7:
                            se8 se8Var25 = se8.INFO;
                            if (m23.a.compareTo(se8Var25) <= 0) {
                                Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 8:
                            se8 se8Var26 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var26) <= 0) {
                                Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 9:
                            se8 se8Var27 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var27) <= 0) {
                                Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 10:
                            se8 se8Var28 = se8.WARN;
                            if (m23.a.compareTo(se8Var28) <= 0) {
                                Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 11:
                            se8 se8Var29 = se8.WARN;
                            if (m23.a.compareTo(se8Var29) <= 0) {
                                Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ei1Var2.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var30 = se8.WARN;
                            if (m23.a.compareTo(se8Var30) <= 0) {
                                Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) ei1Var2.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ei1Var2.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    if (!ki1Var.J) {
                        qe8 qe8Var4 = qe8.WARNING;
                        fi1 fi1Var2 = new fi1(qe8Var4, ki1Var, b3);
                        switch (iArr[qe8Var4.ordinal()]) {
                            case 1:
                                se8 se8Var31 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var31) <= 0) {
                                    Log.d(bjb.l(se8Var31, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) fi1Var2.b());
                                break;
                            case 3:
                                se8 se8Var32 = se8.WARN;
                                if (m23.a.compareTo(se8Var32) <= 0) {
                                    Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 4:
                                se8 se8Var33 = se8.INFO;
                                if (m23.a.compareTo(se8Var33) <= 0) {
                                    Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 5:
                                se8 se8Var34 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var34) <= 0) {
                                    Log.d(bjb.l(se8Var34, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) fi1Var2.b());
                                break;
                            case 7:
                                se8 se8Var35 = se8.INFO;
                                if (m23.a.compareTo(se8Var35) <= 0) {
                                    Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 8:
                                se8 se8Var36 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var36) <= 0) {
                                    Log.d(bjb.l(se8Var36, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 9:
                                se8 se8Var37 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var37) <= 0) {
                                    Log.d(bjb.l(se8Var37, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 10:
                                se8 se8Var38 = se8.WARN;
                                if (m23.a.compareTo(se8Var38) <= 0) {
                                    Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 11:
                                se8 se8Var39 = se8.WARN;
                                if (m23.a.compareTo(se8Var39) <= 0) {
                                    Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) fi1Var2.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var40 = se8.WARN;
                                if (m23.a.compareTo(se8Var40) <= 0) {
                                    Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) fi1Var2.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) fi1Var2.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        ki1Var.J = true;
                        ki1Var.r(ki1Var.I);
                        ki1Var.I = Math.min(ki1Var.I << 1, 900000L);
                        return;
                    }
                    qe8 qe8Var5 = qe8.WARNING;
                    ec ecVar = new ec(qe8Var5, b2);
                    switch (iArr[qe8Var5.ordinal()]) {
                        case 1:
                            se8 se8Var41 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var41) > 0) {
                                return;
                            }
                            strL = bjb.l(se8Var41, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            return;
                        case 3:
                            se8 se8Var42 = se8.WARN;
                            if (m23.a.compareTo(se8Var42) <= 0) {
                                Log.w(bjb.l(se8Var42, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 4:
                            se8 se8Var43 = se8.INFO;
                            if (m23.a.compareTo(se8Var43) <= 0) {
                                Log.i(bjb.l(se8Var43, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 5:
                            se8 se8Var44 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var44) > 0) {
                                return;
                            }
                            strL = bjb.l(se8Var44, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            return;
                        case 7:
                            se8 se8Var45 = se8.INFO;
                            if (m23.a.compareTo(se8Var45) <= 0) {
                                Log.i(bjb.l(se8Var45, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 8:
                            se8 se8Var46 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var46) > 0) {
                                return;
                            }
                            strL = bjb.l(se8Var46, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            break;
                        case 9:
                            se8 se8Var47 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var47) > 0) {
                                return;
                            }
                            strL = bjb.l(se8Var47, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            break;
                        case 10:
                            se8 se8Var48 = se8.WARN;
                            if (m23.a.compareTo(se8Var48) <= 0) {
                                Log.w(bjb.l(se8Var48, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 11:
                            se8 se8Var49 = se8.WARN;
                            if (m23.a.compareTo(se8Var49) <= 0) {
                                Log.w(bjb.l(se8Var49, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            return;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var50 = se8.WARN;
                            if (m23.a.compareTo(se8Var50) <= 0) {
                                Log.w(bjb.l(se8Var50, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                return;
                            }
                            return;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            return;
                        default:
                            qp3.c();
                            return;
                    }
                    Log.d(strL, str);
                    return;
                }
                return;
            case 2:
                ((GaugeManager) this.t).lambda$startCollectingGauges$2((String) this.u, (bd0) this.v);
                return;
            case 3:
                w1 w1Var = (w1) this.t;
                caa caaVar = (caa) this.u;
                gt5 gt5Var = (gt5) this.v;
                if (((caa) w1Var.v) == caaVar) {
                    ArrayList arrayList = (ArrayList) w1Var.t;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        gt5Var.j(obj);
                    }
                    return;
                }
                return;
            case 4:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.t;
                List<oag> list = (List) this.u;
                ah ahVar = (ah) this.v;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                for (oag oagVar : list) {
                    arrayList2.add(new k3b(oagVar.b().a(), bn1.N(oagVar)));
                }
                jk8.X(linkedHashMap, arrayList2);
                ahVar.j(linkedHashMap);
                return;
            case 5:
                vla vlaVar = (vla) this.t;
                eji ejiVar = (eji) this.u;
                ila ilaVar = (ila) this.v;
                ola olaVar = vlaVar.a;
                LinkedHashSet<String> linkedHashSetX0 = vbb.x0(olaVar);
                ArrayList arrayList3 = new ArrayList();
                for (String str20 : linkedHashSetX0) {
                    str20.getClass();
                    ila ilaVar2 = (ila) olaVar.b.get(str20);
                    if (ilaVar2 != null) {
                        arrayList3.add(ilaVar2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i20 = 0;
                while (i20 < size2) {
                    Object obj2 = arrayList3.get(i20);
                    i20++;
                    if (!((ila) obj2).a.equals(ilaVar != null ? ilaVar.a : null)) {
                        arrayList4.add(obj2);
                    }
                }
                p26 p26Var = (p26) ejiVar.e;
                int size3 = arrayList4.size();
                while (i2 < size3) {
                    Object obj3 = arrayList4.get(i2);
                    i2++;
                    p26Var.w((ila) obj3);
                }
                ((p26) ((vgl) ejiVar.g).t).p();
                return;
            case 6:
                qhi qhiVar = (qhi) this.t;
                ev5 ev5Var = (ev5) this.u;
                bd0 bd0Var = (bd0) this.v;
                mbb mbbVarT = nbb.t();
                mbbVarT.j();
                ((nbb) mbbVarT.t).v(ev5Var);
                qhiVar.d(mbbVarT, bd0Var);
                return;
            case 7:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.t;
                lx1 lx1Var = (lx1) this.u;
                et5 et5Var = (et5) this.v;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    lx1Var.a(et5Var.b());
                    return;
                } catch (Throwable th2) {
                    lx1Var.b(th2);
                    return;
                }
            default:
                ((f9j) this.t).loadUrl("javascript:" + ((String) this.u) + '(' + ql2.R0((ArrayList) this.v, ",", null, null, null, 62) + ')');
                return;
        }
    }
}
