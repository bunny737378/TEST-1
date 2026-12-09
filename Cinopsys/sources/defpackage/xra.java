package defpackage;

import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class xra implements id7 {
    public static final xra a = new xra();
    public static final id7 b = rn3.C(qli.a);
    public static final crb c = zsk.e("URL?", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        try {
            return (URL) b.c(jv3Var);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        URL url = (URL) obj;
        if (url == null) {
            yp4Var.D("");
        } else {
            b.d(yp4Var, url);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
