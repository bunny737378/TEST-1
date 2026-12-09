package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bug {
    public final wv0 a;
    public final utg b;
    public final ew0 c;
    public final gw0 d;
    public final zsg e;
    public final ef8 f;

    public bug(wv0 wv0Var, utg utgVar, ew0 ew0Var, gw0 gw0Var, zsg zsgVar) {
        wv0Var.getClass();
        utgVar.getClass();
        ew0Var.getClass();
        gw0Var.getClass();
        zsgVar.getClass();
        this.a = wv0Var;
        this.b = utgVar;
        this.c = ew0Var;
        this.d = gw0Var;
        this.e = zsgVar;
        this.f = new ef8("SyncQueueWriter");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(wv0 wv0Var, List list, la3 la3Var) {
        ytg ytgVar;
        ArrayList arrayList;
        List list2;
        wv0 wv0Var2 = wv0Var;
        String str = this.f.a;
        if (la3Var instanceof ytg) {
            ytgVar = (ytg) la3Var;
            int i = ytgVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ytgVar.A = i - Integer.MIN_VALUE;
            } else {
                ytgVar = new ytg(this, la3Var);
            }
        } else {
            ytgVar = new ytg(this, la3Var);
        }
        Object obj = ytgVar.y;
        int i2 = ytgVar.A;
        ja3 ja3Var = null;
        byte b = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = ytgVar.x;
                d26.N(obj);
                return new Integer(arrayList.size());
            }
            list2 = ytgVar.w;
            wv0Var2 = ytgVar.v;
            d26.N(obj);
            leg.X0(str, null, "Skipping batch enqueue — " + wv0Var2 + " not authed (size=" + list2.size() + ")", false);
            return new Integer(0);
        }
        d26.N(obj);
        wv0 wv0Var3 = this.a;
        if (wv0Var2 != wv0Var3) {
            int size = list.size();
            StringBuilder sb = new StringBuilder("Skipping batch enqueue — backend=");
            sb.append(wv0Var2);
            sb.append(" no longer active (current=");
            sb.append(wv0Var3);
            sb.append(", size=");
            leg.X0(str, null, bjb.r(sb, size, ")"), false);
            return new Integer(0);
        }
        if (list.isEmpty()) {
            return new Integer(0);
        }
        wv0Var2.getClass();
        boolean zB = this.c.b(wv0Var2);
        Object obj2 = jc3.q;
        if (zB) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                vtg vtgVar = (vtg) obj3;
                if (this.d.f(wv0Var2, vtgVar.l(), vtgVar.j())) {
                    arrayList2.add(obj3);
                }
            }
            int size2 = list.size() - arrayList2.size();
            if (size2 > 0) {
                int size3 = arrayList2.size();
                StringBuilder sb2 = new StringBuilder("Filtered ");
                sb2.append(size2);
                sb2.append(" unsupported ops for ");
                sb2.append(wv0Var2);
                sb2.append(" (kept ");
                leg.X0(str, null, bjb.r(sb2, size3, ")"), false);
            }
            if (arrayList2.isEmpty()) {
                return new Integer(0);
            }
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
            int size4 = arrayList2.size();
            int i3 = 0;
            while (i3 < size4) {
                Object obj4 = arrayList2.get(i3);
                i3++;
                arrayList3.add(c((vtg) obj4));
            }
            ytgVar.v = null;
            ytgVar.w = null;
            ytgVar.x = arrayList2;
            ytgVar.A = 2;
            utg utgVar = this.b;
            Object objM0 = leg.M0(ytgVar, new ttg(b, ja3Var, utgVar, arrayList3), utgVar.a, false, true);
            if (objM0 != obj2) {
                objM0 = woi.a;
            }
            if (objM0 != obj2) {
                arrayList = arrayList2;
                return new Integer(arrayList.size());
            }
        } else {
            ytgVar.v = wv0Var2;
            ytgVar.w = list;
            ytgVar.A = 1;
            if (d(wv0Var2, ytgVar) != obj2) {
                list2 = list;
                leg.X0(str, null, "Skipping batch enqueue — " + wv0Var2 + " not authed (size=" + list2.size() + ")", false);
                return new Integer(0);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (d(r11, r1) != r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f4, code lost:
    
        if (defpackage.leg.M0(r1, new defpackage.rzd((byte) 29, r8, (java.lang.Object) r10, (java.lang.Object) r11), r10.a, false, true) == r2) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wv0 r11, defpackage.vtg r12, defpackage.ja3 r13) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bug.b(wv0, vtg, ja3):java.lang.Object");
    }

    public final vtg c(vtg vtgVar) {
        if (vtgVar.l() != rmg.u || vtgVar.r() != null) {
            return vtgVar;
        }
        gu3 gu3Var = gu3.a;
        String strB = gu3.B();
        wh9 wh9VarJ = vtgVar.j();
        String strB2 = vtgVar.b();
        StringBuilder sb = new StringBuilder("ADD_HISTORY for ");
        sb.append(wh9VarJ);
        sb.append(" ");
        sb.append(strB2);
        sb.append(" had no watched_at; freezing it at ");
        leg.X0(this.f.a, null, tb2.q(sb, strB, " so a retry cannot mint a second play"), false);
        return vtg.a(vtgVar, null, strB, 261631);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(wv0 wv0Var, ja3 ja3Var) {
        aug augVar;
        if (ja3Var instanceof aug) {
            augVar = (aug) ja3Var;
            int i = augVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                augVar.y = i - Integer.MIN_VALUE;
            } else {
                augVar = new aug(this, ja3Var);
            }
        } else {
            augVar = new aug(this, ja3Var);
        }
        Object objG = augVar.w;
        int i2 = augVar.y;
        woi woiVar = woi.a;
        zsg zsgVar = this.e;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objG);
            augVar.v = wv0Var;
            augVar.y = 1;
            objG = zsgVar.G(wv0Var, augVar);
            if (objG != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objG);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wv0Var = augVar.v;
        d26.N(objG);
        if (!((Boolean) objG).booleanValue()) {
            augVar.v = null;
            augVar.y = 2;
            if (zsgVar.J(wv0Var, augVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
