package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class og3 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ qt5 y;

    public /* synthetic */ og3(m58 m58Var, boolean z, boolean z2, boolean z3, boolean z4, gt5 gt5Var, int i) {
        this.t = m58Var;
        this.u = z;
        this.v = z2;
        this.w = z3;
        this.x = z4;
        this.y = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        int i;
        uu5 uu5Var2;
        boolean z;
        int i2;
        int i3;
        byte b = this.q;
        boolean z2 = this.x;
        woi woiVar = woi.a;
        qt5 qt5Var = this.y;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                m58 m58Var = (m58) obj3;
                gt5 gt5Var = (gt5) qt5Var;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var3.b0();
                    return woiVar;
                }
                m58 m58Var2 = m58.w;
                m58 m58Var3 = m58.u;
                m58 m58Var4 = m58.t;
                boolean z3 = this.u;
                boolean z4 = this.v;
                if (z3) {
                    uu5Var3.i0(1699503816);
                    pw7 pw7VarW = bn1.w();
                    pw7VarW.add(m58Var4);
                    if (this.w) {
                        pw7VarW.add(m58Var3);
                    }
                    pw7VarW.add(m58.v);
                    pw7VarW.add(m58Var2);
                    pw7 pw7VarN = bn1.n(pw7VarW);
                    uu5Var3.i0(-1746283399);
                    ArrayList arrayList = new ArrayList(rl2.t0(pw7VarN, 10));
                    ListIterator listIterator = pw7VarN.listIterator(0);
                    while (true) {
                        ow7 ow7Var = (ow7) listIterator;
                        if (ow7Var.hasNext()) {
                            m58 m58Var5 = (m58) ow7Var.next();
                            arrayList.add(new k3b(m58Var5, ual.d0(jn4.R(m58Var5), uu5Var3)));
                        } else {
                            uu5Var3.r(false);
                            boolean zG = uu5Var3.g(gt5Var);
                            Object objT = uu5Var3.T();
                            if (zG || objT == a13.a) {
                                objT = new ln(gt5Var, (byte) 25);
                                uu5Var3.t0(objT);
                            }
                            in4.o(arrayList, m58Var, (gt5) objT, null, z4, uu5Var3, 3072, 16);
                            uu5Var = uu5Var3;
                            uu5Var.r(false);
                        }
                    }
                } else {
                    uu5Var = uu5Var3;
                    uu5Var.i0(1700028956);
                    k3b k3bVar = new k3b(m58Var4, ual.d0(jn4.R(m58Var4), uu5Var));
                    k3b k3bVar2 = new k3b(m58Var3, ual.d0(jn4.R(m58Var3), uu5Var));
                    if (!z2) {
                        k3bVar2 = null;
                    }
                    in4.m(ze0.M0(new k3b[]{k3bVar, k3bVar2, new k3b(m58Var2, ual.d0(jn4.R(m58Var2), uu5Var))}), m58Var, gt5Var, null, z4, null, uu5Var, 0, 40);
                    uu5Var.r(false);
                }
                int iOrdinal = m58Var.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.list_privacy_private_desc;
                } else if (iOrdinal == 1) {
                    i = R.string.list_privacy_link_desc;
                } else if (iOrdinal == 2) {
                    i = R.string.list_privacy_friends_desc;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.list_privacy_public_desc;
                }
                String strD0 = ual.d0(i, uu5Var);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                jn4.o((m58) obj3, this.u, this.v, this.w, this.x, (gt5) qt5Var, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                yth ythVar = (yth) obj3;
                et5 et5Var = (et5) qt5Var;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarE = bv3.e(pr9Var, null, 3);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarE);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    String str = ythVar.b;
                    boolean zX0 = xcg.X0(str);
                    boolean z5 = this.u;
                    boolean z6 = this.w;
                    if (zX0) {
                        uu5Var2 = uu5Var4;
                        z = z6;
                        uu5Var2.i0(1714301281);
                        uu5Var2.r(false);
                    } else {
                        uu5Var4.i0(1713999093);
                        cz1.C(op2.c(Long.valueOf(ythVar.a), str, uu5Var4), z6, ttf.f(pr9Var, 1.0f), z5 && !this.v, uu5Var4, 384);
                        z = z6;
                        uu5Var2 = uu5Var4;
                        uu5Var2.r(false);
                    }
                    euh euhVar = ythVar.n;
                    if (euhVar == null) {
                        uu5Var2.i0(1714335101);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1714335102);
                        hz1.i(euhVar, z5, leg.J0(pr9Var, 0.0f, !xcg.X0(str) ? 8.0f : 0.0f, 0.0f, 0.0f, 13), 0.0f, 0.0f, uu5Var2, 0, 24);
                        uu5Var2.r(false);
                    }
                    if (z2) {
                        uu5Var2.i0(1714654216);
                        if (z) {
                            i2 = 1714687727;
                            i3 = R.string.show_less;
                        } else {
                            i2 = 1714775023;
                            i3 = R.string.read_more;
                        }
                        String strL = cg5.l(uu5Var2, i2, i3, uu5Var2, false);
                        r4h.b(strL, ayc.q(leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), false, null, null, et5Var, 15), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var2, 1572864, 0, 131000);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1715214913);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ og3(yth ythVar, boolean z, boolean z2, boolean z3, boolean z4, et5 et5Var) {
        this.t = ythVar;
        this.u = z;
        this.v = z2;
        this.w = z3;
        this.x = z4;
        this.y = et5Var;
    }

    public /* synthetic */ og3(boolean z, m58 m58Var, gt5 gt5Var, boolean z2, boolean z3, boolean z4) {
        this.u = z;
        this.t = m58Var;
        this.y = gt5Var;
        this.v = z2;
        this.w = z3;
        this.x = z4;
    }
}
