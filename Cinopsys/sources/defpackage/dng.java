package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dng implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ dng(e4a e4aVar, gt5 gt5Var, fui fuiVar) {
        this.q = (byte) 9;
        this.v = e4aVar;
        this.u = gt5Var;
        this.t = fuiVar;
    }

    /* JADX WARN: Code duplicated, block: B:362:0x0964  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v166, types: [ya3] */
    /* JADX WARN: Type inference failed for: r14v0, types: [ja3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object, java.util.List, mx6] */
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
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        a40 a40Var;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        u4h u4hVar;
        u4h u4hVar2;
        v4h v4hVar;
        v4h v4hVar2;
        u4h u4hVar3;
        u4h u4hVar4;
        v4h v4hVar3;
        v4h v4hVar4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        j27 j27Var;
        boolean z;
        byte b = this.q;
        byte b2 = 23;
        byte b3 = 3;
        byte b4 = 2;
        ?? r14 = 0;
        c4h c4hVar = null;
        r14 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        Object obj3 = this.u;
        Object obj4 = this.v;
        byte b5 = 0;
        final byte b6 = 1;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj2;
                gt5 gt5Var = (gt5) obj3;
                wv0 wv0Var = (wv0) obj;
                wv0Var.getClass();
                if (e77.i(((Map) ((e4a) obj4).getValue()).get(wv0Var), Boolean.TRUE)) {
                    et5Var.b();
                } else {
                    gt5Var.j(wv0Var);
                }
                return woiVar;
            case 1:
                j1d j1dVar = (j1d) obj2;
                a40 a40Var2 = (a40) obj3;
                f2g f2gVar = (f2g) obj4;
                a40 a40Var3 = (a40) obj;
                if (j1dVar.q) {
                    Object obj5 = a40Var3.a;
                    int i = a40Var3.c;
                    int i2 = a40Var3.b;
                    if ((obj5 instanceof f2g) && i2 == a40Var2.b && i == a40Var2.c) {
                        if (f2gVar == null) {
                            f2gVar = new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65535);
                        }
                        a40Var = new a40(i2, i, f2gVar);
                    } else {
                        a40Var = a40Var3;
                    }
                } else {
                    a40Var = a40Var3;
                }
                j1dVar.q = a40Var2.equals(a40Var3);
                return a40Var;
            case 2:
                ya3 ya3Var = (ya3) obj3;
                m4h m4hVar = (m4h) ((o1d) obj4).q;
                c4h c4hVarE0 = ((oj8) obj2).e0((List) obj);
                if (m4hVar != null) {
                    m4hVar.a(null, c4hVarE0);
                }
                ya3Var.j(c4hVarE0);
                return woiVar;
            case 3:
                x1h x1hVar = (x1h) obj3;
                j1d j1dVar2 = (j1d) obj4;
                m2h m2hVar = (m2h) obj;
                byte b7 = 28;
                switch (((nd7) obj2).ordinal()) {
                    case 0:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (!h5h.d(m2hVar.f)) {
                                boolean zF = m2hVar.f();
                                long j = m2hVar.f;
                                if (!zF) {
                                    int iF = h5h.f(j);
                                    m2hVar.q(iF, iF);
                                } else {
                                    int iG = h5h.g(j);
                                    m2hVar.q(iG, iG);
                                }
                            } else {
                                m2hVar.i();
                            }
                        }
                        break;
                    case 1:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (!h5h.d(m2hVar.f)) {
                                boolean zF2 = m2hVar.f();
                                long j2 = m2hVar.f;
                                if (!zF2) {
                                    int iG2 = h5h.g(j2);
                                    m2hVar.q(iG2, iG2);
                                } else {
                                    int iF2 = h5h.f(j2);
                                    m2hVar.q(iF2, iF2);
                                }
                            } else {
                                m2hVar.m();
                            }
                        }
                        break;
                    case 2:
                        g5h g5hVar = m2hVar.e;
                        g5hVar.a = null;
                        b40 b40Var = m2hVar.g;
                        String str = b40Var.t;
                        String str2 = b40Var.t;
                        if (str.length() > 0) {
                            if (!m2hVar.f()) {
                                g5hVar.a = null;
                                if (str2.length() > 0 && (numE = m2hVar.e()) != null) {
                                    int iIntValue = numE.intValue();
                                    m2hVar.q(iIntValue, iIntValue);
                                }
                            } else {
                                g5hVar.a = null;
                                if (str2.length() > 0 && (numD = m2hVar.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    m2hVar.q(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        g5h g5hVar2 = m2hVar.e;
                        g5hVar2.a = null;
                        b40 b40Var2 = m2hVar.g;
                        String str3 = b40Var2.t;
                        String str4 = b40Var2.t;
                        if (str3.length() > 0) {
                            if (!m2hVar.f()) {
                                g5hVar2.a = null;
                                if (str4.length() > 0 && (numD2 = m2hVar.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    m2hVar.q(iIntValue3, iIntValue3);
                                }
                            } else {
                                g5hVar2.a = null;
                                if (str4.length() > 0 && (numE2 = m2hVar.e()) != null) {
                                    int iIntValue4 = numE2.intValue();
                                    m2hVar.q(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        m2hVar.j();
                        break;
                    case 5:
                        m2hVar.l();
                        break;
                    case 6:
                        m2hVar.o();
                        break;
                    case 7:
                        m2hVar.n();
                        break;
                    case 8:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (!m2hVar.f()) {
                                m2hVar.n();
                            } else {
                                m2hVar.o();
                            }
                        }
                        break;
                    case 9:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (!m2hVar.f()) {
                                m2hVar.o();
                            } else {
                                m2hVar.n();
                            }
                        }
                        break;
                    case 10:
                        if (m2hVar.g.t.length() > 0 && (u4hVar = m2hVar.c) != null) {
                            int iG3 = m2hVar.g(u4hVar, -1);
                            m2hVar.q(iG3, iG3);
                        }
                        break;
                    case 11:
                        if (m2hVar.g.t.length() > 0 && (u4hVar2 = m2hVar.c) != null) {
                            int iG4 = m2hVar.g(u4hVar2, 1);
                            m2hVar.q(iG4, iG4);
                        }
                        break;
                    case 12:
                    case 48:
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (m2hVar.g.t.length() > 0 && (v4hVar = m2hVar.i) != null) {
                            int iH = m2hVar.h(v4hVar, -1);
                            m2hVar.q(iH, iH);
                        }
                        break;
                    case 14:
                        if (m2hVar.g.t.length() > 0 && (v4hVar2 = m2hVar.i) != null) {
                            int iH2 = m2hVar.h(v4hVar2, 1);
                            m2hVar.q(iH2, iH2);
                        }
                        break;
                    case 15:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            m2hVar.q(0, 0);
                        }
                        break;
                    case 16:
                        m2hVar.e.a = null;
                        b40 b40Var3 = m2hVar.g;
                        if (b40Var3.t.length() > 0) {
                            int length = b40Var3.t.length();
                            m2hVar.q(length, length);
                        }
                        break;
                    case 17:
                        x1hVar.b.a(false);
                        break;
                    case 18:
                        x1hVar.b.o();
                        break;
                    case 19:
                        x1hVar.b.c();
                        break;
                    case 20:
                        List listA = m2hVar.a(new f9g((byte) 21));
                        if (listA != null) {
                            x1hVar.a(listA);
                        }
                        break;
                    case 21:
                        List listA2 = m2hVar.a(new f9g((byte) 22));
                        if (listA2 != null) {
                            x1hVar.a(listA2);
                        }
                        break;
                    case 22:
                        List listA3 = m2hVar.a(new f9g(b2));
                        if (listA3 != null) {
                            x1hVar.a(listA3);
                        }
                        break;
                    case 23:
                        List listA4 = m2hVar.a(new f9g((byte) 24));
                        if (listA4 != null) {
                            x1hVar.a(listA4);
                        }
                        break;
                    case 24:
                        List listA5 = m2hVar.a(new f9g((byte) 25));
                        if (listA5 != null) {
                            x1hVar.a(listA5);
                        }
                        break;
                    case 25:
                        List listA6 = m2hVar.a(new f9g((byte) 26));
                        if (listA6 != null) {
                            x1hVar.a(listA6);
                        }
                        break;
                    case 26:
                        m2hVar.e.a = null;
                        b40 b40Var4 = m2hVar.g;
                        if (b40Var4.t.length() > 0) {
                            m2hVar.q(0, b40Var4.t.length());
                        }
                        break;
                    case 27:
                        m2hVar.i();
                        m2hVar.p();
                        break;
                    case 28:
                        m2hVar.m();
                        m2hVar.p();
                        break;
                    case 29:
                        if (m2hVar.g.t.length() > 0 && (u4hVar3 = m2hVar.c) != null) {
                            int iG5 = m2hVar.g(u4hVar3, -1);
                            m2hVar.q(iG5, iG5);
                        }
                        m2hVar.p();
                        break;
                    case 30:
                        if (m2hVar.g.t.length() > 0 && (u4hVar4 = m2hVar.c) != null) {
                            int iG6 = m2hVar.g(u4hVar4, 1);
                            m2hVar.q(iG6, iG6);
                        }
                        m2hVar.p();
                        break;
                    case 31:
                        if (m2hVar.g.t.length() > 0 && (v4hVar3 = m2hVar.i) != null) {
                            int iH3 = m2hVar.h(v4hVar3, -1);
                            m2hVar.q(iH3, iH3);
                        }
                        m2hVar.p();
                        break;
                    case 32:
                        if (m2hVar.g.t.length() > 0 && (v4hVar4 = m2hVar.i) != null) {
                            int iH4 = m2hVar.h(v4hVar4, 1);
                            m2hVar.q(iH4, iH4);
                        }
                        m2hVar.p();
                        break;
                    case 33:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            m2hVar.q(0, 0);
                        }
                        m2hVar.p();
                        break;
                    case 34:
                        m2hVar.e.a = null;
                        b40 b40Var5 = m2hVar.g;
                        if (b40Var5.t.length() > 0) {
                            int length2 = b40Var5.t.length();
                            m2hVar.q(length2, length2);
                        }
                        m2hVar.p();
                        break;
                    case 35:
                        g5h g5hVar3 = m2hVar.e;
                        g5hVar3.a = null;
                        b40 b40Var6 = m2hVar.g;
                        String str5 = b40Var6.t;
                        String str6 = b40Var6.t;
                        if (str5.length() > 0) {
                            if (m2hVar.f()) {
                                g5hVar3.a = null;
                                if (str6.length() > 0 && (numE3 = m2hVar.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    m2hVar.q(iIntValue5, iIntValue5);
                                }
                            } else {
                                g5hVar3.a = null;
                                if (str6.length() > 0 && (numD3 = m2hVar.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    m2hVar.q(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        m2hVar.p();
                        break;
                    case 36:
                        g5h g5hVar4 = m2hVar.e;
                        g5hVar4.a = null;
                        b40 b40Var7 = m2hVar.g;
                        String str7 = b40Var7.t;
                        String str8 = b40Var7.t;
                        if (str7.length() > 0) {
                            if (m2hVar.f()) {
                                g5hVar4.a = null;
                                if (str8.length() > 0 && (numD4 = m2hVar.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    m2hVar.q(iIntValue7, iIntValue7);
                                }
                            } else {
                                g5hVar4.a = null;
                                if (str8.length() > 0 && (numE4 = m2hVar.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    m2hVar.q(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        m2hVar.p();
                        break;
                    case 37:
                        m2hVar.j();
                        m2hVar.p();
                        break;
                    case 38:
                        m2hVar.l();
                        m2hVar.p();
                        break;
                    case 39:
                        m2hVar.o();
                        m2hVar.p();
                        break;
                    case 40:
                        m2hVar.n();
                        m2hVar.p();
                        break;
                    case 41:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (m2hVar.f()) {
                                m2hVar.o();
                            } else {
                                m2hVar.n();
                            }
                        }
                        m2hVar.p();
                        break;
                    case 42:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            if (m2hVar.f()) {
                                m2hVar.n();
                            } else {
                                m2hVar.o();
                            }
                        }
                        m2hVar.p();
                        break;
                    case 43:
                        m2hVar.e.a = null;
                        if (m2hVar.g.t.length() > 0) {
                            long j3 = m2hVar.f;
                            int i3 = h5h.c;
                            int i4 = (int) (j3 & 4294967295L);
                            m2hVar.q(i4, i4);
                        }
                        break;
                    case 44:
                        if (!x1hVar.e) {
                            x1hVar.a(bn1.N(new dv2("\n", 1)));
                        } else {
                            j1dVar2.q = x1hVar.a.x.t.r.b(x1hVar.k);
                        }
                        break;
                    case 45:
                        if (!x1hVar.e) {
                            x1hVar.a(bn1.N(new dv2("\t", 1)));
                        } else {
                            j1dVar2.q = false;
                        }
                        break;
                    case 46:
                        x1hVar.h.a(c4h.a(m2hVar.h, m2hVar.g, m2hVar.f, 4));
                        koi koiVar = x1hVar.h;
                        j27 j27Var2 = koiVar.a;
                        if (j27Var2 != null && (j27Var = (j27) j27Var2.t) != null) {
                            koiVar.a = j27Var;
                            koiVar.c -= ((c4h) j27Var2.u).a.t.length();
                            koiVar.b = new j27(koiVar.b, (c4h) j27Var2.u, b7);
                            r14 = (c4h) j27Var.u;
                        }
                        if (r14 != 0) {
                            x1hVar.j.j(r14);
                        }
                        break;
                    case 47:
                        koi koiVar2 = x1hVar.h;
                        j27 j27Var3 = koiVar2.b;
                        if (j27Var3 != null) {
                            koiVar2.b = (j27) j27Var3.t;
                            c4h c4hVar2 = (c4h) j27Var3.u;
                            koiVar2.a = new j27(koiVar2.a, c4hVar2, b7);
                            koiVar2.c = c4hVar2.a.t.length() + koiVar2.c;
                            c4hVar = (c4h) j27Var3.u;
                        }
                        if (c4hVar != null) {
                            x1hVar.j.j(c4hVar);
                        }
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                return woiVar;
            case 4:
                z2h z2hVar = (z2h) obj2;
                final hc3 hc3Var = (hc3) obj3;
                Context context = (Context) obj4;
                nzg nzgVar = (nzg) obj;
                nzgVar.a();
                p3a p3aVar = nzgVar.a;
                b0h b0hVar = b0h.Autofill;
                boolean z2 = (h5h.d(z2hVar.l().b) || !z2hVar.h() || z2hVar.g == null) ? false : true;
                final t2h t2hVar = new t2h(z2hVar, r14, b6);
                final byte b8 = 0;
                et5 et5Var2 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b9 = b8;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = t2hVar;
                        hc3 hc3Var2 = hc3Var;
                        switch (b9) {
                            case 0:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources = context.getResources();
                byte b9 = 27;
                hyd hydVar = new hyd(et5Var2, (Object) r14, b9);
                if (z2) {
                    p3aVar.b(new a0h(o7g.b, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, hydVar));
                }
                b0h b0hVar2 = b0h.Autofill;
                boolean z3 = (h5h.d(z2hVar.l().b) || z2hVar.g == null) ? false : true;
                final t2h t2hVar2 = new t2h(z2hVar, r14, b4);
                final byte b10 = 0;
                et5 et5Var3 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b11 = b10;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = t2hVar2;
                        hc3 hc3Var2 = hc3Var;
                        switch (b11) {
                            case 0:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources2 = context.getResources();
                hyd hydVar2 = new hyd(et5Var3, (Object) r14, b9);
                if (z3) {
                    p3aVar.b(new a0h(o7g.c, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, hydVar2));
                }
                b0h b0hVar3 = b0h.Autofill;
                boolean z4 = z2hVar.h() && ((Boolean) z2hVar.w.getValue()).booleanValue() && z2hVar.g != null;
                final t2h t2hVar3 = new t2h(z2hVar, r14, b3);
                final byte b11 = 0;
                et5 et5Var4 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b12 = b11;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = t2hVar3;
                        hc3 hc3Var2 = hc3Var;
                        switch (b12) {
                            case 0:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var2, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources3 = context.getResources();
                hyd hydVar3 = new hyd(et5Var4, (Object) r14, b9);
                if (z4) {
                    p3aVar.b(new a0h(o7g.d, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, hydVar3));
                }
                b0h b0hVar4 = b0h.Autofill;
                boolean z5 = h5h.e(z2hVar.l().b) != z2hVar.l().a.t.length();
                d3h d3hVar = new d3h(z2hVar, (byte) 0);
                d3h d3hVar2 = new d3h(z2hVar, (byte) 1);
                Resources resources4 = context.getResources();
                hyd hydVar4 = new hyd(d3hVar2, d3hVar, b9);
                if (z5) {
                    p3aVar.b(new a0h(o7g.e, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, hydVar4));
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    b0h b0hVar5 = b0h.Autofill;
                    boolean z6 = z2hVar.h() && h5h.d(z2hVar.l().b);
                    d3h d3hVar3 = new d3h(z2hVar, b4);
                    Resources resources5 = context.getResources();
                    hyd hydVar5 = new hyd(d3hVar3, (Object) r14, b9);
                    if (z6) {
                        p3aVar.b(new a0h(b0hVar5.q, resources5.getString(b0hVar5.t), b0hVar5.u, hydVar5));
                    }
                }
                nzgVar.a();
                return woiVar;
            case 5:
                n1d n1dVar = (n1d) obj2;
                s3h s3hVar = (s3h) obj3;
                n1dVar.q = l7e.a(s3hVar.l().c());
                ((n1d) obj4).q = 0L;
                s3hVar.x(true);
                dh7 dh7VarR = s3hVar.r();
                bjb.w(dh7VarR != null ? dh7VarR.e(0L) : 9205357640488583168L, s3hVar.n);
                s3hVar.C(y66.q, n1dVar.q);
                return woiVar;
            case 6:
                s3h s3hVar2 = (s3h) obj3;
                b1h b1hVar = (b1h) obj4;
                rma rmaVar = (rma) obj;
                ((ghe) obj2).b();
                boolean z7 = s3hVar2.i;
                w4h w4hVar = s3hVar2.b;
                if (z7 && s3hVar2.h) {
                    b1hVar.b();
                    if (s3hVar2.a.f().u.length() > 0) {
                        s3hVar2.y(true);
                    }
                    s3hVar2.z(c6h.q);
                    s3hVar2.v(q6e.C(w4hVar, w4hVar.b(rmaVar.a)));
                }
                return woiVar;
            case 7:
                s3h s3hVar3 = (s3h) obj2;
                final hc3 hc3Var2 = (hc3) obj3;
                Context context2 = (Context) obj4;
                nzg nzgVar2 = (nzg) obj;
                nzgVar2.a();
                p3a p3aVar2 = nzgVar2.a;
                b0h b0hVar6 = b0h.Autofill;
                boolean z8 = !h5h.d(s3hVar3.a.f().v) && s3hVar3.n();
                final u3h u3hVar = new u3h(s3hVar3, null, b5);
                et5 et5Var5 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b12 = b6;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = u3hVar;
                        hc3 hc3Var3 = hc3Var2;
                        switch (b12) {
                            case 0:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources6 = context2.getResources();
                c6h c6hVar = c6h.q;
                ja3 ja3Var = null;
                gyb gybVar = new gyb((Object) et5Var5, (Object) ja3Var, (Object) s3hVar3, (Object) c6hVar, (byte) 15);
                if (z8) {
                    p3aVar2.b(new a0h(o7g.b, resources6.getString(R.string.cut), R.attr.actionModeCutDrawable, gybVar));
                }
                b0h b0hVar7 = b0h.Autofill;
                boolean zD = h5h.d(s3hVar3.a.f().v);
                final u3h u3hVar2 = new u3h(s3hVar3, ja3Var, b6);
                et5 et5Var6 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b12 = b6;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = u3hVar2;
                        hc3 hc3Var3 = hc3Var2;
                        switch (b12) {
                            case 0:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources7 = context2.getResources();
                gyb gybVar2 = new gyb((Object) et5Var6, (Object) ja3Var, (Object) s3hVar3, (Object) c6hVar, (byte) 15);
                if (!zD) {
                    p3aVar2.b(new a0h(o7g.c, resources7.getString(R.string.copy), R.attr.actionModeCopyDrawable, gybVar2));
                }
                b0h b0hVar8 = b0h.Autofill;
                if (!s3hVar3.n()) {
                    z = false;
                } else if (s3hVar3.y.t) {
                    z = true;
                } else {
                    b1h b1hVar2 = s3hVar3.m;
                    if (b1hVar2 != null) {
                        b1hVar2.b();
                    }
                    z = false;
                }
                final u3h u3hVar3 = new u3h(s3hVar3, ja3Var, b4);
                et5 et5Var7 = new et5() { // from class: c3h
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b12 = b6;
                        woi woiVar2 = woi.a;
                        lc3 lc3Var = lc3.v;
                        gt5 gt5Var2 = u3hVar3;
                        hc3 hc3Var3 = hc3Var2;
                        switch (b12) {
                            case 0:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 2, null, gt5Var2), 1);
                                break;
                            default:
                                i53.A(hc3Var3, null, lc3Var, new m41((byte) 3, null, gt5Var2), 1);
                                break;
                        }
                        return woiVar2;
                    }
                };
                Resources resources8 = context2.getResources();
                gyb gybVar3 = new gyb((Object) et5Var7, (Object) ja3Var, (Object) s3hVar3, (Object) c6hVar, (byte) 15);
                if (z) {
                    p3aVar2.b(new a0h(o7g.d, resources8.getString(R.string.paste), R.attr.actionModePasteDrawable, gybVar3));
                }
                b0h b0hVar9 = b0h.Autofill;
                egi egiVar = s3hVar3.a;
                boolean z9 = h5h.e(egiVar.f().v) != egiVar.f().u.length();
                we1 we1Var = new we1(s3hVar3, (byte) 7);
                we1 we1Var2 = new we1(s3hVar3, (byte) 8);
                Resources resources9 = context2.getResources();
                gyb gybVar4 = new gyb((Object) we1Var2, (Object) we1Var, (Object) s3hVar3, (Object) c6h.u, (byte) 15);
                if (z9) {
                    p3aVar2.b(new a0h(o7g.e, resources9.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, gybVar4));
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    b0h b0hVar10 = b0h.Autofill;
                    boolean z10 = s3hVar3.n() && h5h.d(s3hVar3.a.f().v);
                    we1 we1Var3 = new we1(s3hVar3, (byte) 9);
                    Resources resources10 = context2.getResources();
                    gyb gybVar5 = new gyb((Object) we1Var3, (Object) ja3Var, (Object) s3hVar3, (Object) c6hVar, (byte) 15);
                    if (z10) {
                        p3aVar2.b(new a0h(b0hVar10.q, resources10.getString(b0hVar10.t), b0hVar10.u, gybVar5));
                    }
                }
                nzgVar2.a();
                return woiVar;
            case 8:
                bch bchVar = (bch) obj2;
                ech echVar = (ech) obj3;
                ((kd4) obj).getClass();
                bchVar.b(echVar, obj4);
                return new jch(bchVar, echVar, obj4, b6);
            default:
                e4a e4aVar = (e4a) obj4;
                fui fuiVar = (fui) obj2;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                ?? r1 = ((aui) e4aVar.getValue()).a;
                mn7Var.u0(((k0) r1).b(), new pyd(new w4i((byte) 20), r1, b2), new jne(r1, (byte) 14), new cz2(802480018, true, new ov1((List) r1, (gt5) obj3, (Object) fuiVar, (Object) e4aVar, (byte) 26)));
                if (((aui) e4aVar.getValue()).c) {
                    mn7.t0(mn7Var, null, f81.b0, 3);
                }
                if (((aui) e4aVar.getValue()).k) {
                    mn7.t0(mn7Var, null, new cz2(1032095555, true, new old(fuiVar, (byte) 12)), 3);
                }
                return woiVar;
        }
    }

    public /* synthetic */ dng(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
