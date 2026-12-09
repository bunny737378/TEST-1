package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class px5 {
    public static eo3 f;
    public final Context a;
    public final AppWidgetManager b;
    public final cvg c = new cvg(new ok5((Object) this, (byte) 4));
    public static final nx5 d = new nx5();
    public static final ppb e = i53.I("GlanceAppWidgetManager-" + nx5.a(), null, null, 14);
    public static final qpb g = new qpb("list::Providers");

    public px5(Context context) {
        this.a = context;
        this.b = AppWidgetManager.getInstance(context);
    }

    public final Object a(ojg ojgVar) {
        String packageName = this.a.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = this.b.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (e77.i(((AppWidgetProviderInfo) obj).provider.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((AppWidgetProviderInfo) obj2).provider.getClassName());
        }
        Object objC = ((eo3) this.c.getValue()).c(ojgVar, new ox5(ql2.D1(arrayList2), null, b));
        return objC == jc3.q ? objC : woi.a;
    }

    public final Object b(ag2 ag2Var, p4 p4Var, n93 n93Var) {
        hd7[] hd7VarArr = nx5.a;
        d.getClass();
        String canonicalName = ag2Var.getClass().getCanonicalName();
        ja3 ja3Var = null;
        if (canonicalName == null) {
            ds.i("no receiver name");
            return null;
        }
        String canonicalName2 = p4Var.getClass().getCanonicalName();
        if (canonicalName2 != null) {
            Object objC = ((eo3) this.c.getValue()).c(n93Var, new ku4(canonicalName, canonicalName2, ja3Var, (byte) 7));
            return objC == jc3.q ? objC : woi.a;
        }
        ds.i("no provider name");
        return null;
    }
}
