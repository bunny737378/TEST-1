package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class k32 implements lhi {
    public final ehd a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final evg e;
    public final evg f;

    public k32(Context context, evg evgVar, evg evgVar2) {
        sa7 sa7Var = new sa7();
        fm0 fm0Var = fm0.a;
        sa7Var.a(bg1.class, fm0Var);
        sa7Var.a(lo0.class, fm0Var);
        mm0 mm0Var = mm0.a;
        sa7Var.a(te8.class, mm0Var);
        sa7Var.a(vq0.class, mm0Var);
        gm0 gm0Var = gm0.a;
        sa7Var.a(xh2.class, gm0Var);
        sa7Var.a(mo0.class, gm0Var);
        em0 em0Var = em0.a;
        sa7Var.a(ks.class, em0Var);
        sa7Var.a(jo0.class, em0Var);
        lm0 lm0Var = lm0.a;
        sa7Var.a(me8.class, lm0Var);
        sa7Var.a(uq0.class, lm0Var);
        hm0 hm0Var = hm0.a;
        sa7Var.a(zv2.class, hm0Var);
        sa7Var.a(no0.class, hm0Var);
        km0 km0Var = km0.a;
        sa7Var.a(r25.class, km0Var);
        sa7Var.a(mq0.class, km0Var);
        jm0 jm0Var = jm0.a;
        sa7Var.a(q25.class, jm0Var);
        sa7Var.a(lq0.class, jm0Var);
        nm0 nm0Var = nm0.a;
        sa7Var.a(m9a.class, nm0Var);
        sa7Var.a(xq0.class, nm0Var);
        im0 im0Var = im0.a;
        sa7Var.a(o15.class, im0Var);
        sa7Var.a(kq0.class, im0Var);
        sa7Var.d = true;
        this.a = new ehd(sa7Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(bu1.c);
        this.e = evgVar2;
        this.f = evgVar;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(bjb.p("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    public final iq0 a(iq0 iq0Var) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        hq0 hq0VarC = iq0Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) hq0VarC.i;
        if (map2 == null) {
            ds.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        hq0VarC.a("model", Build.MODEL);
        hq0VarC.a("hardware", Build.HARDWARE);
        hq0VarC.a("device", Build.DEVICE);
        hq0VarC.a("product", Build.PRODUCT);
        hq0VarC.a("os-uild", Build.ID);
        hq0VarC.a("manufacturer", Build.MANUFACTURER);
        hq0VarC.a("fingerprint", Build.FINGERPRINT);
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) hq0VarC.i;
        if (map3 == null) {
            ds.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = l9a.q;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) hq0VarC.i;
        if (map4 == null) {
            ds.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = k9a.q;
                subtype = 100;
            } else if (((k9a) k9a.q.get(subtype)) == null) {
            }
            map = (HashMap) hq0VarC.i;
            if (map != null) {
                ds.r("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            hq0VarC.a("country", Locale.getDefault().getCountry());
            hq0VarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            hq0VarC.a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                bki.u("CctTransportBackend", "Unable to find version code for package", e);
            }
            hq0VarC.a("application_build", Integer.toString(i2));
            return hq0VarC.b();
        }
        SparseArray sparseArray3 = k9a.q;
        subtype = 0;
        map = (HashMap) hq0VarC.i;
        if (map != null) {
            ds.r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        hq0VarC.a("country", Locale.getDefault().getCountry());
        hq0VarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        simOperator = ((TelephonyManager) context2.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        hq0VarC.a("mcc_mnc", simOperator);
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        hq0VarC.a("application_build", Integer.toString(i2));
        return hq0VarC.b();
    }
}
