package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class bri extends p4 {
    public static final bri c = new bri((byte) 3);
    public static final utf d = utf.a;

    public static final int x(String str, Bundle bundle) {
        if (bundle == null) {
            return 160;
        }
        int i = bundle.getInt(str, 0);
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 160;
    }

    @Override // defpackage.p4
    public final /* bridge */ /* synthetic */ void c(Object obj, uu5 uu5Var) {
        v((wqi) obj, uu5Var, 0);
    }

    @Override // defpackage.p4
    public final wtf k() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0157  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.p4
    public final Object o(Context context, int i, la3 la3Var) {
        ari ariVar;
        int i2;
        Object objC;
        l7k l7kVar;
        int i3;
        float f;
        float f2;
        float f3;
        int i4;
        Iterable iterable;
        l7k l7kVar2;
        l7k l7kVar3;
        Context context2 = context;
        if (la3Var instanceof ari) {
            ariVar = (ari) la3Var;
            int i5 = ariVar.E;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ariVar.E = i5 - Integer.MIN_VALUE;
            } else {
                ariVar = new ari(this, la3Var);
            }
        } else {
            ariVar = new ari(this, la3Var);
        }
        Object objQ = ariVar.C;
        int i6 = ariVar.E;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i6 == 0) {
                d26.N(objQ);
                ariVar.v = context2;
                i2 = i;
                ariVar.x = i2;
                ariVar.E = 1;
                objC = l7k.k.c(context2, ariVar);
                if (objC != jc3Var) {
                }
                return jc3Var;
            }
            if (i6 == 1) {
                int i7 = ariVar.x;
                Context context3 = ariVar.v;
                d26.N(objQ);
                i2 = i7;
                context2 = context3;
                objC = objQ;
            } else {
                if (i6 == 2) {
                    f3 = ariVar.B;
                    f2 = ariVar.A;
                    f = ariVar.z;
                    i3 = ariVar.y;
                    i4 = ariVar.x;
                    l7kVar = ariVar.w;
                    try {
                        d26.N(objQ);
                        iterable = (List) objQ;
                    } catch (Exception e) {
                        e = e;
                        leg.g0(xqi.a.a, "Up Next failed to load its shows", e);
                        iterable = mp4.q;
                    }
                    float f4 = f3;
                    float f5 = f2;
                    int i8 = i3;
                    int i9 = i4;
                    l7kVar2 = l7kVar;
                    float f6 = f;
                    List listQ1 = ql2.q1(iterable, i8);
                    vb6 vb6Var = new vb6(l7kVar2, f6, f4, f5, null);
                    ariVar.v = null;
                    ariVar.w = l7kVar2;
                    ariVar.x = i9;
                    ariVar.y = i8;
                    ariVar.z = f6;
                    ariVar.A = f5;
                    ariVar.B = f4;
                    ariVar.E = 3;
                    ef8 ef8Var = xf2.a;
                    objQ = bv3.q(ariVar, new c0((byte) 21, ja3Var, listQ1, vb6Var));
                    if (objQ != jc3Var) {
                        l7kVar3 = l7kVar2;
                    }
                    return jc3Var;
                }
                if (i6 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l7k l7kVar4 = ariVar.w;
                d26.N(objQ);
                l7kVar3 = l7kVar4;
            }
            Context context4 = l7kVar3.a;
            String string = context4.getString(R.string.widget_up_next_label);
            string.getClass();
            String string2 = context4.getString(R.string.widget_empty_shows_progress);
            string2.getClass();
            String string3 = context4.getString(R.string.widget_mark_as_watched);
            string3.getClass();
            return new wqi(l7kVar3, string, string2, (List) objQ, string3);
            l7kVar = (l7k) objC;
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context2);
            Bundle appWidgetOptions = appWidgetManager != null ? appWidgetManager.getAppWidgetOptions(i2) : null;
            List listO = bn1.O(qsh.z(x("appWidgetMinWidth", appWidgetOptions), x("appWidgetMaxHeight", appWidgetOptions)), qsh.z(x("appWidgetMaxWidth", appWidgetOptions), x("appWidgetMinHeight", appWidgetOptions)));
            Iterator it = listO.iterator();
            if (!it.hasNext()) {
                w46.b();
                return null;
            }
            vqi vqiVar = (vqi) it.next();
            i3 = vqiVar.a * vqiVar.b;
            while (it.hasNext()) {
                vqi vqiVar2 = (vqi) it.next();
                int i10 = vqiVar2.a * vqiVar2.b;
                if (i3 < i10) {
                    i3 = i10;
                }
            }
            f = ((vqi) ql2.K0(listO)).c;
            float f7 = ((vqi) ql2.K0(listO)).d;
            float f8 = context2.getResources().getDisplayMetrics().density;
            try {
                iqh iqhVarE = l7kVar.g.e();
                w4i w4iVar = new w4i((byte) 17);
                ariVar.v = null;
                ariVar.w = l7kVar;
                ariVar.x = i2;
                ariVar.y = i3;
                ariVar.z = f;
                ariVar.A = f7;
                ariVar.B = f8;
                ariVar.E = 2;
                Object objA = iqhVarE.a(false, i3, w4iVar, ariVar);
                if (objA != jc3Var) {
                    f2 = f7;
                    f3 = f8;
                    i4 = i2;
                    objQ = objA;
                    iterable = (List) objQ;
                    float f9 = f3;
                    float f10 = f2;
                    int i11 = i3;
                    int i12 = i4;
                    l7kVar2 = l7kVar;
                    float f11 = f;
                    List listQ2 = ql2.q1(iterable, i11);
                    vb6 vb6Var2 = new vb6(l7kVar2, f11, f9, f10, null);
                    ariVar.v = null;
                    ariVar.w = l7kVar2;
                    ariVar.x = i12;
                    ariVar.y = i11;
                    ariVar.z = f11;
                    ariVar.A = f10;
                    ariVar.B = f9;
                    ariVar.E = 3;
                    ef8 ef8Var2 = xf2.a;
                    objQ = bv3.q(ariVar, new c0((byte) 21, ja3Var, listQ2, vb6Var2));
                    if (objQ != jc3Var) {
                        l7kVar3 = l7kVar2;
                        Context context5 = l7kVar3.a;
                        String string4 = context5.getString(R.string.widget_up_next_label);
                        string4.getClass();
                        String string5 = context5.getString(R.string.widget_empty_shows_progress);
                        string5.getClass();
                        String string6 = context5.getString(R.string.widget_mark_as_watched);
                        string6.getClass();
                        return new wqi(l7kVar3, string4, string5, (List) objQ, string6);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                f2 = f7;
                f3 = f8;
                i4 = i2;
                leg.g0(xqi.a.a, "Up Next failed to load its shows", e);
                iterable = mp4.q;
            }
            return jc3Var;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final void v(wqi wqiVar, uu5 uu5Var, int i) {
        wqi wqiVar2;
        wqiVar.getClass();
        uu5Var.k0(241008074);
        int i2 = (uu5Var.g(wqiVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            l7k l7kVar = wqiVar.a;
            Context context = (Context) uu5Var.k(v13.b);
            long j = ((ff4) uu5Var.k(v13.a)).a;
            vqi vqiVarZ = qsh.z((int) ff4.b(j), (int) ff4.a(j));
            wqiVar2 = wqiVar;
            cz1.g(wj7.Z(cz1.T(k2g.t(a7e.K0(tx5.a), new cx(l7kVar.c)), 16.0f), 6.0f, 10.0f), ul8.N(-1036237420, new tg0((Object) vqiVarZ, (Object) wqiVar2, (Object) context, (Object) l7kVar, (Object) ql2.q1(wqiVar.d, vqiVarZ.a * vqiVarZ.b), (byte) 22), uu5Var), uu5Var, 3072);
        } else {
            wqiVar2 = wqiVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(this, wqiVar2, i, (byte) 5);
        }
    }

    public final void w(zhd zhdVar, yqi yqiVar, wqi wqiVar, float f, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(645016943);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(zhdVar) : uu5Var.i(zhdVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(yqiVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(wqiVar) : uu5Var.i(wqiVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.d(f) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            cz1.g(wj7.Z(zhd.a(), 4.0f, 0.0f), ul8.N(383331385, new cn4(yqiVar, f, wqiVar.a, wqiVar), uu5Var), uu5Var, 3072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12((Object) this, (Object) zhdVar, (Object) yqiVar, (Object) wqiVar, f, i, (byte) 6);
        }
    }
}
