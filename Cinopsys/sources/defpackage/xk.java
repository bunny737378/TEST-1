package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xk implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ xk(int i, int i2, gt5 gt5Var) {
        this.q = (byte) 0;
        this.t = i;
        this.u = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        final int i = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dbg.x(i, nal.K(1), (gt5) obj3, (uu5) obj);
                break;
            case 1:
                ((Integer) obj2).getClass();
                dq4.c((ued) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                nn7 nn7Var = (nn7) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    t67 t67VarC = nn7Var.b.u.c(i);
                    ((kn7) t67VarC.c).c.n(nn7Var.c, Integer.valueOf(i - t67VarC.a), uu5Var, 0);
                }
                break;
            case 3:
                po7 po7Var = (po7) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    t67 t67VarC2 = po7Var.b.u.c(i);
                    ((no7) t67VarC2.c).d.n(qo7.a, Integer.valueOf(i - t67VarC2.a), uu5Var2, 6);
                }
                break;
            case 4:
                jw6 jw6Var = (jw6) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    Object objT = uu5Var3.T();
                    if (objT == a13.a) {
                        objT = new nwb((byte) 20);
                        uu5Var3.t0(objT);
                    }
                    rn3.b(jw6Var, null, (gt5) objT, null, "layoutIconTransition", null, ul8.N(1001607573, new wt5() { // from class: s3c
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            jw6 jw6Var2 = (jw6) obj5;
                            uu5 uu5Var4 = (uu5) obj6;
                            int iIntValue4 = ((Integer) obj7).intValue();
                            ((m00) obj4).getClass();
                            jw6Var2.getClass();
                            if ((iIntValue4 & 48) == 0) {
                                iIntValue4 |= uu5Var4.g(jw6Var2) ? 32 : 16;
                            }
                            if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                uu5Var4.i0(1753489787);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode = Long.hashCode(uu5Var4.U);
                                scb scbVarM = uu5Var4.m();
                                pr9 pr9Var = pr9.q;
                                sr9 sr9VarF0 = v7h.f0(uu5Var4, pr9Var);
                                u03.d.getClass();
                                uu5Var4.m0();
                                if (uu5Var4.T) {
                                    uu5Var4.l(ci7.l0);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(akd.y, uu5Var4, wa9VarC);
                                tl8.P(akd.x, uu5Var4, scbVarM);
                                tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                                tl8.K(uu5Var4);
                                tl8.P(akd.w, uu5Var4, sr9VarF0);
                                int i2 = (iIntValue4 >> 3) & 14;
                                rs6.a(jw6Var2, null, tl8.F(pr9Var, 0.0f, 1.0f), wl2.c(0.4f, -72057594037927936L), uu5Var4, i2 | 432, 0);
                                rs6.a(jw6Var2, ual.d0(i, uu5Var4), null, ((pl8) uu5Var4.k(sl8.a)).a.s, uu5Var4, i2, 4);
                                uu5Var4.r(true);
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var3), uu5Var3, 1597824, 42);
                }
                break;
            case 5:
                ((mzf) obj3).put(Integer.valueOf(i), new k3b((cf4) obj, (cf4) obj2));
                break;
            case 6:
                g4d g4dVar = (g4d) obj3;
                r4d r4dVar = (r4d) obj;
                r4dVar.getClass();
                ((o2f) obj2).getClass();
                int i2 = g4dVar.n.get();
                int i3 = this.t;
                if (i2 == i3) {
                    i53.A(g4dVar.e, null, null, new b96(g4dVar, i3, r4dVar, null, (byte) 3), 3);
                }
                break;
            case 7:
                Map map = (Map) obj3;
                j56 j56Var = (j56) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                j56Var.getClass();
                if (zBooleanValue) {
                    map.put(Integer.valueOf(i), j56Var);
                } else if (map.get(Integer.valueOf(i)) == j56Var) {
                    map.remove(Integer.valueOf(i));
                }
                break;
            default:
                ((Integer) obj2).intValue();
                g9h.g((lke) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xk(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }
}
