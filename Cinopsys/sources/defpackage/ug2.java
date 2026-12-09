package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ug2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ug2(v58 v58Var, lcc lccVar, float f) {
        this.q = (byte) 2;
        this.u = v58Var;
        this.v = lccVar;
        this.t = f;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strL;
        int i;
        int i2;
        int i3;
        byte b = this.q;
        float f = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                List list = (List) obj5;
                t5h t5hVar = (t5h) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ick.c(x13.j.a(eh7.q), ul8.N(-1316410428, new hm((nke) it.next(), f, t5hVar), uu5Var), uu5Var, 56);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                bgb bgbVar = (bgb) obj5;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    teb tebVar = bgbVar.c;
                    tebVar.getClass();
                    teb tebVar2 = bgbVar.c;
                    et5 et5Var = null;
                    String str = tebVar2 != null ? tebVar2.k : null;
                    String strG = tebVar2 != null ? dbb.G(tebVar2) : null;
                    String strE = dbb.E(tebVar);
                    String strD = dbb.D(tebVar);
                    Integer numB = dbb.B(tebVar);
                    Integer numO = dbb.O(tebVar);
                    if (numO == null) {
                        uu5Var2.i0(-1745113437);
                    } else {
                        uu5Var2.i0(-1745113436);
                        int iIntValue3 = numO.intValue();
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(iIntValue3);
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new pf(gt5Var, iIntValue3, (byte) 8);
                            uu5Var2.t0(objT);
                        }
                        et5Var = (et5) objT;
                    }
                    uu5Var2.r(false);
                    vbb.s(tebVar, str, strG, strE, strD, numB, et5Var, leg.J0(pr9.q, 0.0f, f + 56.0f + 0.0f, 0.0f, 0.0f, 13), uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            default:
                v58 v58Var = (v58) obj5;
                lcc lccVar = (lcc) obj4;
                rl7 rl7Var = (rl7) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                rl7Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var3.g(rl7Var) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean z = lccVar.C0;
                    boolean zG2 = ncc.g(lccVar);
                    switch (v58Var.ordinal()) {
                        case 0:
                            uu5Var3.i0(70664081);
                            strL = z ? cg5.l(uu5Var3, -2104361563, R.string.no_lists_yet_create, uu5Var3, false) : cg5.l(uu5Var3, -2104293332, R.string.no_lists_yet_read_only, uu5Var3, false);
                            uu5Var3.r(false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 1:
                        case 2:
                        case 4:
                            i = 70648080;
                            strL = cg5.l(uu5Var3, i, R.string.no_lists_yet_read_only, uu5Var3, false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 3:
                            uu5Var3.i0(70658357);
                            strL = zG2 ? cg5.l(uu5Var3, -2104542014, R.string.no_lists_yet_read_only, uu5Var3, false) : cg5.l(uu5Var3, -2104473659, R.string.no_smart_lists_hint, uu5Var3, false);
                            uu5Var3.r(false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 5:
                            i2 = 70672623;
                            i3 = R.string.smart_list_no_results;
                            strL = cg5.l(uu5Var3, i2, i3, uu5Var3, false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 6:
                            i2 = 70650512;
                            i3 = R.string.no_followed_lists_hint;
                            strL = cg5.l(uu5Var3, i2, i3, uu5Var3, false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 7:
                            i2 = 70674893;
                            i3 = R.string.no_liked_lists_hint;
                            strL = cg5.l(uu5Var3, i2, i3, uu5Var3, false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        case 8:
                            i = 70655952;
                            strL = cg5.l(uu5Var3, i, R.string.no_lists_yet_read_only, uu5Var3, false);
                            up4.a(strL, this.t, new k4b(rl7Var.a, rl7Var.b), null, uu5Var3, 0, 8);
                            break;
                        default:
                            throw q8k.g(70641818, uu5Var3, false);
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ ug2(Object obj, float f, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
        this.v = obj2;
    }
}
