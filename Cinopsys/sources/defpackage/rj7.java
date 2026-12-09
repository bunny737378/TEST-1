package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rj7 {
    public static final Map a = jk8.S(new k3b(vj7.v, Integer.valueOf(R.layout.glance_text)), new k3b(vj7.w, Integer.valueOf(R.layout.glance_list)), new k3b(vj7.x, Integer.valueOf(R.layout.glance_check_box)), new k3b(vj7.y, Integer.valueOf(R.layout.glance_check_box_backport)), new k3b(vj7.z, Integer.valueOf(R.layout.glance_button)), new k3b(vj7.J, Integer.valueOf(R.layout.glance_swtch)), new k3b(vj7.K, Integer.valueOf(R.layout.glance_swtch_backport)), new k3b(vj7.A, Integer.valueOf(R.layout.glance_frame)), new k3b(vj7.L, Integer.valueOf(R.layout.glance_image_crop)), new k3b(vj7.O, Integer.valueOf(R.layout.glance_image_crop_decorative)), new k3b(vj7.M, Integer.valueOf(R.layout.glance_image_fit)), new k3b(vj7.P, Integer.valueOf(R.layout.glance_image_fit_decorative)), new k3b(vj7.N, Integer.valueOf(R.layout.glance_image_fill_bounds)), new k3b(vj7.Q, Integer.valueOf(R.layout.glance_image_fill_bounds_decorative)), new k3b(vj7.B, Integer.valueOf(R.layout.glance_linear_progress_indicator)), new k3b(vj7.C, Integer.valueOf(R.layout.glance_circular_progress_indicator)), new k3b(vj7.D, Integer.valueOf(R.layout.glance_vertical_grid_one_column)), new k3b(vj7.E, Integer.valueOf(R.layout.glance_vertical_grid_two_columns)), new k3b(vj7.F, Integer.valueOf(R.layout.glance_vertical_grid_three_columns)), new k3b(vj7.G, Integer.valueOf(R.layout.glance_vertical_grid_four_columns)), new k3b(vj7.H, Integer.valueOf(R.layout.glance_vertical_grid_five_columns)), new k3b(vj7.I, Integer.valueOf(R.layout.glance_vertical_grid_auto_fit)), new k3b(vj7.R, Integer.valueOf(R.layout.glance_radio_button)), new k3b(vj7.S, Integer.valueOf(R.layout.glance_radio_button_backport)));
    public static final int b;
    public static final int c;

    static {
        int size = hv5.f.size();
        b = size;
        c = Build.VERSION.SDK_INT >= 31 ? hv5.h : hv5.h / size;
    }

    public static final b5d a(xgi xgiVar, vx5 vx5Var, int i) {
        Map mapSingletonMap;
        Context context = xgiVar.a;
        Integer numValueOf = Integer.valueOf(R.id.rootStubId);
        int i2 = Build.VERSION.SDK_INT;
        sj7 sj7Var = sj7.q;
        if (i2 >= 31) {
            short s = hv5.h;
            if (i >= s) {
                ds.g(bjb.i(s, i, "Index of the root view cannot be more than ", ", currently "));
                return null;
            }
            ztf ztfVar = new ztf(sj7Var, sj7Var);
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), hv5.g + i);
            u8k u8kVar = (u8k) vx5Var.a(av6.y, null);
            if (u8kVar != null) {
                h8e.n(remoteViews, u8kVar, R.id.rootView);
            }
            nb6 nb6Var = (nb6) vx5Var.a(av6.z, null);
            if (nb6Var != null) {
                h8e.m(remoteViews, nb6Var, R.id.rootView);
            }
            if (i2 >= 33) {
                remoteViews.removeAllViews(R.id.rootView);
            }
            if (i2 >= 33) {
                mapSingletonMap = np4.q;
            } else {
                Map mapSingletonMap2 = Collections.singletonMap(ztfVar, numValueOf);
                mapSingletonMap2.getClass();
                mapSingletonMap = Collections.singletonMap(0, mapSingletonMap2);
                mapSingletonMap.getClass();
            }
            return new b5d(remoteViews, new t27(R.id.rootView, 0, 2, mapSingletonMap));
        }
        int i3 = b * i;
        short s2 = hv5.h;
        if (i3 >= s2) {
            w46.d(s2 / 4, i, ", currently ", "Index of the root view cannot be more than ");
            return null;
        }
        u8k u8kVar2 = (u8k) vx5Var.a(av6.w, null);
        u74 u74Var = o74.a;
        u74 u74Var2 = u8kVar2 != null ? u8kVar2.a : u74Var;
        nb6 nb6Var2 = (nb6) vx5Var.a(av6.x, null);
        if (nb6Var2 != null) {
            u74Var = nb6Var2.a;
        }
        f74 f74Var = f74.a;
        boolean zEquals = u74Var2.equals(f74Var);
        sj7 sj7Var2 = sj7.v;
        sj7 sj7Var3 = zEquals ? sj7Var2 : sj7Var;
        if (!u74Var.equals(f74Var)) {
            sj7Var2 = sj7Var;
        }
        sj7 sj7Var4 = sj7.t;
        sj7 sj7Var5 = sj7Var3 == sj7Var4 ? sj7Var : sj7Var3;
        if (sj7Var2 != sj7Var4) {
            sj7Var = sj7Var2;
        }
        ztf ztfVar2 = new ztf(sj7Var5, sj7Var);
        Integer num = (Integer) hv5.f.get(ztfVar2);
        if (num != null) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), i3 + hv5.g + num.intValue());
            Map mapSingletonMap3 = Collections.singletonMap(ztfVar2, numValueOf);
            mapSingletonMap3.getClass();
            Map mapSingletonMap4 = Collections.singletonMap(0, mapSingletonMap3);
            mapSingletonMap4.getClass();
            return new b5d(remoteViews2, new t27(0, 0, 3, mapSingletonMap4));
        }
        throw new IllegalStateException("Cannot find root element for size [" + sj7Var3 + ", " + sj7Var2 + ']');
    }

    public static final t27 b(RemoteViews remoteViews, xgi xgiVar, vj7 vj7Var, int i, vx5 vx5Var, qm qmVar, sm smVar) {
        int iIntValue;
        int i2 = 10;
        if (i > 10) {
            Log.e("GlanceAppWidget", "Truncated " + vj7Var + " container from " + i + " to 10 elements", new IllegalArgumentException(vj7Var + " container cannot have more than 10 elements"));
        } else {
            i2 = i;
        }
        Integer numF = f(vj7Var, vx5Var);
        if (numF != null) {
            iIntValue = numF.intValue();
        } else {
            t63 t63Var = (t63) hv5.a.get(new u63(vj7Var, i2, qmVar, smVar));
            Integer numValueOf = t63Var != null ? Integer.valueOf(t63Var.a) : null;
            if (numValueOf == null) {
                throw new IllegalArgumentException("Cannot find container " + vj7Var + " with " + i + " children");
            }
            iIntValue = numValueOf.intValue();
        }
        Map map = (Map) hv5.b.get(vj7Var);
        if (map == null) {
            w46.s("Cannot find generated children for ", vj7Var);
            return null;
        }
        t27 t27VarD = d(remoteViews, xgiVar, iIntValue, vx5Var);
        int i3 = t27VarD.a;
        t27 t27Var = new t27(i3, t27VarD.b, map);
        if (Build.VERSION.SDK_INT >= 33) {
            remoteViews.removeAllViews(i3);
        }
        return t27Var;
    }

    public static final t27 c(RemoteViews remoteViews, xgi xgiVar, vj7 vj7Var, vx5 vx5Var) {
        Integer numF = f(vj7Var, vx5Var);
        if (numF != null || (numF = (Integer) a.get(vj7Var)) != null) {
            return d(remoteViews, xgiVar, numF.intValue(), vx5Var);
        }
        w46.s("Cannot use `insertView` with a container like ", vj7Var);
        return null;
    }

    public static final t27 d(RemoteViews remoteViews, xgi xgiVar, int i, vx5 vx5Var) {
        Integer numValueOf;
        int iIntValue;
        int i2 = xgiVar.e;
        u8k u8kVar = (u8k) vx5Var.a(av6.A, null);
        u74 u74Var = o74.a;
        u74 u74Var2 = u8kVar != null ? u8kVar.a : u74Var;
        nb6 nb6Var = (nb6) vx5Var.a(av6.B, null);
        if (nb6Var != null) {
            u74Var = nb6Var.a;
        }
        if (vx5Var.c(new et6((byte) 14))) {
            numValueOf = null;
        } else {
            if (xgiVar.i.getAndSet(true)) {
                ds.r("At most one view can be set as AppWidgetBackground.");
                return null;
            }
            numValueOf = Integer.valueOf(android.R.id.background);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                int iIncrementAndGet = xgiVar.g.incrementAndGet();
                if (iIncrementAndGet >= hv5.j) {
                    ds.r("There are too many views");
                    return null;
                }
                iIntValue = iIncrementAndGet + hv5.i;
            }
            RemoteViews remoteViewsW = zt.w(i, iIntValue, xgiVar.a.getPackageName());
            int i4 = xgiVar.h.a;
            if (i3 >= 31) {
                zt.a(remoteViews, i4, remoteViewsW, i2);
            } else {
                remoteViews.addView(i4, remoteViewsW);
            }
            return new t27(iIntValue, 0, 6, null);
        }
        if (i3 >= 31) {
            e74 e74Var = e74.a;
            boolean zEquals = u74Var2.equals(e74Var);
            sj7 sj7Var = sj7.q;
            sj7 sj7Var2 = sj7.u;
            sj7 sj7Var3 = zEquals ? sj7Var2 : sj7Var;
            if (u74Var.equals(e74Var)) {
                sj7Var = sj7Var2;
            }
            return new t27(qqh.h(remoteViews, xgiVar, e(remoteViews, xgiVar, i2, sj7Var3, sj7Var), i, numValueOf), 0, 6, null);
        }
        sj7 sj7VarG = g(u74Var2);
        sj7 sj7VarG2 = g(u74Var);
        int iE = e(remoteViews, xgiVar, i2, sj7VarG, sj7VarG2);
        sj7 sj7Var4 = sj7.t;
        if (sj7VarG != sj7Var4 && sj7VarG2 != sj7Var4) {
            return new t27(qqh.h(remoteViews, xgiVar, iE, i, numValueOf), 0, 6, null);
        }
        kh7 kh7Var = (kh7) hv5.e.get(new ztf(sj7VarG, sj7VarG2));
        if (kh7Var != null) {
            return new t27(qqh.h(remoteViews, xgiVar, R.id.glanceViewStub, i, numValueOf), qqh.h(remoteViews, xgiVar, iE, kh7Var.a, null), 4, null);
        }
        fn2.g("Could not find complex layout for width=", sj7VarG, ", height=", sj7VarG2);
        return null;
    }

    public static final int e(RemoteViews remoteViews, xgi xgiVar, int i, sj7 sj7Var, sj7 sj7Var2) {
        sj7 sj7Var3 = sj7.q;
        sj7 sj7Var4 = sj7.t;
        sj7 sj7Var5 = sj7Var == sj7Var4 ? sj7Var3 : sj7Var;
        if (sj7Var2 != sj7Var4) {
            sj7Var3 = sj7Var2;
        }
        ztf ztfVar = new ztf(sj7Var5, sj7Var3);
        Map map = (Map) xgiVar.h.c.get(Integer.valueOf(i));
        int i2 = 0;
        if (map == null) {
            ds.r(bjb.C(i, "Parent doesn't have child position "));
            return 0;
        }
        Integer num = (Integer) map.get(ztfVar);
        if (num == null) {
            throw new IllegalStateException("No child for position " + i + " and size " + sj7Var + " x " + sj7Var2);
        }
        int iIntValue = num.intValue();
        Collection collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((Number) obj).intValue() != iIntValue) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            qqh.h(remoteViews, xgiVar, ((Number) obj2).intValue(), R.layout.glance_deleted_view, Integer.valueOf(R.id.deletedViewId));
        }
        return iIntValue;
    }

    public static final Integer f(vj7 vj7Var, vx5 vx5Var) {
        if (Build.VERSION.SDK_INT >= 33) {
            bn bnVar = (bn) vx5Var.a(av6.C, null);
            u8k u8kVar = (u8k) vx5Var.a(av6.D, null);
            e74 e74Var = e74.a;
            boolean zEquals = u8kVar != null ? u8kVar.a.equals(e74Var) : false;
            nb6 nb6Var = (nb6) vx5Var.a(av6.E, null);
            boolean zEquals2 = nb6Var != null ? nb6Var.a.equals(e74Var) : false;
            if (bnVar != null) {
                tm tmVar = bnVar.a;
                kh7 kh7Var = (kh7) hv5.c.get(new pn1(vj7Var, tmVar.a, tmVar.b));
                if (kh7Var != null) {
                    return Integer.valueOf(kh7Var.a);
                }
                fn2.g("Cannot find ", vj7Var, " with alignment ", tmVar);
                return null;
            }
            if (zEquals || zEquals2) {
                kh7 kh7Var2 = (kh7) hv5.d.get(new qhd(vj7Var, zEquals, zEquals2));
                if (kh7Var2 != null) {
                    return Integer.valueOf(kh7Var2.a);
                }
                ds.h(vj7Var, " with defaultWeight set", "Cannot find ");
                return null;
            }
        }
        return null;
    }

    public static final sj7 g(u74 u74Var) {
        if (u74Var instanceof o74) {
            return sj7.q;
        }
        if (u74Var instanceof e74) {
            return sj7.u;
        }
        if (u74Var instanceof f74) {
            return sj7.v;
        }
        if (u74Var instanceof d74) {
            return sj7.t;
        }
        qp3.c();
        return null;
    }
}
