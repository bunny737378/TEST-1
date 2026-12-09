package defpackage;

import android.net.Uri;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class x4d {
    public final zc0 a;
    public final yb3 b;

    public x4d(zc0 zc0Var, yb3 yb3Var) {
        zc0Var.getClass();
        yb3Var.getClass();
        this.a = zc0Var;
        this.b = yb3Var;
    }

    public final URL a() {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        zc0 zc0Var = this.a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(zc0Var.a).appendPath("settings");
        xr xrVar = zc0Var.b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", xrVar.c).appendQueryParameter("display_version", xrVar.b).build().toString());
    }
}
