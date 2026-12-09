package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ee5 extends pbb {
    public static final pv d = pv.d();
    public final ad0 c;

    public ee5(ad0 ad0Var) {
        this.c = ad0Var;
    }

    @Override // defpackage.pbb
    public final boolean a() {
        pv pvVar = d;
        ad0 ad0Var = this.c;
        if (ad0Var == null) {
            pvVar.f("ApplicationInfo is null");
        } else if (!ad0Var.w()) {
            pvVar.f("GoogleAppId is null");
        } else if (!ad0Var.u()) {
            pvVar.f("AppInstanceId is null");
        } else if (!ad0Var.v()) {
            pvVar.f("ApplicationProcessState is null");
        } else {
            if (!ad0Var.t()) {
                return true;
            }
            if (!ad0Var.r().s()) {
                pvVar.f("AndroidAppInfo.packageName is null");
            } else {
                if (ad0Var.r().t()) {
                    return true;
                }
                pvVar.f("AndroidAppInfo.sdkVersion is null");
            }
        }
        pvVar.f("ApplicationInfo is invalid");
        return false;
    }
}
