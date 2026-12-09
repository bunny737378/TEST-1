package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vr {
    public final Context a;
    public final et5 b;
    public final gt5 c;
    public final ef8 d;

    public vr(Context context) {
        wg wgVar = new wg((byte) 2);
        d2 d2Var = new d2(context, (byte) 1);
        context.getClass();
        this.a = context;
        this.b = wgVar;
        this.c = d2Var;
        this.d = new ef8("AppIconManager");
    }

    public final synchronized boolean a(ha0 ha0Var) {
        try {
            ha0Var.getClass();
            boolean z = false;
            if (!((Boolean) this.b.b()).booleanValue()) {
                return false;
            }
            try {
                this.a.getPackageManager().setComponentEnabledSetting((ComponentName) this.c.j(ha0Var), 1, 1);
                List list = ia0.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((ha0) obj).a.equals(ha0Var.a)) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    this.a.getPackageManager().setComponentEnabledSetting((ComponentName) this.c.j((ha0) obj2), 2, 1);
                }
                z = true;
            } catch (IllegalArgumentException e) {
                leg.g0(this.d.a, "Could not switch the app icon to " + ha0Var.a, e);
            } catch (SecurityException e2) {
                leg.g0(this.d.a, "Could not switch the app icon to " + ha0Var.a, e2);
            }
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ha0 b() {
        if (!((Boolean) this.b.b()).booleanValue()) {
            return ia0.b;
        }
        List list = ia0.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (c((ha0) obj)) {
                arrayList.add(obj);
            }
        }
        ha0 ha0Var = (ha0) ql2.M0(arrayList);
        if (ha0Var == null) {
            ha0Var = ia0.b;
        }
        if (arrayList.size() != 1) {
            a(ha0Var);
        }
        return ha0Var;
    }

    public final boolean c(ha0 ha0Var) {
        String str = this.d.a;
        try {
            int componentEnabledSetting = this.a.getPackageManager().getComponentEnabledSetting((ComponentName) this.c.j(ha0Var));
            if (componentEnabledSetting != 0) {
                return componentEnabledSetting == 1;
            }
            return ha0Var.a.equals(ia0.b.a);
        } catch (IllegalArgumentException e) {
            leg.g0(str, "Could not read the state of the " + ha0Var.a + " icon", e);
            return false;
        } catch (SecurityException e2) {
            leg.g0(str, "Could not read the state of the " + ha0Var.a + " icon", e2);
            return false;
        }
    }
}
