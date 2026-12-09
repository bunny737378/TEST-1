package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zf implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ zf(wv0 wv0Var, boolean z, boolean z2, et5 et5Var, et5 et5Var2, int i) {
        this.q = (byte) 1;
        this.x = wv0Var;
        this.t = z;
        this.u = z2;
        this.v = et5Var;
        this.w = et5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        boolean z = this.u;
        boolean z2 = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                gri griVar = (gri) obj5;
                et5 et5Var = (et5) obj4;
                et5 et5Var2 = (et5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    u6e.o(ual.d0(griVar.f.intValue(), uu5Var), et5Var, ual.d0(z2 ? R.string.whats_new_copy_turn_on : R.string.whats_new_copy_add_service, uu5Var), et5Var2, this.u, null, 1200, uu5Var, 1572864, 32);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                u6e.t((wv0) obj5, this.t, this.u, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                et5 et5Var3 = (et5) obj4;
                et5 et5Var4 = (et5) obj3;
                sr9 sr9Var = (sr9) obj5;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    jw6 jw6VarB = cs4.y;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("AutoMirrored.Filled.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new x6b(15.41f, 16.59f));
                        arrayList.add(new w6b(10.83f, 12.0f));
                        arrayList.add(new e7b(4.58f, -4.59f));
                        arrayList.add(new w6b(14.0f, 6.0f));
                        arrayList.add(new e7b(-6.0f, 6.0f));
                        arrayList.add(new e7b(6.0f, 6.0f));
                        arrayList.add(new e7b(1.41f, -1.41f));
                        arrayList.add(t6b.c);
                        iw6.a(iw6Var, arrayList, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        cs4.y = jw6VarB;
                    }
                    us3.h(et5Var3, jw6VarB, bv3.A(R.string.m3c_date_picker_switch_to_previous_month, uu5Var2), null, this.t, uu5Var2, 0, 8);
                    jw6 jw6VarB2 = cs4.z;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new x6b(8.59f, 16.59f));
                        arrayList2.add(new w6b(13.17f, 12.0f));
                        arrayList2.add(new w6b(8.59f, 7.41f));
                        arrayList2.add(new w6b(10.0f, 6.0f));
                        arrayList2.add(new e7b(6.0f, 6.0f));
                        arrayList2.add(new e7b(-6.0f, 6.0f));
                        arrayList2.add(new e7b(-1.41f, -1.41f));
                        arrayList2.add(t6b.c);
                        iw6.a(iw6Var2, arrayList2, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        cs4.z = jw6VarB2;
                    }
                    us3.h(et5Var4, jw6VarB2, bv3.A(R.string.m3c_date_picker_switch_to_next_month, uu5Var2), sr9Var, this.u, uu5Var2, 0, 0);
                    uu5Var2.r(true);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                hi9.c((ne6) obj5, this.t, this.u, (sr9) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 4:
                b7a b7aVar = (b7a) obj5;
                id5 id5Var = (id5) obj4;
                ut5 ut5Var = (ut5) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    fcb.m(((wl2) lsf.a(z ? z2 ? b7aVar.b : b7aVar.e : b7aVar.g, id5Var, null, uu5Var3, 0, 12).getValue()).a, wki.a(10, uu5Var3), ut5Var, uu5Var3, 0);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                mbc.g((String) obj5, this.t, this.u, (ut5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            default:
                gt5 gt5Var = (gt5) obj5;
                vt5 vt5Var = (vt5) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    xhd xhdVarA2 = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var4, 54);
                    int iHashCode2 = Long.hashCode(uu5Var4.U);
                    scb scbVarM2 = uu5Var4.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, xhdVarA2);
                    tl8.P(akd.x, uu5Var4, scbVarM2);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF1);
                    if (gt5Var != null) {
                        uu5Var4.i0(-1983967268);
                        rs6.a((jw6) gt5Var.j(obj4), null, ttf.p(pr9Var, 18.0f), 0L, uu5Var4, 48, 8);
                        uu5Var4.r(false);
                    } else if (z2 && z) {
                        uu5Var4.i0(-1983843051);
                        rs6.a(ez1.t(), null, ttf.p(pr9Var, 18.0f), 0L, uu5Var4, 48, 8);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-1983742146);
                        uu5Var4.r(false);
                    }
                    r4h.b((String) vt5Var.g(obj4, uu5Var4, 0), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, h7e.h0(uu5Var4), uu5Var4, 0, 24960, 110590);
                    uu5Var4.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ zf(et5 et5Var, boolean z, et5 et5Var2, sr9 sr9Var, boolean z2) {
        this.q = (byte) 2;
        this.v = et5Var;
        this.t = z;
        this.w = et5Var2;
        this.x = sr9Var;
        this.u = z2;
    }

    public /* synthetic */ zf(gt5 gt5Var, Object obj, boolean z, boolean z2, vt5 vt5Var) {
        this.q = (byte) 6;
        this.x = gt5Var;
        this.v = obj;
        this.t = z;
        this.u = z2;
        this.w = vt5Var;
    }

    public /* synthetic */ zf(b7a b7aVar, boolean z, boolean z2, id5 id5Var, ut5 ut5Var) {
        this.q = (byte) 4;
        this.x = b7aVar;
        this.t = z;
        this.u = z2;
        this.v = id5Var;
        this.w = ut5Var;
    }

    public /* synthetic */ zf(gri griVar, et5 et5Var, boolean z, et5 et5Var2, boolean z2) {
        this.q = (byte) 0;
        this.x = griVar;
        this.v = et5Var;
        this.t = z;
        this.w = et5Var2;
        this.u = z2;
    }

    public /* synthetic */ zf(Object obj, boolean z, boolean z2, Object obj2, et5 et5Var, int i, byte b) {
        this.q = b;
        this.x = obj;
        this.t = z;
        this.u = z2;
        this.w = obj2;
        this.v = et5Var;
    }
}
