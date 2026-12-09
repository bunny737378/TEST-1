package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class huk {
    public static final rx6 a = rx6.q("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final d2d b;
    public static final d2d c;
    public static final d2d d;
    public static final d2d e;
    public static final d2d f;

    static {
        fx6 fx6Var = nx6.t;
        Object[] objArr = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        zsk.p(7, objArr);
        b = nx6.m(7, objArr);
        Object[] objArr2 = {"auto", "app", "am"};
        zsk.p(3, objArr2);
        c = nx6.m(3, objArr2);
        Object[] objArr3 = {"_r", "_dbg"};
        zsk.p(2, objArr3);
        d = nx6.m(2, objArr3);
        qgl.v(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String[] strArr = d26.f;
        zsk.p(15, strArr);
        int iB = qx6.b(objArrCopyOf.length, 0 + 15);
        if (iB > objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
        }
        System.arraycopy(strArr, 0, objArrCopyOf, 0, 15);
        int i = 0 + 15;
        String[] strArr2 = d26.g;
        zsk.p(15, strArr2);
        int iB2 = qx6.b(objArrCopyOf.length, i + 15);
        if (iB2 > objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB2);
        }
        System.arraycopy(strArr2, 0, objArrCopyOf, i, 15);
        e = nx6.m(i + 15, objArrCopyOf);
        Object[] objArr4 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        zsk.p(2, objArr4);
        f = nx6.m(2, objArr4);
    }

    public static boolean a(String str, Bundle bundle) {
        if (!b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            d2d d2dVar = d;
            int i = d2dVar.v;
            int i2 = 0;
            while (i2 < i) {
                boolean zContainsKey = bundle.containsKey((String) d2dVar.get(i2));
                i2++;
                if (zContainsKey) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!c.contains(str) && bundle != null) {
            d2d d2dVar = d;
            int i = d2dVar.v;
            int i2 = 0;
            while (i2 < i) {
                boolean zContainsKey = bundle.containsKey((String) d2dVar.get(i2));
                i2++;
                if (zContainsKey) {
                }
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 101200) {
                if (iHashCode != 101230) {
                    if (iHashCode == 3142703 && str.equals("fiam")) {
                        bundle.putString("_cis", "fiam_integration");
                        return true;
                    }
                } else if (str.equals("fdl")) {
                    bundle.putString("_cis", "fdl_integration");
                    return true;
                }
            } else if (str.equals("fcm")) {
                bundle.putString("_cis", "fcm_integration");
                return true;
            }
        }
        return false;
    }
}
