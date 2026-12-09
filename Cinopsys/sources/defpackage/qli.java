package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class qli implements id7 {
    public static final qli a = new qli();
    public static final crb b = zsk.e("URL", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return new URL(jv3Var.u());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        URL url = (URL) obj;
        url.getClass();
        String string = url.toString();
        string.getClass();
        yp4Var.D(string);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
