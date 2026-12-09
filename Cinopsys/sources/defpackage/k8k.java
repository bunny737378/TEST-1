package defpackage;

import com.cinopsys.movieshows.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class k8k {
    public static final j8k q;
    public static final k8k t;
    public static final k8k u;
    public static final k8k v;
    public static final k8k w;
    public static final /* synthetic */ k8k[] x;

    static {
        k8k k8kVar = new k8k("LIGHT", 0);
        t = k8kVar;
        k8k k8kVar2 = new k8k("DARK", 1);
        u = k8kVar2;
        k8k k8kVar3 = new k8k("AMOLED", 2);
        v = k8kVar3;
        k8k k8kVar4 = new k8k("SYSTEM", 3);
        w = k8kVar4;
        x = new k8k[]{k8kVar, k8kVar2, k8kVar3, k8kVar4};
        q = new j8k();
    }

    public static k8k valueOf(String str) {
        return (k8k) Enum.valueOf(k8k.class, str);
    }

    public static k8k[] values() {
        return (k8k[]) x.clone();
    }

    public final int a(int i) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            if (i == 0) {
                return R.drawable.bg_widget_light_clear;
            }
            if (i == 25) {
                return R.drawable.bg_widget_light_75;
            }
            if (i != 50) {
                return i != 75 ? R.drawable.bg_widget_light : R.drawable.bg_widget_light_25;
            }
            return R.drawable.bg_widget_light_50;
        }
        if (iOrdinal == 1) {
            if (i == 0) {
                return R.drawable.bg_widget_dark_clear;
            }
            if (i == 25) {
                return R.drawable.bg_widget_dark_75;
            }
            if (i != 50) {
                return i != 75 ? R.drawable.bg_widget_dark : R.drawable.bg_widget_dark_25;
            }
            return R.drawable.bg_widget_dark_50;
        }
        if (iOrdinal == 2) {
            if (i == 0) {
                return R.drawable.bg_widget_amoled_clear;
            }
            if (i == 25) {
                return R.drawable.bg_widget_amoled_75;
            }
            if (i != 50) {
                return i != 75 ? R.drawable.bg_widget_amoled : R.drawable.bg_widget_amoled_25;
            }
            return R.drawable.bg_widget_amoled_50;
        }
        if (iOrdinal != 3) {
            qp3.c();
            return 0;
        }
        if (i == 0) {
            return R.drawable.bg_widget_system_clear;
        }
        if (i == 25) {
            return R.drawable.bg_widget_system_75;
        }
        if (i != 50) {
            return i != 75 ? R.drawable.bg_widget_system : R.drawable.bg_widget_system_25;
        }
        return R.drawable.bg_widget_system_50;
    }

    public final ym2 b() {
        return d(-51711921639915520L, -22323728176119808L);
    }

    public final ym2 c() {
        return d(-62449915405533184L, -7069975730716672L);
    }

    public final ym2 d(long j, long j2) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return new mf5(j);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return new mf5(j2);
        }
        if (iOrdinal == 3) {
            return new nu3(j, j2);
        }
        qp3.c();
        return null;
    }
}
