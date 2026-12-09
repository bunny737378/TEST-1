package defpackage;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w3l implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4l b;
    public final /* synthetic */ String c;

    public /* synthetic */ w3l(c4l c4lVar, String str, byte b) {
        this.a = b;
        this.b = c4lVar;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        byte b = this.a;
        String str = this.c;
        c4l c4lVar = this.b;
        switch (b) {
            case 0:
                return new x6l(new w3l(c4lVar, str, (byte) 1));
            case 1:
                wzk wzkVar = c4lVar.t.u;
                sbl.W(wzkVar);
                f0l f0lVarG1 = wzkVar.g1(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                ((f4l) c4lVar.q).v.f0();
                map.put("gmp_version", 192000L);
                if (f0lVarG1 != null) {
                    String strR = f0lVarG1.R();
                    if (strR != null) {
                        map.put("app_version", strR);
                    }
                    map.put("app_version_int", Long.valueOf(f0lVarG1.T()));
                    map.put("dynamite_version", Long.valueOf(f0lVarG1.b()));
                }
                return map;
            default:
                iik iikVar = new iik(c4lVar, str);
                hal halVar = new hal("internal.remoteConfig", (byte) 0);
                halVar.t.put("getValue", new x6l(halVar, iikVar));
                return halVar;
        }
    }
}
