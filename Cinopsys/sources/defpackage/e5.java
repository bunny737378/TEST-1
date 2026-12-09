package defpackage;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ e5(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0356  */
    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:193:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[LOOP:1: B:15:0x004b->B:195:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ja3, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.et5
    public final Object b() {
        d8e d8eVar;
        ci7 ci7Var;
        b1d b1dVar;
        yk7 yk7Var;
        int i;
        ListIterator listIterator;
        int iNextIndex;
        kd8 kd8VarB = 0;
        Object obj = null;
        boolean zBooleanValue = false;
        zBooleanValue = false;
        switch (this.q) {
            case 0:
                ((r78) this.t).f((AccessibilityManager) this.u);
                return woi.a;
            case 1:
                j1d j1dVar = (j1d) this.t;
                kb9 kb9Var = (kb9) this.u;
                if (j1dVar.q) {
                    kb9Var.c(0.0f);
                }
                return woi.a;
            case 2:
                np7 np7Var = (np7) this.t;
                return Float.valueOf(zsk.t((((Number) ((et5) this.u).b()).floatValue() - np7Var.e) / np7Var.f, 0.0f, 1.0f));
            case 3:
                return Boolean.valueOf(gt.h((gt) this.t, (KeyEvent) this.u));
            case 4:
                return Boolean.valueOf(gt.l((gt) this.t, (MotionEvent) this.u));
            case 5:
                gqd gqdVar = (gqd) this.t;
                pt ptVar = (pt) this.u;
                spd spdVar = gqdVar.w;
                spd spdVar2 = gqdVar.x;
                Float f = gqdVar.u;
                Float f2 = gqdVar.v;
                float fFloatValue = (spdVar == null || f == null) ? 0.0f : ((Number) spdVar.a.b()).floatValue() - f.floatValue();
                float fFloatValue2 = (spdVar2 == null || f2 == null) ? 0.0f : ((Number) spdVar2.a.b()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iY = ptVar.y(gqdVar.q);
                    ti tiVar = (ti) ptVar.o().b(ptVar.B);
                    if (tiVar != null) {
                        try {
                            b5 b5Var = ptVar.D;
                            if (b5Var != null) {
                                b5Var.a.setBoundsInScreen(ptVar.g(tiVar));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    ti tiVar2 = (ti) ptVar.o().b(ptVar.C);
                    if (tiVar2 != null) {
                        try {
                            b5 b5Var2 = ptVar.E;
                            if (b5Var2 != null) {
                                b5Var2.a.setBoundsInScreen(ptVar.g(tiVar2));
                            }
                            break;
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    ptVar.v.invalidate();
                    ti tiVar3 = (ti) ptVar.o().b(iY);
                    if (tiVar3 != null && (d8eVar = tiVar3.a) != null && (ci7Var = d8eVar.c) != null) {
                        if (spdVar != null) {
                            ptVar.G.j(iY, spdVar);
                        }
                        if (spdVar2 != null) {
                            ptVar.H.j(iY, spdVar2);
                        }
                        ptVar.u(ci7Var);
                    }
                }
                if (spdVar != null) {
                    gqdVar.u = (Float) spdVar.a.b();
                }
                if (spdVar2 != null) {
                    gqdVar.v = (Float) spdVar2.a.b();
                }
                return woi.a;
            case 6:
                t5h t5hVar = (t5h) this.t;
                pd8 pd8Var = (pd8) this.u;
                int i2 = t5hVar.b.c;
                pd8 pd8Var2 = t5hVar.a.l;
                if (pd8Var2 == null) {
                    kd8VarB = pd8Var.b(0);
                } else {
                    kd8VarB = pd8Var2.q.isEmpty() ? 0 : pd8Var2.b(0);
                    if (kd8VarB == 0) {
                        kd8VarB = pd8Var.b(0);
                    }
                }
                return x4h.b(leg.R0(i2, kd8VarB));
            case 7:
                ((o1d) this.t).q = ((et5) this.u).b();
                return woi.a;
            case 8:
                return d10.b((d10) this.t, (j1d) this.u);
            case 9:
                x95 x95Var = (x95) this.t;
                et5 et5Var = (et5) this.u;
                x95Var.a(true);
                et5Var.b();
                return woi.a;
            case 10:
                rgi rgiVar = (rgi) this.t;
                f4b f4bVar = rgiVar.c;
                ut5 ut5Var = (ut5) this.u;
                znk znkVar = rgiVar.a;
                Object objQ = znkVar.q();
                kr4 kr4Var = kr4.u;
                if (objQ == kr4Var && f4bVar.getValue() == kr4Var) {
                    zBooleanValue = ((Boolean) ut5Var.p(znkVar.q(), f4bVar.getValue())).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 11:
                ((gt5) this.t).j(ql2.D1((ArrayList) this.u));
                return woi.a;
            case 12:
                id0 id0Var = (id0) this.t;
                e4a e4aVar = (e4a) this.u;
                Set set = (Set) e4aVar.getValue();
                wv0 wv0Var = id0Var.a;
                e4aVar.setValue(set.contains(wv0Var.name()) ? cce.k0((Set) e4aVar.getValue(), wv0Var.name()) : cce.o0((Set) e4aVar.getValue(), wv0Var.name()));
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mg0 mg0Var = (mg0) this.t;
                dw6 dw6Var = (dw6) this.u;
                mg0Var.getClass();
                i53.A(e9e.r(mg0Var), null, null, new l6((byte) 2, (ja3) kd8VarB, (Object) mg0Var, (Object) dw6Var), 3);
                return woi.a;
            case 14:
                ((e4a) this.u).setValue((dw6) this.t);
                return woi.a;
            case 15:
                ((gt5) this.t).j((kf0) this.u);
                return woi.a;
            case 16:
                ((gt5) this.t).j((qub) this.u);
                return woi.a;
            case 17:
                ut5 ut5Var2 = (ut5) this.t;
                bu0 bu0Var = (bu0) this.u;
                bu0Var.getClass();
                hv hvVarA = dtk.a(512, 512, 0, 28);
                oy1 oy1Var = new oy1();
                z04 z04VarB = bv3.b(1.0f);
                eh7 eh7Var = eh7.q;
                fs fsVarA = gs.a(hvVarA);
                ny1 ny1Var = oy1Var.q;
                w04 w04Var = ny1Var.a;
                eh7 eh7Var2 = ny1Var.b;
                my1 my1Var = ny1Var.c;
                long j = ny1Var.d;
                ny1Var.a = z04VarB;
                ny1Var.b = eh7Var;
                ny1Var.c = fsVarA;
                ny1Var.d = 4899916395719950336L;
                fsVarA.j();
                d77.c(oy1Var, bu0Var, 0.0f);
                fsVarA.q();
                ny1Var.a = w04Var;
                ny1Var.b = eh7Var2;
                ny1Var.c = my1Var;
                ny1Var.d = j;
                ut5Var2.p(bu0Var, p37.b(hvVarA));
                return woi.a;
            case 18:
                ((gt5) this.t).j((wv0) this.u);
                return woi.a;
            case 19:
                gt5 gt5Var = (gt5) this.t;
                ck5 ck5Var = (ck5) this.u;
                gt5Var.j("");
                ck5.b(ck5Var);
                return woi.a;
            case 20:
                tme tmeVar = (tme) this.t;
                et5 et5Var2 = (et5) this.u;
                tmeVar.getClass();
                tmeVar.l(null, new bj9((String) kd8VarB, (byte) 22));
                et5Var2.b();
                return woi.a;
            case 21:
                ((tme) this.t).h((j31) this.u);
                return woi.a;
            case 22:
                nb1 nb1Var = (nb1) this.t;
                kb9 kb9Var2 = (kb9) this.u;
                boolean zA = nb1Var.d.a();
                float fH = kb9Var2.d.h();
                if (!zA) {
                    float fFloatValue3 = ((Number) nb1Var.d.b.d()).floatValue();
                    float fR = ul8.R(fH / 360.0f) * 360.0f;
                    fH = (zsk.t(fFloatValue3, 0.0f, 1.0f) * (fH - fR)) + fR;
                }
                return Float.valueOf(fH);
            case 23:
                ad1 ad1Var = (ad1) this.t;
                zc1 zc1Var = (zc1) this.u;
                u53 u53Var = ad1Var.a;
                synchronized (u53Var.c) {
                    if (u53Var.d.remove(zc1Var) && u53Var.d.isEmpty()) {
                        u53Var.d();
                    }
                    break;
                }
                return woi.a;
            case 24:
                return Boolean.valueOf(((Boolean) ((e4a) this.u).getValue()).booleanValue() && ((lp7) ((c9k) this.t)).c());
            case 25:
                c4h c4hVar = (c4h) this.t;
                e4a e4aVar2 = (e4a) this.u;
                if (!h5h.c(c4hVar.b, ((c4h) e4aVar2.getValue()).b) || !e77.i(c4hVar.c, ((c4h) e4aVar2.getValue()).c)) {
                    e4aVar2.setValue(c4hVar);
                }
                return woi.a;
            case 26:
                z4h z4hVar = (z4h) this.t;
                b40 b40Var = (b40) this.u;
                if (z4hVar != null) {
                    kzf kzfVar = z4hVar.c;
                    boolean zIsEmpty = kzfVar.isEmpty();
                    b40 b40Var2 = z4hVar.b;
                    if (zIsEmpty) {
                        b40Var = b40Var2;
                    } else {
                        ezg ezgVar = new ezg(b40Var2);
                        w2 w2Var = tl8.q(kzfVar).c;
                        int size = w2Var.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            ((gt5) w2Var.get(i3)).j(ezgVar);
                        }
                        b40Var = ezgVar.b;
                    }
                    z4hVar.b = b40Var;
                }
                return b40Var;
            case 27:
                et5 et5Var3 = (et5) this.t;
                gca gcaVar = (gca) this.u;
                if (et5Var3 != null && (b1dVar = (b1d) et5Var3.b()) != null) {
                    return b1dVar;
                }
                if (!gcaVar.q1().F) {
                    gcaVar = null;
                }
                if (gcaVar != null) {
                    return qgl.g(0L, d26.P(gcaVar.u));
                }
                return null;
            case 28:
                gck gckVar = (gck) this.t;
                UUID uuid = (UUID) this.u;
                WorkDatabase workDatabase = gckVar.c;
                workDatabase.getClass();
                workDatabase.o(new yt(gckVar, uuid, (byte) 4));
                pod.b(gckVar.b, gckVar.c, gckVar.e);
                return woi.a;
            default:
                ml7 ml7Var = (ml7) this.t;
                List list = (List) this.u;
                for (Object obj2 : ml7Var.h().p) {
                    yk7 yk7Var2 = (yk7) obj2;
                    if (((int) (yk7Var2.w & 4294967295L)) + ((int) (yk7Var2.v & 4294967295L)) > 0) {
                        obj = obj2;
                        yk7Var = (yk7) obj;
                        if (yk7Var != null) {
                            i = yk7Var.a;
                        } else {
                            i = 0;
                        }
                        listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                iNextIndex = -1;
                            } else if (((Number) listIterator.previous()).intValue() <= i) {
                                iNextIndex = listIterator.nextIndex();
                            }
                        }
                        return Integer.valueOf(iNextIndex >= 0 ? iNextIndex : 0);
                    }
                }
                yk7Var = (yk7) obj;
                if (yk7Var != null) {
                    i = yk7Var.a;
                } else {
                    i = 0;
                }
                listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (((Number) listIterator.previous()).intValue() <= i) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                return Integer.valueOf(iNextIndex >= 0 ? iNextIndex : 0);
        }
    }
}
