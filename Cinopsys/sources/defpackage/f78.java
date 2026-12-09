package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f78 extends p4 {
    public Object A(l7k l7kVar, int i, ja3 ja3Var) {
        String string = l7kVar.a.getString(R.string.widget_movie_watchlist_label);
        string.getClass();
        return string;
    }

    @Override // defpackage.p4
    public final /* bridge */ /* synthetic */ void c(Object obj, uu5 uu5Var) {
        v((a58) obj, uu5Var, 0);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.p4
    public final Object o(Context context, int i, la3 la3Var) {
        e78 e78Var;
        int i2;
        Object obj;
        Context context2;
        l7k l7kVar;
        l7k l7kVar2;
        Context context3;
        int i3;
        List list;
        AppWidgetManager appWidgetManager;
        int i4;
        Object objA;
        List list2;
        int i5;
        l7k l7kVar3;
        l7k l7kVar4;
        Bundle appWidgetOptions;
        boolean z;
        if (la3Var instanceof e78) {
            e78Var = (e78) la3Var;
            int i6 = e78Var.D;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                e78Var.D = i6 - Integer.MIN_VALUE;
            } else {
                e78Var = new e78(this, la3Var);
            }
        } else {
            e78Var = new e78(this, la3Var);
        }
        Object obj2 = e78Var.B;
        int i7 = e78Var.D;
        Object obj3 = jc3.q;
        try {
            try {
                if (i7 == 0) {
                    d26.N(obj2);
                    e78Var.v = context;
                    i2 = i;
                    e78Var.z = i2;
                    e78Var.D = 1;
                    Object objC = l7k.k.c(context, e78Var);
                    if (objC != obj3) {
                        obj = objC;
                        context2 = context;
                    }
                    return obj3;
                }
                if (i7 == 1) {
                    int i8 = e78Var.z;
                    context2 = e78Var.v;
                    d26.N(obj2);
                    obj = obj2;
                    i2 = i8;
                } else {
                    if (i7 == 2) {
                        i3 = e78Var.z;
                        l7kVar2 = e78Var.w;
                        context3 = e78Var.v;
                        try {
                            d26.N(obj2);
                            list = (List) obj2;
                        } catch (Exception e) {
                            e = e;
                            leg.g0(xf2.a.a, bjb.D(r1d.a(getClass()).d(), " failed to load its rows"), e);
                            list = mp4.q;
                        }
                        appWidgetManager = AppWidgetManager.getInstance(context3);
                        if (appWidgetManager != null || (appWidgetOptions = appWidgetManager.getAppWidgetOptions(i3)) == null) {
                            i4 = 0;
                        } else {
                            i4 = appWidgetOptions.getInt("appWidgetMinWidth", 0);
                        }
                        e78Var.v = null;
                        e78Var.w = l7kVar2;
                        e78Var.x = list;
                        e78Var.y = l7kVar2;
                        e78Var.z = i3;
                        e78Var.A = i4;
                        e78Var.D = 3;
                        objA = A(l7kVar2, i3, e78Var);
                        if (objA != obj3) {
                            list2 = list;
                            i5 = i4;
                            obj2 = objA;
                            l7kVar3 = l7kVar2;
                            l7kVar4 = l7kVar3;
                        }
                        return obj3;
                    }
                    if (i7 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i5 = e78Var.A;
                    l7k l7kVar5 = e78Var.y;
                    List list3 = e78Var.x;
                    l7kVar3 = e78Var.w;
                    d26.N(obj2);
                    l7kVar4 = l7kVar5;
                    list2 = list3;
                }
                String str = (String) obj2;
                String strY = y();
                String strW = w(l7kVar3);
                boolean zX = x();
                if (1 <= i5 || i5 >= 230) {
                    z = false;
                } else {
                    z = true;
                }
                return new a58(l7kVar4, str, strY, strW, list2, zX, z);
                e78Var.v = context2;
                e78Var.w = l7kVar;
                e78Var.z = i2;
                e78Var.D = 2;
                Object objZ = z(l7kVar, i2, e78Var);
                if (objZ != obj3) {
                    l7kVar2 = l7kVar;
                    context3 = context2;
                    i3 = i2;
                    obj2 = objZ;
                    list = (List) obj2;
                    appWidgetManager = AppWidgetManager.getInstance(context3);
                    if (appWidgetManager != null) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                    }
                    e78Var.v = null;
                    e78Var.w = l7kVar2;
                    e78Var.x = list;
                    e78Var.y = l7kVar2;
                    e78Var.z = i3;
                    e78Var.A = i4;
                    e78Var.D = 3;
                    objA = A(l7kVar2, i3, e78Var);
                    if (objA != obj3) {
                        list2 = list;
                        i5 = i4;
                        obj2 = objA;
                        l7kVar3 = l7kVar2;
                        l7kVar4 = l7kVar3;
                        String str2 = (String) obj2;
                        String strY2 = y();
                        String strW2 = w(l7kVar3);
                        boolean zX2 = x();
                        if (1 <= i5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        return new a58(l7kVar4, str2, strY2, strW2, list2, zX2, z);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                l7kVar2 = l7kVar;
                context3 = context2;
                i3 = i2;
                leg.g0(xf2.a.a, bjb.D(r1d.a(getClass()).d(), " failed to load its rows"), e);
                list = mp4.q;
            }
            l7kVar = (l7k) obj;
            return obj3;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final void v(a58 a58Var, uu5 uu5Var, int i) {
        a58Var.getClass();
        uu5Var.k0(-462285283);
        int i2 = (uu5Var.i(a58Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            xuh.g(a58Var, uu5Var, i2 & 14);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(this, a58Var, i, (byte) 18);
        }
    }

    public String w(l7k l7kVar) {
        l7kVar.getClass();
        String string = l7kVar.a.getString(R.string.widget_empty_movie_watchlist);
        string.getClass();
        return string;
    }

    public boolean x() {
        return this instanceof i1a;
    }

    public String y() {
        return "cinopsys://progress/movies/watchlist";
    }

    public abstract Object z(l7k l7kVar, int i, ja3 ja3Var);
}
