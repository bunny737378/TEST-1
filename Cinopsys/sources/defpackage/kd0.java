package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kd0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ kd0(String str, boolean z, nx4 nx4Var) {
        this.q = (byte) 15;
        this.v = str;
        this.t = z;
        this.u = nx4Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        cz2 cz2VarN;
        byte b = this.q;
        byte b2 = 23;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hoe.r((id0) obj4, z, (String) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                hoe.q((qub) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                cz1.j((yth) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                yy1.a((hf0) obj4, z, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 4:
                x68 x68Var = (x68) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    List listO = bn1.O(new k3b(x68.t, ual.d0(R.string.movies, uu5Var)), new k3b(x68.u, ual.d0(R.string.shows, uu5Var)), new k3b(x68.v, ual.d0(R.string.anime, uu5Var)));
                    boolean zG = uu5Var.g(e4aVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new d6(e4aVar, (byte) 23);
                        uu5Var.t0(objT);
                    }
                    in4.m(listO, x68Var, (gt5) objT, null, !z, bn1.O(uh7.S(), qqh.f(), k2g.D()), uu5Var, 0, 8);
                    String strD0 = ual.d0(R.string.list_title_type_fixed, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                lt4.r((rt6) obj4, (String) obj3, z, (uu5) obj, nal.K(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                k2a.c((n58) obj4, z, (sr9) obj3, (uu5) obj, nal.K(49));
                break;
            case 7:
                Double d = (Double) obj4;
                ne6 ne6Var = (ne6) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    if (d != null || z) {
                        uu5Var2.i0(334846061);
                        cz2VarN = ul8.N(-2012669961, new t31((Object) ne6Var, z, (Object) d, (byte) 3), uu5Var2);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(335549854);
                        uu5Var2.r(false);
                        cz2VarN = null;
                    }
                    xg7.s(3072, 1, cz2VarN, ul8.N(-1971973538, new t6(ne6Var, b2), uu5Var2), uu5Var2, null, ne6Var.a);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                uh7.c((nx4) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                uh7.p((qh9) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                uh7.v((sui) obj4, (sr9) obj3, z, (uu5) obj, nal.K(385));
                break;
            case 11:
                ((Integer) obj2).getClass();
                q7b.h((qgc) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                f5d.a((e5d) obj4, z, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                vbb.k((ne6) obj4, z, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                syd.y((sud) obj4, z, (wv0) obj3, (uu5) obj, nal.K(1));
                break;
            case 15:
                String str = (String) obj3;
                nx4 nx4Var = (nx4) obj4;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else if (str == null || str.length() == 0) {
                    uu5Var3.i0(-230261347);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-230716861);
                    hv6 hv6Var = new hv6((Context) uu5Var3.k(st.b));
                    hv6Var.c = str;
                    z6e.y(hv6Var.a(), this.t, nx4Var.b, ttf.d(pr9.q, 1.0f), uu5Var3, 27648);
                    uu5Var3.r(false);
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((x5e) obj4).b(nal.K(3073), (cz2) obj3, (uu5) obj, z);
                break;
            case 17:
                ((Integer) obj2).getClass();
                p7e.a((sr9) obj4, (cz2) obj3, (uu5) obj, nal.K(49), z ? 1 : 0);
                break;
            case 18:
                ((Integer) obj2).getClass();
                a7e.X((wv0) obj4, z, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                a7e.m((mx3) obj4, z, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 20:
                gt5 gt5Var = (gt5) obj3;
                wne wneVar = (wne) obj;
                String str2 = (String) obj2;
                fa0 fa0Var = (fa0) ((CinopsysApp) obj4).q.getValue();
                fa0Var.getClass();
                String str3 = ((vr) fa0Var.k3.getValue()).b().a;
                if (gt5Var != null) {
                    gt5Var.j(new sje(wneVar, z, str3, str2));
                }
                break;
            case 21:
                ((Integer) obj2).getClass();
                w8g.a((zd9) obj4, (cz2) obj3, (uu5) obj, nal.K(49), z ? 1 : 0);
                break;
            case 22:
                ((Integer) obj2).getClass();
                h6e.Q((eu0) obj4, z, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                jlg.d((h66) obj4, (wv0) obj3, z, (uu5) obj, nal.K(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                z6e.D(z, (xad) obj4, (z2h) obj3, (uu5) obj, nal.K(519));
                break;
            case 25:
                ((Integer) obj2).getClass();
                rqh.k((String) obj3, z, (t5h) obj4, (uu5) obj, nal.K(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                xuh.j((c8k) obj4, (l7k) obj3, z, (uu5) obj, nal.K(65));
                break;
            default:
                ((Integer) obj2).getClass();
                xuh.h((b8k) obj4, (l7k) obj3, z, (uu5) obj, nal.K(65));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kd0(Object obj, cz2 cz2Var, int i, int i2, byte b) {
        this.q = b;
        this.u = obj;
        this.v = cz2Var;
        this.t = i2;
    }

    public /* synthetic */ kd0(Object obj, Object obj2, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
    }

    public /* synthetic */ kd0(Object obj, Object obj2, boolean z, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
    }

    public /* synthetic */ kd0(Object obj, boolean z, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
    }

    public /* synthetic */ kd0(Double d, boolean z, ne6 ne6Var) {
        this.q = (byte) 7;
        this.u = d;
        this.t = z;
        this.v = ne6Var;
    }

    public /* synthetic */ kd0(String str, boolean z, t5h t5hVar, int i) {
        this.q = (byte) 25;
        this.v = str;
        this.t = z;
        this.u = t5hVar;
    }

    public /* synthetic */ kd0(boolean z, xad xadVar, z2h z2hVar, int i) {
        this.q = (byte) 24;
        this.t = z;
        this.u = xadVar;
        this.v = z2hVar;
    }
}
