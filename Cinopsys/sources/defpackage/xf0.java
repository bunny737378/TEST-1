package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xf0 implements sg5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public xf0(cyf cyfVar, hc3 hc3Var, e4a e4aVar, Resources resources, mg0 mg0Var) {
        this.u = cyfVar;
        this.t = hc3Var;
        this.v = e4aVar;
        this.w = resources;
        this.x = mg0Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        String str;
        byte b = this.q;
        Object obj2 = this.v;
        Object obj3 = this.u;
        woi woiVar = woi.a;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                gg0 gg0Var = (gg0) obj;
                cyf cyfVar = (cyf) obj3;
                e4a e4aVar = (e4a) obj2;
                if (gg0Var instanceof eg0) {
                    hc3 hc3Var = (hc3) obj6;
                    Resources resources = (Resources) obj5;
                    mg0 mg0Var = (mg0) obj4;
                    eg0 eg0Var = (eg0) gg0Var;
                    dw6 dw6Var = eg0Var.a;
                    k2g.g(cyfVar, hc3Var, e4aVar, resources, mg0Var, dw6Var == dw6.t ? R.string.artwork_poster_set : R.string.artwork_backdrop_set, dw6Var, eg0Var.b, eg0Var.c);
                } else if (gg0Var instanceof dg0) {
                    hc3 hc3Var2 = (hc3) obj6;
                    Resources resources2 = (Resources) obj5;
                    mg0 mg0Var2 = (mg0) obj4;
                    dg0 dg0Var = (dg0) gg0Var;
                    dw6 dw6Var2 = dg0Var.a;
                    k2g.g(cyfVar, hc3Var2, e4aVar, resources2, mg0Var2, dw6Var2 == dw6.t ? R.string.artwork_poster_cleared : R.string.artwork_backdrop_cleared, dw6Var2, dg0Var.b, true);
                } else {
                    if (!(gg0Var instanceof fg0)) {
                        qp3.c();
                        return null;
                    }
                    u97 u97Var = (u97) e4aVar.getValue();
                    ja3 ja3Var2 = null;
                    if (u97Var != null) {
                        u97Var.l(null);
                    }
                    wxf wxfVar = (wxf) cyfVar.b.getValue();
                    if (wxfVar != null) {
                        ((zxf) wxfVar).a();
                    }
                    e4aVar.setValue(i53.A((hc3) obj6, null, null, new c0((Object) cyfVar, obj5, (Object) gg0Var, ja3Var2, (byte) 7), 3));
                }
                return woiVar;
            case 1:
                nm4 nm4Var = (nm4) obj;
                if (e77.i(nm4Var, lm4.a)) {
                    str = (String) obj2;
                } else {
                    if (!e77.i(nm4Var, km4.a)) {
                        if (e77.i(nm4Var, mm4.a)) {
                            str = (String) obj4;
                        } else if (!e77.i(nm4Var, jm4.a)) {
                            qp3.c();
                            return null;
                        }
                        return woiVar;
                    }
                    str = (String) obj5;
                }
                i53.A((hc3) obj6, null, null, new g93((cyf) obj3, str, null, (byte) 3), 3);
                return woiVar;
            default:
                th9 th9Var = (th9) ql2.N0(((Number) obj).intValue(), (List) obj3);
                if (th9Var != null) {
                    float f = h9c.a;
                    if (th9Var != ((lcc) ((e4a) obj2).getValue()).m0) {
                        ((yec) obj6).B(new mzb(th9Var));
                        h9c.x((e4a) obj4, false);
                    }
                    sh9 sh9VarL = h9c.L(th9Var);
                    if (sh9VarL != null) {
                        ((gt5) obj5).j(sh9VarL);
                    }
                }
                return woiVar;
        }
    }

    public xf0(String str, String str2, String str3, hc3 hc3Var, cyf cyfVar) {
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.t = hc3Var;
        this.u = cyfVar;
    }

    public xf0(List list, yec yecVar, gt5 gt5Var, e4a e4aVar, e4a e4aVar2) {
        this.u = list;
        this.t = yecVar;
        this.w = gt5Var;
        this.v = e4aVar;
        this.x = e4aVar2;
    }
}
