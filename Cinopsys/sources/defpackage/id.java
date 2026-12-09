package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class id {
    public static final qpb d = new qpb("action_button_order");
    public static final qpb e = new qpb("action_button_disabled");
    public static final qpb f = new qpb("action_button_quick_menu_order");
    public static final qpb g = new qpb("action_button_detail_screen_order");
    public static final qpb h = new qpb("action_button_quick_menu_disabled");
    public static final qpb i = new qpb("action_button_detail_screen_disabled");
    public final eo3 a;
    public final oyc b;
    public final oyc c;

    public id(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        fd fdVar = new fd(eo3Var.b(), this, (byte) 0);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(fdVar, gx3Var);
        List list = vc.a;
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, list);
        this.c = rn3.W(qgl.K(new fd(eo3Var.b(), this, (byte) 1), gx3Var), hc3Var, jy1Var, tp4.q);
    }

    public static Set a(String str) {
        if (str == null || xcg.X0(str)) {
            return tp4.q;
        }
        List<String> listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listM1) {
            pp6 pp6Var = uc.t;
            String string = xcg.y1(str2).toString();
            pp6Var.getClass();
            string.getClass();
            uc ucVar = (uc) uc.u.get(string);
            if (ucVar != null) {
                arrayList.add(ucVar);
            }
        }
        return ql2.D1(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        wc wcVar;
        if (la3Var instanceof wc) {
            wcVar = (wc) la3Var;
            int i2 = wcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                wcVar = new wc(this, la3Var);
            }
        } else {
            wcVar = new wc(this, la3Var);
        }
        Object obj = wcVar.v;
        int i3 = wcVar.x;
        if (i3 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 0);
            wcVar.x = 1;
            Object objE = jn4.E(this.a, xcVar, wcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(deb debVar, la3 la3Var) {
        yc ycVar;
        if (la3Var instanceof yc) {
            ycVar = (yc) la3Var;
            int i2 = ycVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ycVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ycVar = new yc(this, la3Var);
            }
        } else {
            ycVar = new yc(this, la3Var);
        }
        Object obj = ycVar.v;
        int i3 = ycVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            zc zcVar = new zc(debVar, ja3Var, (byte) 0);
            ycVar.x = 1;
            Object objE = jn4.E(this.a, zcVar, ycVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ArrayList arrayList, la3 la3Var) {
        ad adVar;
        if (la3Var instanceof ad) {
            adVar = (ad) la3Var;
            int i2 = adVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                adVar.x = i2 - Integer.MIN_VALUE;
            } else {
                adVar = new ad(this, la3Var);
            }
        } else {
            adVar = new ad(this, la3Var);
        }
        Object obj = adVar.v;
        int i3 = adVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            bd bdVar = new bd(arrayList, ja3Var, (byte) 0);
            adVar.x = 1;
            Object objE = jn4.E(this.a, bdVar, adVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
